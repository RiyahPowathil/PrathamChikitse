package com.example.prathamchikitse

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.speech.tts.TextToSpeech
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import kotlinx.coroutines.delay
import java.util.*

class MainActivity : ComponentActivity(), TextToSpeech.OnInitListener {
    private var tts: TextToSpeech? = null
    private var speechRecognizer: SpeechRecognizer? = null
    private val currentLanguage = mutableStateOf(Language.EN)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        tts = TextToSpeech(this, this)
        setupSpeechRecognizer()

        setContent {
            MaterialTheme(
                colorScheme = lightColorScheme(
                    primary = Color(0xFF0F766E),
                    secondary = Color(0xFF0EA5E9),
                    error = Color(0xFFEF4444),
                    background = Color(0xFFF8FAFC),
                    surface = Color.White
                )
            ) {
                MainApp(tts, speechRecognizer, currentLanguage)
            }
        }
    }

    private fun setupSpeechRecognizer() {
        speechRecognizer = SpeechRecognizer.createSpeechRecognizer(this)
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            updateTtsLanguage()
        }
    }

    private fun updateTtsLanguage() {
        val locale = if (currentLanguage.value == Language.EN) Locale.US else Locale("kn", "IN")
        tts?.language = locale
    }

    override fun onDestroy() {
        tts?.stop()
        tts?.shutdown()
        speechRecognizer?.destroy()
        super.onDestroy()
    }
}

@Composable
fun MainApp(
    tts: TextToSpeech?,
    speechRecognizer: SpeechRecognizer?,
    languageState: MutableState<Language>
) {
    var currentScreen by remember { mutableStateOf(Screen.Splash) }
    var selectedScenario by remember { mutableStateOf<EmergencyScenario?>(null) }
    var isVoiceActive by remember { mutableStateOf(false) }
    var language by languageState
    val context = LocalContext.current

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (!isGranted) {
            Toast.makeText(context, "Microphone permission required for voice commands", Toast.LENGTH_SHORT).show()
            isVoiceActive = false
        }
    }

    LaunchedEffect(isVoiceActive) {
        if (isVoiceActive) {
            if (ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED) {
                val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                    putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                    putExtra(RecognizerIntent.EXTRA_LANGUAGE, if (language == Language.EN) "en-US" else "kn-IN")
                }
                speechRecognizer?.setRecognitionListener(object : RecognitionListener {
                    override fun onResults(results: Bundle?) {
                        val matches = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                        val command = matches?.get(0)?.lowercase() ?: ""
                        
                        if (command.contains("go back") || command.contains("ಹಿಂದೆ")) {
                            currentScreen = Screen.Home
                        } else if (command.contains("emergency") || command.contains("ತುರ್ತು")) {
                            currentScreen = Screen.SOS
                        }
                        isVoiceActive = false
                    }
                    override fun onReadyForSpeech(params: Bundle?) {}
                    override fun onBeginningOfSpeech() {}
                    override fun onRmsChanged(rmsdB: Float) {}
                    override fun onBufferReceived(buffer: ByteArray?) {}
                    override fun onEndOfSpeech() {}
                    override fun onError(error: Int) { isVoiceActive = false }
                    override fun onPartialResults(partialResults: Bundle?) {}
                    override fun onEvent(eventType: Int, params: Bundle?) {}
                })
                speechRecognizer?.startListening(intent)
            } else {
                permissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
            }
        } else {
            speechRecognizer?.stopListening()
        }
    }

    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        AnimatedContent(
            targetState = currentScreen,
            transitionSpec = {
                fadeIn() togetherWith fadeOut()
            },
            label = "ScreenTransition"
        ) { screen ->
            when (screen) {
                Screen.Splash -> SplashScreen { currentScreen = Screen.LanguageSelection }
                Screen.LanguageSelection -> LanguageSelectionScreen { lang ->
                    language = lang
                    currentScreen = Screen.Home
                }
                Screen.Home -> HomeScreen(
                    language = language,
                    isVoiceActive = isVoiceActive,
                    onToggleVoice = { isVoiceActive = !isVoiceActive },
                    onNavigateToScenario = { 
                        selectedScenario = it
                        currentScreen = Screen.Instruction 
                    },
                    onNavigateToSOS = { currentScreen = Screen.SOS },
                    onNavigateToHospital = { currentScreen = Screen.Hospital },
                    onNavigateToSettings = { currentScreen = Screen.Settings }
                )
                Screen.Instruction -> InstructionScreen(
                    scenario = selectedScenario!!,
                    language = language,
                    onBack = { currentScreen = Screen.Home },
                    onNavigateToAudio = { currentScreen = Screen.Audio }
                )
                Screen.Audio -> AudioGuidanceScreen(
                    scenario = selectedScenario!!,
                    language = language,
                    tts = tts,
                    onBack = { currentScreen = Screen.Instruction }
                )
                Screen.Hospital -> HospitalFinderScreen(onBack = { currentScreen = Screen.Home })
                Screen.SOS -> SOSScreen(onBack = { currentScreen = Screen.Home })
                Screen.Settings -> SettingsScreen(
                    language = language,
                    onLanguageChange = { language = it },
                    onBack = { currentScreen = Screen.Home }
                )
            }
        }
    }
}

// --- Screens ---

@Composable
fun SplashScreen(onFinish: () -> Unit) {
    LaunchedEffect(Unit) {
        delay(2500)
        onFinish()
    }
    Box(
        modifier = Modifier.fillMaxSize().background(Color.White),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier = Modifier
                    .size(120.dp)
                    .clip(RoundedCornerShape(32.dp))
                    .background(Color(0xFF0F766E)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Rounded.Shield, contentDescription = null, tint = Color.White, modifier = Modifier.size(64.dp))
            }
            Spacer(modifier = Modifier.height(24.dp))
            Text("Pratham-Chikitse", fontSize = 32.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0F172A))
            Text("Immediate First Aid Guidance", fontSize = 16.sp, color = Color(0xFF64748B), textAlign = TextAlign.Center)
        }
    }
}

@Composable
fun LanguageSelectionScreen(onLanguageSelected: (Language) -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(32.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("Select Language", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0F172A))
        Text("Choose your preferred language for instructions", fontSize = 16.sp, color = Color(0xFF64748B))
        Spacer(modifier = Modifier.height(48.dp))
        
        LanguageButton("English", "en", onLanguageSelected = { onLanguageSelected(Language.EN) })
        Spacer(modifier = Modifier.height(16.dp))
        LanguageButton("ಕನ್ನಡ", "kn", onLanguageSelected = { onLanguageSelected(Language.KN) })
    }
}

@Composable
fun LanguageButton(title: String, code: String, onLanguageSelected: () -> Unit) {
    Surface(
        onClick = onLanguageSelected,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        border = BorderStroke(1.dp, Color(0xFFE2E8F0)),
        color = Color.White
    ) {
        Row(
            modifier = Modifier.padding(24.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(title, fontSize = 20.sp, fontWeight = FontWeight.Medium)
            Icon(Icons.Rounded.ChevronRight, contentDescription = null, tint = Color(0xFFCBD5E1))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    language: Language,
    isVoiceActive: Boolean,
    onToggleVoice: () -> Unit,
    onNavigateToScenario: (EmergencyScenario) -> Unit,
    onNavigateToSOS: () -> Unit,
    onNavigateToHospital: () -> Unit,
    onNavigateToSettings: () -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    val filteredScenarios = SCENARIOS.filter { 
        it.title.contains(searchQuery, ignoreCase = true) || 
        it.translatedTitle.contains(searchQuery) 
    }

    Scaffold(
        topBar = {
            Column(modifier = Modifier.background(Color.White).padding(horizontal = 24.dp, vertical = 16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("Pratham-Chikitse", fontWeight = FontWeight.Bold, fontSize = 24.sp, color = Color(0xFF0F172A))
                        Text(if (language == Language.EN) "Emergency Guide" else "ತುರ್ತು ಮಾರ್ಗದರ್ಶಿ", color = Color(0xFF64748B), fontSize = 14.sp)
                    }
                    Row {
                        IconButton(
                            onClick = onToggleVoice,
                            modifier = Modifier.clip(CircleShape).background(if (isVoiceActive) Color(0xFF0F766E) else Color(0xFFF1F5F9))
                        ) {
                            Icon(if (isVoiceActive) Icons.Rounded.Mic else Icons.Rounded.MicOff, contentDescription = null, tint = if (isVoiceActive) Color.White else Color(0xFF64748B))
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        IconButton(onClick = onNavigateToSettings, modifier = Modifier.clip(CircleShape).background(Color(0xFFF1F5F9))) {
                            Icon(Icons.Rounded.Settings, contentDescription = null, tint = Color(0xFF64748B))
                        }
                    }
                }
                Spacer(modifier = Modifier.height(20.dp))
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text(if (language == Language.EN) "Search emergency..." else "ಹುಡುಕಿ...") },
                    leadingIcon = { Icon(Icons.Rounded.Search, contentDescription = null, tint = Color(0xFF94A3B8)) },
                    shape = RoundedCornerShape(16.dp),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = Color(0xFFF1F5F9),
                        unfocusedContainerColor = Color(0xFFF1F5F9),
                        focusedIndicatorColor = Color(0xFF0F766E),
                        unfocusedIndicatorColor = Color.Transparent
                    )
                )
            }
        },
        bottomBar = {
            val context = LocalContext.current
            Surface(
                modifier = Modifier.padding(24.dp),
                shape = RoundedCornerShape(24.dp),
                color = Color(0xFFEF4444),
                shadowElevation = 8.dp,
                onClick = {
                    val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:108"))
                    context.startActivity(intent)
                }
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(20.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Rounded.Phone, contentDescription = null, tint = Color.White)
                    Spacer(modifier = Modifier.width(12.dp))
                    Text("CALL 108 (AMBULANCE)", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                }
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier.padding(padding).verticalScroll(rememberScrollState()).padding(24.dp)
        ) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                QuickActionCard("SOS", Icons.Rounded.Warning, Color(0xFFFEF2F2), Color(0xFFEF4444), Modifier.weight(1f), onNavigateToSOS)
                QuickActionCard("Hospital", Icons.Rounded.LocalHospital, Color(0xFFEEF2FF), Color(0xFF4F46E5), Modifier.weight(1f), onNavigateToHospital)
            }
            Spacer(modifier = Modifier.height(32.dp))
            Text(if (language == Language.EN) "Select Condition" else "ಸ್ಥಿತಿಯನ್ನು ಆಯ್ಕೆಮಾಡಿ", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = Color(0xFF1E293B))
            Spacer(modifier = Modifier.height(16.dp))
            
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.heightIn(max = 1000.dp) // Simplified for demo
            ) {
                items(filteredScenarios) { scenario ->
                    ScenarioCard(scenario, language) { onNavigateToScenario(scenario) }
                }
            }
            Spacer(modifier = Modifier.height(100.dp))
        }
    }
}

@Composable
fun QuickActionCard(title: String, icon: ImageVector, bgColor: Color, iconColor: Color, modifier: Modifier, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        modifier = modifier,
        shape = RoundedCornerShape(24.dp),
        color = bgColor
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(icon, contentDescription = null, tint = iconColor, modifier = Modifier.size(32.dp))
            Spacer(modifier = Modifier.height(8.dp))
            Text(title, color = iconColor, fontWeight = FontWeight.Bold, fontSize = 14.sp)
        }
    }
}

@Composable
fun ScenarioCard(scenario: EmergencyScenario, language: Language, onClick: () -> Unit) {
    Surface(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        color = Color.White,
        shadowElevation = 2.dp
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier.size(56.dp).clip(RoundedCornerShape(16.dp)).background(Color(0xFFF1F5F9)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    when(scenario.icon) {
                        "Zap" -> Icons.Rounded.FlashOn
                        "Flame" -> Icons.Rounded.Whatshot
                        "Wind" -> Icons.Rounded.Air
                        "HeartPulse" -> Icons.Rounded.Favorite
                        "Activity" -> Icons.Rounded.MonitorHeart
                        "Skull" -> Icons.Rounded.Warning
                        "Droplets" -> Icons.Rounded.WaterDrop
                        "Brain" -> Icons.Rounded.Psychology
                        "Waves" -> Icons.Rounded.Waves
                        else -> Icons.Rounded.Info
                    },
                    contentDescription = null,
                    tint = Color(0xFF0F766E),
                    modifier = Modifier.size(28.dp)
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                if (language == Language.EN) scenario.title else scenario.translatedTitle,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                textAlign = TextAlign.Center,
                color = Color(0xFF1E293B)
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InstructionScreen(scenario: EmergencyScenario, language: Language, onBack: () -> Unit, onNavigateToAudio: () -> Unit) {
    var stepIndex by remember { mutableStateOf(0) }
    val steps = scenario.steps

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(if (language == Language.EN) scenario.title else scenario.translatedTitle, fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    IconButton(onClick = onBack) { Icon(Icons.Rounded.ArrowBack, contentDescription = null) }
                },
                actions = {
                    IconButton(onClick = onNavigateToAudio) { Icon(Icons.Rounded.VolumeUp, contentDescription = null, tint = Color(0xFF0F766E)) }
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color.White)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier.padding(padding).fillMaxSize().padding(24.dp)
        ) {
            Box(
                modifier = Modifier.fillMaxWidth().aspectRatio(1.6f).clip(RoundedCornerShape(32.dp)).background(Color(0xFFF1F5F9)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Rounded.MedicalInformation, modifier = Modifier.size(80.dp), tint = Color(0xFFCBD5E1), contentDescription = null)
            }
            Spacer(modifier = Modifier.height(32.dp))
            
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text("STEP ${stepIndex + 1} OF ${steps.size}", color = Color(0xFF94A3B8), fontSize = 12.sp, fontWeight = FontWeight.Black, letterSpacing = 1.sp)
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    steps.forEachIndexed { index, _ ->
                        Box(modifier = Modifier.height(4.dp).width(if (index == stepIndex) 24.dp else 8.dp).clip(CircleShape).background(if (index == stepIndex) Color(0xFF0F766E) else Color(0xFFE2E8F0)))
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = Color(0xFFF0FDFA),
                shape = RoundedCornerShape(24.dp),
                border = BorderStroke(1.dp, Color(0xFFCCFBF1))
            ) {
                Text(
                    if (language == Language.EN) steps[stepIndex].text else steps[stepIndex].translatedText,
                    modifier = Modifier.padding(28.dp),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Medium,
                    lineHeight = 30.sp,
                    color = Color(0xFF134E4A)
                )
            }
            
            Spacer(modifier = Modifier.weight(1f))
            
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                OutlinedButton(
                    onClick = { if (stepIndex > 0) stepIndex-- },
                    modifier = Modifier.weight(1f).height(64.dp),
                    shape = RoundedCornerShape(20.dp),
                    enabled = stepIndex > 0
                ) {
                    Text("BACK", fontWeight = FontWeight.Bold)
                }
                Button(
                    onClick = { 
                        if (stepIndex < steps.size - 1) stepIndex++ 
                        else onBack()
                    },
                    modifier = Modifier.weight(2f).height(64.dp),
                    shape = RoundedCornerShape(20.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0F766E))
                ) {
                    Text(if (stepIndex == steps.size - 1) "FINISH" else "NEXT STEP", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun AudioGuidanceScreen(scenario: EmergencyScenario, language: Language, tts: TextToSpeech?, onBack: () -> Unit) {
    var currentStep by remember { mutableStateOf(0) }
    var isPlaying by remember { mutableStateOf(true) }

    LaunchedEffect(currentStep, isPlaying) {
        if (isPlaying && tts != null) {
            val text = if (language == Language.EN) scenario.steps[currentStep].text else scenario.steps[currentStep].translatedText
            tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, null)
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().background(Color.White).padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = { tts?.stop(); onBack() }) { Icon(Icons.Rounded.ArrowBack, contentDescription = null) }
            Text("Voice Guidance", fontWeight = FontWeight.Bold, fontSize = 20.sp, modifier = Modifier.padding(start = 8.dp))
        }
        
        Spacer(modifier = Modifier.weight(1f))
        
        Box(
            modifier = Modifier.size(240.dp).clip(CircleShape).background(Color(0xFFF0FDFA)),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Rounded.VolumeUp, modifier = Modifier.size(100.dp), tint = Color(0xFF0F766E), contentDescription = null)
        }
        
        Spacer(modifier = Modifier.height(48.dp))
        Text(if (language == Language.EN) scenario.title else scenario.translatedTitle, fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1E293B))
        Text("Step ${currentStep + 1} of ${scenario.steps.size}", color = Color(0xFF64748B), fontSize = 16.sp)
        
        Spacer(modifier = Modifier.height(48.dp))
        
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(32.dp)) {
            IconButton(onClick = { if (currentStep > 0) currentStep-- }) {
                Icon(Icons.Rounded.SkipPrevious, contentDescription = null, modifier = Modifier.size(48.dp), tint = Color(0xFF94A3B8))
            }
            FloatingActionButton(
                onClick = { 
                    if (isPlaying) tts?.stop()
                    isPlaying = !isPlaying 
                },
                containerColor = Color(0xFF0F766E),
                contentColor = Color.White,
                shape = CircleShape,
                modifier = Modifier.size(80.dp)
            ) {
                Icon(if (isPlaying) Icons.Rounded.Pause else Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(40.dp))
            }
            IconButton(onClick = { if (currentStep < scenario.steps.size - 1) currentStep++ }) {
                Icon(Icons.Rounded.SkipNext, contentDescription = null, modifier = Modifier.size(48.dp), tint = Color(0xFF94A3B8))
            }
        }
        
        Spacer(modifier = Modifier.weight(1f))
        
        Surface(
            modifier = Modifier.fillMaxWidth().padding(bottom = 24.dp),
            color = Color(0xFFF8FAFC),
            shape = RoundedCornerShape(24.dp)
        ) {
            Text(
                if (language == Language.EN) scenario.steps[currentStep].text else scenario.steps[currentStep].translatedText,
                modifier = Modifier.padding(24.dp),
                textAlign = TextAlign.Center,
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFF475569)
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HospitalFinderScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Nearest Hospitals", fontWeight = FontWeight.Bold) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Rounded.ArrowBack, contentDescription = null) } },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color.White)
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).verticalScroll(rememberScrollState()).padding(24.dp)) {
            HOSPITALS.forEach { hospital ->
                Surface(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
                    shape = RoundedCornerShape(24.dp),
                    color = Color.White,
                    shadowElevation = 2.dp
                ) {
                    Column(modifier = Modifier.padding(24.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Column {
                                Text(hospital.name, fontWeight = FontWeight.Bold, fontSize = 20.sp, color = Color(0xFF1E293B))
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Rounded.Navigation, contentDescription = null, modifier = Modifier.size(14.dp), tint = Color(0xFF64748B))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("${hospital.distance} away", color = Color(0xFF64748B), fontSize = 14.sp)
                                }
                            }
                            Box(modifier = Modifier.clip(RoundedCornerShape(8.dp)).background(Color(0xFFDCFCE7)).padding(horizontal = 8.dp, vertical = 4.dp)) {
                                Text("OPEN 24H", color = Color(0xFF166534), fontSize = 10.sp, fontWeight = FontWeight.Black)
                            }
                        }
                        Spacer(modifier = Modifier.height(24.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            FilledTonalButton(
                                onClick = { 
                                    val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:${hospital.phone}"))
                                    context.startActivity(intent)
                                },
                                modifier = Modifier.weight(1f).height(56.dp),
                                shape = RoundedCornerShape(16.dp)
                            ) {
                                Icon(Icons.Rounded.Phone, contentDescription = null)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Call")
                            }
                            Button(
                                onClick = { 
                                    val gmmIntentUri = Uri.parse("geo:0,0?q=${hospital.name}")
                                    val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
                                    mapIntent.setPackage("com.google.android.apps.maps")
                                    context.startActivity(mapIntent)
                                },
                                modifier = Modifier.weight(1f).height(56.dp),
                                shape = RoundedCornerShape(16.dp),
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0F766E))
                            ) {
                                Icon(Icons.Rounded.Navigation, contentDescription = null)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Map")
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SOSScreen(onBack: () -> Unit) {
    val context = LocalContext.current
    Box(modifier = Modifier.fillMaxSize().background(Color(0xFFEF4444)).padding(32.dp)) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier.size(140.dp).clip(CircleShape).background(Color.White.copy(alpha = 0.2f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Rounded.Warning, contentDescription = null, tint = Color.White, modifier = Modifier.size(80.dp))
            }
            Spacer(modifier = Modifier.height(32.dp))
            Text("EMERGENCY SOS", color = Color.White, fontSize = 36.sp, fontWeight = FontWeight.Black, textAlign = TextAlign.Center, lineHeight = 42.sp)
            Text("Alerting responders and sharing your location.", color = Color.White.copy(alpha = 0.8f), textAlign = TextAlign.Center, modifier = Modifier.padding(top = 16.dp))
            
            Spacer(modifier = Modifier.height(64.dp))
            
            Surface(
                onClick = {
                    val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:108"))
                    context.startActivity(intent)
                },
                modifier = Modifier.fillMaxWidth().height(80.dp),
                shape = RoundedCornerShape(24.dp),
                color = Color.White
            ) {
                Row(horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Rounded.Phone, contentDescription = null, tint = Color(0xFFEF4444))
                    Spacer(modifier = Modifier.width(12.dp))
                    Text("Call 108 Emergency", color = Color(0xFFEF4444), fontSize = 20.sp, fontWeight = FontWeight.Bold)
                }
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            OutlinedButton(
                onClick = onBack,
                modifier = Modifier.fillMaxWidth().height(64.dp),
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(2.dp, Color.White.copy(alpha = 0.3f))
            ) {
                Text("CANCEL EMERGENCY", color = Color.White, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(language: Language, onLanguageChange: (Language) -> Unit, onBack: () -> Unit) {
    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Settings", fontWeight = FontWeight.Bold) },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.Rounded.ArrowBack, contentDescription = null) } },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(containerColor = Color.White)
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(24.dp)) {
            Text("PREFERENCES", color = Color(0xFF94A3B8), fontSize = 12.sp, fontWeight = FontWeight.Black, letterSpacing = 1.sp)
            Spacer(modifier = Modifier.height(16.dp))
            
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                color = Color.White,
                shadowElevation = 2.dp
            ) {
                Column {
                    SettingsItem(
                        icon = Icons.Rounded.Language,
                        title = "Language",
                        value = if (language == Language.EN) "English" else "ಕನ್ನಡ",
                        onClick = { onLanguageChange(if (language == Language.EN) Language.KN else Language.EN) }
                    )
                    Divider(modifier = Modifier.padding(horizontal = 24.dp), color = Color(0xFFF1F5F9))
                    SettingsItem(
                        icon = Icons.Rounded.VolumeUp,
                        title = "Voice Speed",
                        value = "Normal (1.0x)",
                        onClick = {}
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            Text("ABOUT", color = Color(0xFF94A3B8), fontSize = 12.sp, fontWeight = FontWeight.Black, letterSpacing = 1.sp)
            Spacer(modifier = Modifier.height(16.dp))
            
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                color = Color.White,
                shadowElevation = 2.dp
            ) {
                Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Pratham-Chikitse v1.0.0", fontWeight = FontWeight.Bold, color = Color(0xFF1E293B))
                    Text("Developed for Emergency Response", fontSize = 12.sp, color = Color(0xFF94A3B8))
                }
            }
        }
    }
}

@Composable
fun SettingsItem(icon: ImageVector, title: String, value: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().clickable { onClick() }.padding(24.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(modifier = Modifier.size(40.dp).clip(RoundedCornerShape(12.dp)).background(Color(0xFFF1F5F9)), contentAlignment = Alignment.Center) {
                Icon(icon, contentDescription = null, tint = Color(0xFF0F766E), modifier = Modifier.size(20.dp))
            }
            Spacer(modifier = Modifier.width(16.dp))
            Text(title, fontWeight = FontWeight.Bold, color = Color(0xFF1E293B))
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(value, color = Color(0xFF0F766E), fontWeight = FontWeight.Medium)
            Spacer(modifier = Modifier.width(8.dp))
            Icon(Icons.Rounded.ChevronRight, contentDescription = null, tint = Color(0xFFCBD5E1))
        }
    }
}

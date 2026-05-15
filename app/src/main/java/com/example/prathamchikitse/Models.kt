package com.example.prathamchikitse

enum class Language {
    EN, KN
}

enum class Screen {
    Splash, LanguageSelection, Home, Instruction, Audio, Hospital, SOS, Settings
}

data class Step(
    val text: String,
    val translatedText: String
)

data class Action(
    val text: String,
    val translatedText: String
)

data class EmergencyScenario(
    val id: String,
    val title: String,
    val translatedTitle: String,
    val icon: String,
    val steps: List<Step>,
    val dos: List<Action>,
    val donts: List<Action>
)

data class Hospital(
    val id: String,
    val name: String,
    val distance: String,
    val phone: String
)

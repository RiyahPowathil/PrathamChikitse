package com.example.prathamchikitse

val SCENARIOS = listOf(
    EmergencyScenario(
        id = "snake-bite",
        title = "Snake Bite",
        translatedTitle = "ಹಾವು ಕಡಿತ",
        icon = "Zap",
        steps = listOf(
            Step("Keep the patient calm and still.", "ರೋಗಿಯನ್ನು ಶಾಂತವಾಗಿ ಮತ್ತು ಸ್ಥಿರವಾಗಿ ಇರಿಸಿ."),
            Step("Immobilize the affected limb with a splint or bandage.", "ಬಾಧಿತ ಅಂಗವನ್ನು ಸ್ಪ್ಲಿಂಟ್ ಅಥವಾ ಬ್ಯಾಂಡೇಜ್‌ನಿಂದ ಸ್ಥಿರಗೊಳಿಸಿ."),
            Step("Remove any tight jewelry or clothing near the bite.", "ಕಡಿತದ ಹತ್ತಿರವಿರುವ ಯಾವುದೇ ಬಿಗಿಯಾದ ಒಡವೆ ಅಥವಾ ಬಟ್ಟೆಯನ್ನು ತೆಗೆದುಹಾಕಿ."),
            Step("Seek medical help immediately at the nearest hospital.", "ತಕ್ಷಣ ಹತ್ತಿರದ ಆಸ್ಪತ್ರೆಯಲ್ಲಿ ವೈದ್ಯಕೀಯ ಸಹಾಯವನ್ನು ಪಡೆಯಿರಿ.")
        ),
        dos = listOf(
            Action("Keep bite below heart level.", "ಕಡಿತವನ್ನು ಹೃದಯದ ಮಟ್ಟಕ್ಕಿಂತ ಕೆಳಗೆ ಇರಿಸಿ."),
            Action("Clean wound gently with water.", "ಗಾಯವನ್ನು ನೀರಿನಿಂದ ನಿಧಾನವಾಗಿ ಸ್ವಚ್ಛಗೊಳಿಸಿ.")
        ),
        donts = listOf(
            Action("Do not cut the wound.", "ಗಾಯವನ್ನು ಕತ್ತರಿಸಬೇಡಿ."),
            Action("Do not suck the venom out.", "ವಿಷವನ್ನು ಹೀರಬೇಡಿ."),
            Action("Do not apply ice or a tourniquet.", "ಐಸ್ ಅಥವಾ ಟೂರ್ನಿಕೆಟ್ ಬಳಸಬೇಡಿ.")
        )
    ),
    EmergencyScenario(
        id = "burns",
        title = "Burns",
        translatedTitle = "ಸುಟ್ಟ ಗಾಯಗಳು",
        icon = "Flame",
        steps = listOf(
            Step("Run cool (not cold) water over the burn for 10-20 minutes.", "ಸುಟ್ಟ ಜಾಗದ ಮೇಲೆ 10-20 ನಿಮಿಷಗಳ ಕಾಲ ತಣ್ಣನೆಯ (ತುಂಬಾ ತಣ್ಣಗಲ್ಲ) ನೀರನ್ನು ಸುರಿಯಿರಿ."),
            Step("Remove restrictive items like rings before the area swells.", "ಜಾಗ ಉಬ್ಬುವ ಮೊದಲು ಉಂಗುರಗಳಂತಹ ಬಿಗಿಯಾದ ವಸ್ತುಗಳನ್ನು ತೆಗೆದುಹಾಕಿ."),
            Step("Cover loosely with a sterile bandage.", "ಕ್ರಿಮಿನಾಶಕ ಬ್ಯಾಂಡೇಜ್‌ನಿಂದ ಸಡಿಲವಾಗಿ ಮುಚ್ಚಿ.")
        ),
        dos = listOf(
            Action("Protect the burn from pressure.", "ಸುಟ್ಟ ಜಾಗವನ್ನು ಒತ್ತಡದಿಂದ ರಕ್ಷಿಸಿ.")
        ),
        donts = listOf(
            Action("Do not apply butter or toothpaste.", "ಬೆಣ್ಣೆ ಅಥವಾ ಟೂತ್‌ಪೇಸ್ಟ್ ಹಚ್ಚಬೇಡಿ."),
            Action("Do not pop blisters.", "ಗುಳ್ಳೆಗಳನ್ನು ಒಡೆಯಬೇಡಿ.")
        )
    ),
    EmergencyScenario(
        id = "choking",
        title = "Choking",
        translatedTitle = "ಉಸಿರುಗಟ್ಟುವಿಕೆ",
        icon = "Wind",
        steps = listOf(
            Step("Encourage the person to cough.", "ವ್ಯಕ್ತಿಯನ್ನು ಕೆಮ್ಮಲು ಪ್ರೋತ್ಸಾಹಿಸಿ."),
            Step("Give up to 5 back blows between shoulder blades.", "ಹೆಗಲ ಮೂಳೆಗಳ ನಡುವೆ 5 ಬಾರಿ ಬೆನ್ನಿಗೆ ತಟ್ಟಿ."),
            Step("If still choking, give up to 5 abdominal thrusts (Heimlich maneuver).", "ಇನ್ನೂ ಉಸಿರುಗಟ್ಟುತ್ತಿದ್ದರೆ, 5 ಬಾರಿ ಕಿಬ್ಬೊಟ್ಟೆಯ ಒತ್ತಡವನ್ನು (ಹೈಮ್ಲಿಚ್ ಮೆನೂವರ್) ನೀಡಿ.")
        ),
        dos = listOf(
            Action("Stay with the person.", "ವ್ಯಕ್ತಿಯ ಜೊತೆಯಲ್ಲೇ ಇರಿ.")
        ),
        donts = listOf(
            Action("Do not try to pull out the object if you cannot see it.", "ವಸ್ತು ಕಾಣಿಸದಿದ್ದರೆ ಅದನ್ನು ಹೊರತೆಗೆಯಲು ಪ್ರಯತ್ನಿಸಬೇಡಿ.")
        )
    ),
    EmergencyScenario(
        id = "heart-attack",
        title = "Heart Attack",
        translatedTitle = "ಹೃದಯಾಘಾತ",
        icon = "HeartPulse",
        steps = listOf(
            Step("Call 108 immediately.", "ತಕ್ಷಣ 108 ಗೆ ಕರೆ ಮಾಡಿ."),
            Step("Keep the person seated and calm.", "ವ್ಯಕ್ತಿಯನ್ನು ಕುಳಿತುಕೊಳ್ಳುವಂತೆ ಮಾಡಿ ಮತ್ತು ಶಾಂತವಾಗಿರಿಸಿ."),
            Step("Loosen tight clothing.", "ಬಿಗಿಯಾದ ಬಟ್ಟೆಯನ್ನು ಸಡಿಲಗೊಳಿಸಿ.")
        ),
        dos = listOf(
            Action("Check if they carry emergency medication.", "ಅವರು ತುರ್ತು ಔಷಧಿಯನ್ನು ಹೊಂದಿದ್ದಾರೆಯೇ ಎಂದು ಪರಿಶೀಲಿಸಿ.")
        ),
        donts = listOf(
            Action("Do not let them walk or exert themselves.", "ಅವರನ್ನು ನಡೆಯಲು ಅಥವಾ ಶ್ರಮಿಸಲು ಬಿಡಬೇಡಿ.")
        )
    ),
    EmergencyScenario(
        id = "fracture",
        title = "Fracture",
        translatedTitle = "ಮೂಳೆ ಮುರಿತ",
        icon = "Activity",
        steps = listOf(
            Step("Do not try to realign the bone.", "ಮೂಳೆಯನ್ನು ಸರಿಹೊಂದಿಸಲು ಪ್ರಯತ್ನಿಸಬೇಡಿ."),
            Step("Apply a splint to the area above and below the fracture.", "ಮುರಿತದ ಮೇಲಿನ ಮತ್ತು ಕೆಳಗಿನ ಭಾಗಕ್ಕೆ ಸ್ಪ್ಲಿಂಟ್ ಅಳವಡಿಸಿ."),
            Step("Apply ice packs to limit swelling.", "ಊತವನ್ನು ಕಡಿಮೆ ಮಾಡಲು ಐಸ್ ಪ್ಯಾಕ್ ಬಳಸಿ.")
        ),
        dos = listOf(
            Action("Watch for signs of shock.", "ಘಾತದ (shock) ಲಕ್ಷಣಗಳನ್ನು ಗಮನಿಸಿ.")
        ),
        donts = listOf(
            Action("Do not move the injured limb unnecessarily.", "ಬಾಧಿತ ಅಂಗವನ್ನು ಅನಗತ್ಯವಾಗಿ ಅಲುಗಾಡಿಸಬೇಡಿ.")
        )
    ),
    EmergencyScenario(
        id = "poisoning",
        title = "Poisoning",
        translatedTitle = "ವಿಷ ಸೇವನೆ",
        icon = "Skull",
        steps = listOf(
            Step("Try to identify the poison.", "ವಿಷ ಯಾವುದು ಎಂದು ಗುರುತಿಸಲು ಪ್ರಯತ್ನಿಸಿ."),
            Step("Call emergency services or poison control.", "ತುರ್ತು ಸೇವೆಗಳು ಅಥವಾ ವಿಷ ನಿಯಂತ್ರಣ ಕೇಂದ್ರಕ್ಕೆ ಕರೆ ಮಾಡಿ."),
            Step("If poison is on skin, wash with plenty of water.", "ಚರ್ಮದ ಮೇಲೆ ವಿಷವಾಗಿದ್ದರೆ, ಸಾಕಷ್ಟು ನೀರಿನಿಂದ ತೊಳೆಯಿರಿ.")
        ),
        dos = listOf(
            Action("Keep the poison container for doctors.", "ವಿಷದ ಡಬ್ಬಿಯನ್ನು ವೈದ್ಯರಿಗಾಗಿ ಇಟ್ಟುಕೊಳ್ಳಿ.")
        ),
        donts = listOf(
            Action("Do not induce vomiting unless told by a professional.", "ವೈದ್ಯರು ಹೇಳದ ಹೊರತು ವಾಂತಿ ಮಾಡಿಸಲು ಪ್ರಯತ್ನಿಸಬೇಡಿ.")
        )
    ),
    EmergencyScenario(
        id = "bleeding",
        title = "Bleeding",
        translatedTitle = "ರಕ್ತಸ್ರಾವ",
        icon = "Droplets",
        steps = listOf(
            Step("Apply direct pressure to the wound with a clean cloth.", "ಶುದ್ಧವಾದ ಬಟ್ಟೆಯಿಂದ ಗಾಯದ ಮೇಲೆ ನೇರ ಒತ್ತಡವನ್ನು ಹಾಕಿ."),
            Step("Elevate the injured area if possible.", "ಸಾಧ್ಯವಾದರೆ ಗಾಯಗೊಂಡ ಭಾಗವನ್ನು ಮೇಲಕ್ಕೆತ್ತಿ."),
            Step("Keep pressure applied until help arrives.", "ಸಹಾಯ ಬರುವವರೆಗೆ ಒತ್ತಡವನ್ನು ಇರಿಸಿ.")
        ),
        dos = listOf(
            Action("Use a clean bandage if available.", "ಲಭ್ಯವಿದ್ದರೆ ಶುದ್ಧ ಬ್ಯಾಂಡೇಜ್ ಬಳಸಿ.")
        ),
        donts = listOf(
            Action("Do not remove the cloth if it becomes soaked; add another on top.", "ಬಟ್ಟೆ ರಕ್ತದಿಂದ ಒದ್ದೆಯಾದರೆ ಅದನ್ನು ತೆಗೆಯಬೇಡಿ; ಅದರ ಮೇಲೆ ಇನ್ನೊಂದು ಬಟ್ಟೆಯನ್ನು ಇರಿಸಿ.")
        )
    ),
    EmergencyScenario(
        id = "electric-shock",
        title = "Electric Shock",
        translatedTitle = "ವಿದ್ಯುತ್ ಆಘಾತ",
        icon = "Zap",
        steps = listOf(
            Step("Do not touch the victim if they are still in contact with current.", "ವ್ಯಕ್ತಿ ಇನ್ನೂ ವಿದ್ಯುತ್ ಸಂಪರ್ಕದಲ್ಲಿದ್ದರೆ ಅವರನ್ನು ಮುಟ್ಟಬೇಡಿ."),
            Step("Turn off the main power source.", "ಮುಖ್ಯ ವಿದ್ಯುತ್ ಮೂಲವನ್ನು ಆಫ್ ಮಾಡಿ."),
            Step("Call 108 immediately.", "ತಕ್ಷಣ 108 ಗೆ ಕರೆ ಮಾಡಿ.")
        ),
        dos = listOf(
            Action("Use a dry wooden stick to move person away from source.", "ವ್ಯಕ್ತಿಯನ್ನು ವಿದ್ಯುತ್ ಮೂಲದಿಂದ ದೂರ ಸರಿಸಲು ಒಣ ಮರದ ಕೋಲನ್ನು ಬಳಸಿ.")
        ),
        donts = listOf(
            Action("Do not use water or metal nearby.", "ಹತ್ತಿರದಲ್ಲಿ ನೀರು ಅಥವಾ ಲೋಹವನ್ನು ಬಳಸಬೇಡಿ.")
        )
    ),
    EmergencyScenario(
        id = "seizure",
        title = "Seizures",
        translatedTitle = "ಫಿಟ್ಸ್ (ಸೆಳೆತ)",
        icon = "Brain",
        steps = listOf(
            Step("Clear the area of hard or sharp objects.", "ಹತ್ತಿರವಿರುವ ಗಟ್ಟಿ ಅಥವಾ ಚೂಪಾದ ವಸ್ತುಗಳನ್ನು ದೂರ ಸರಿಸಿ."),
            Step("Place something soft under their head.", "ತಲೆಯ ಕೆಳಗೆ ಮೆತ್ತನೆಯ ವಸ್ತುವನ್ನು ಇರಿಸಿ."),
            Step("Loosen tight clothing around the neck.", "ಕುತ್ತಿಗೆಯ ಸುತ್ತಲಿನ ಬಿಗಿಯಾದ ಬಟ್ಟೆಯನ್ನು ಸಡಿಲಗೊಳಿಸಿ.")
        ),
        dos = listOf(
            Action("Roll them onto their side once the shaking stops.", "ಸೆಳೆತ ನಿಂತ ನಂತರ ಅವರನ್ನು ಒಂದು ಮಗ್ಗುಲಿಗೆ ಮಲಗಿಸಿ.")
        ),
        donts = listOf(
            Action("Do not put anything in their mouth.", "ಅವರ ಬಾಯಿಯಲ್ಲಿ ಯಾವುದೇ ವಸ್ತುವನ್ನು ಹಾಕಬೇಡಿ."),
            Action("Do not hold them down.", "ಅವರನ್ನು ಬಿಗಿಯಾಗಿ ಹಿಡಿಯಬೇಡಿ.")
        )
    ),
    EmergencyScenario(
        id = "drowning",
        title = "Drowning",
        translatedTitle = "ನೀರಿನಲ್ಲಿ ಮುಳುಗುವುದು",
        icon = "Waves",
        steps = listOf(
            Step("Get the person out of the water safely.", "ವ್ಯಕ್ತಿಯನ್ನು ಸುರಕ್ಷಿತವಾಗಿ ನೀರಿನಿಂದ ಹೊರತೆಗೆಯಿರಿ."),
            Step("Check for breathing and pulse.", "ಉಸಿರಾಟ ಮತ್ತು ನಾಡಿಮಿಡಿತವನ್ನು ಪರೀಕ್ಷಿಸಿ."),
            Step("If not breathing, start CPR if trained.", "ಉಸಿರಾಡದಿದ್ದರೆ, ತರಬೇತಿ ಪಡೆದಿದ್ದರೆ ಸಿಪಿಆರ್ (CPR) ಪ್ರಾರಂಭಿಸಿ.")
        ),
        dos = listOf(
            Action("Keep the person warm with blankets.", "ಬಾಧಿತ ವ್ಯಕ್ತಿಯನ್ನು ಹೊದಿಕೆಗಳಿಂದ ಬೆಚ್ಚಗಿರಿಸಿ.")
        ),
        donts = listOf(
            Action("Do not attempt a rescue if it puts you at risk.", "ನಿಮ್ಮ ಪ್ರಾಣಕ್ಕೆ ಅಪಾಯವಿದ್ದರೆ ರಕ್ಷಣೆಗೆ ಮುಂದಾಗಬೇಡಿ.")
        )
    )
)

val HOSPITALS = listOf(
    Hospital("1", "KMC Hospital", "1.2 km", "0824-2445862"),
    Hospital("2", "District Government Hospital", "3.5 km", "0824-2224444"),
    Hospital("3", "Community Health Center", "5.8 km", "0824-2667788")
)

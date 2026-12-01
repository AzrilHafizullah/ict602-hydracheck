# HydraCheck

An Android hydration helper for university students. It estimates a daily water target from body weight, activity level and weather, shows how much is left to drink, saves the latest result and lets the user share it.

Built for **ICT602 Mobile Technology and Development, Individual Assignment** (Open Theme Mobile Utility Application, Health and wellbeing).

## Author
- **Name:** MUHAMMAD AZRIL HAFIZULLAH BIN AIDIL
- **Student number:** 2025483052
- **Group:** CS2703B2
- **Programme code:** CS270

## Target user and problem
University students who forget to drink enough water during busy, hot days and do not know how much they should aim for.

## Features
- Four inputs: body weight (text field), activity level (spinner), weather (radio buttons) and water already drunk today (text field)
- Rule-based calculation with three outputs: daily target, remaining amount with glasses left, and a progress status
- Input validation with specific error messages
- Latest valid result saved locally with SharedPreferences and shown on the History screen
- Share button using an Android share intent (shares only the result, no personal data)
- Three screens with bottom navigation: Calculator, History, About
- Material theme, custom launcher icon, light and dark mode

## Calculation rules
1. Base target = body weight (kg) x 35 ml
2. Activity bonus: Low +0 ml, Moderate +350 ml, High +700 ml
3. Weather bonus: Normal +0 ml, Hot +500 ml
4. Remaining = target minus water drunk, never below 0
5. Glasses left = remaining divided by 250 ml, rounded up
6. Status: below 50% of target = "Drink more soon", 50% to 99% = "Good progress", 100% or more = "Goal reached"

Valid ranges: weight 20 to 200 kg, water drunk 0 to 10000 ml.

## Disclaimer
HydraCheck gives general wellbeing guidance only. It is not medical advice. People with a health condition should consult a professional.

## Setup steps
1. Install [Android Studio](https://developer.android.com/studio).
2. Clone the repository:

```
git clone https://github.com/AzrilHafizullah/ict602-hydracheck.git
```

3. Open the project in Android Studio and wait for Gradle to sync.
4. Create an emulator in Device Manager, or connect an Android phone with USB debugging on.
5. Press **Run** to build and launch the app.

Requirements: minimum SDK 24, Kotlin, View Binding enabled.

## Screenshots
| Calculator | Result | History | About |
|---|---|---|---|
| ![Calculator](docs/screenshots/calculator.png) | ![Result](docs/screenshots/result.png) | ![History](docs/screenshots/history.png) | ![About](docs/screenshots/about.png) |

## Screenshot on a second screen size (tablet)
![Tablet calculator](docs/screenshots/tablet_calculator.png)

## Known limitations
- Only the latest valid result is stored, not a full history list
- Calculator inputs reset when switching between tabs
- Glass size is fixed at 250 ml
- The target is a general estimate and does not consider medical conditions, age or pregnancy
- English only

## Copyright
(c) 2026 [Your Full Name]. Developed for ICT602 Individual Assignment. All rights reserved.
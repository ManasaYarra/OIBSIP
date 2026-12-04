# Calculator App

An Android calculator built with Java and XML.

## Features
- Digits 0-9 and decimal point (blocks a second decimal in the same number)
- Operators: +, −, ×, ÷ with correct precedence (5 + 3 × 2 = 11)
- Equals (=) to evaluate the expression
- Clear (C) to reset the display
- Backspace (⌫) to delete the last character
- Division by zero shows "Error" instead of crashing
- Button grid built with GridLayout
- Click listeners set in Java (no inline onClick in XML)

## Tech Stack
- Android Studio
- Java
- XML (GridLayout)

## How to Run
1. Open the project in Android Studio.
2. Wait for Gradle to sync.
3. Run on an emulator or a physical Android device.

## Screenshots
Result of 5 + 3 × 2:

![Result](Screenshots/result.png)

Division by zero:

![Error](Screenshots/error.png)
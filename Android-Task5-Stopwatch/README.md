# Stopwatch App

An Android stopwatch built with Java and XML.

## Features
- Large time display in HH:MM:SS format
- Start, Stop and Reset buttons
- Start is disabled while running; Stop is enabled only while running
- Resume from the paused time after Stop
- Reset returns the display to 00:00:00
- Keeps correct time when the app goes to the background and returns (onPause/onResume handled)

## Tech Stack
- Android Studio
- Java
- XML
- Handler and Runnable for UI updates

## How to Run
1. Open the project in Android Studio.
2. Wait for Gradle to sync.
3. Run on an emulator or a physical Android device.

## Screenshots
Running (Start disabled, Stop active):

![Running](Screenshots/running.png)

Stopped (Stop disabled, Start active):

![Stopped](Screenshots/stopped.png)

After Reset:

![Reset](Screenshots/reset.png)
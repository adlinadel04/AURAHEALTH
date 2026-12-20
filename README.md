# AURAHEALTH
AuraHealth — Mobile Programming Project (SDG 3)

AuraHealth is a modern Android wellness application built with Kotlin and Jetpack Compose that empowers university students and young adults to track their daily nutrition, monitor health metrics, scan packaged food barcodes and share healthy choices with a real-time community.

This project aligns with UN Sustainable Development Goal 3: Good Health and Well-being.

🌐 Live e-Portfolio & Demo

e-Portfolio (GitHub Pages): https://adlinadel04.github.io/AURAHEALTH/


👤 Student Information

Name: Siti Nur Adlina Binti Abdul Aziz

Matric No.: A216479

Programme: Bachelor of Computer Science, Universiti Kebangsaan Malaysia (UKM)

Instructor: Dr. Norizal

✨ Key Features (Project 2)

Live Barcode Scanning (Sensors): Uses CameraX and Google ML Kit to scan food product barcodes in real time (includes a Test Scan fallback with sample barcodes for emulator testing).

Nutrition Lookup (REST API): Integrates Retrofit with the OpenFoodFacts Public REST API to fetch live product names, brands, calories, protein, carbs, and fat.

Offline Food Log (Local Database): Saves personal food logs locally using Room SQLite (aurahealth_database → food_log table), persisting data across app restarts.

Wellness Community (Cloud Database): Uses Firebase Cloud Firestore to share scanned food items and sync community posts in real time across devices.

Reactive Wellness Dashboard: Tracks daily calories, BMI, and habits with automatic UI updates via Kotlin StateFlow and Compose recomposition.

🏗️ Architecture & Tech Stack

The app follows the MVVM (Model–View–ViewModel) architectural pattern with a single source of truth:

Language: Kotlin

UI Framework: Jetpack Compose & Material Design 3

Navigation: Jetpack Navigation Compose (NavHost & NavController)

Local Persistence: Room SQLite Database (Entity, DAO, Flow)

Networking: Retrofit & OpenFoodFacts API

Sensors / Vision: CameraX & Google ML Kit Barcode Scanning

Cloud Backend: Firebase Cloud Firestore

Concurrency: Kotlin Coroutines & StateFlow

🌿 GitHub Repository Structure (Branches)

Each lab and project milestone is organized into its own branch inside this repository:

main — e-Portfolio (index.html) & repository overview (README.md)

lab-1 — Declarative UI with Jetpack Compose

lab-2 — User Interaction & State Management

lab-3 — Material Design 3 Theming

lab-4 — Multi-Screen Navigation

lab-5 — Room SQLite Local Persistence

project-1 — AuraHealth v1 (Multi-screen wellness & BMI tracker)

project-2 — AuraHealth v2 (Room + CameraX/ML Kit + OpenFoodFacts API + Firebase Firestore)

⚙️ Setup & Security Notes

Clone this repository and switch to the project-2 branch in Android Studio.

Add your own google-services.json file from Firebase Console inside the app/ directory (excluded from GitHub for security best practices).

Sync Gradle and run on a physical Android device (recommended for live camera scanning) or an emulator (using the Test Scan button).

🙏 Acknowledgements

Course Modules: UKM Mobile Programming labs and guidance by Dr. Norizal.

APIs & Libraries: OpenFoodFacts Public API, Android Jetpack, Google ML Kit, CameraX, and Firebase.

AI Assistance: Gemini was used to assist with debugging, architecture clarification, and documentation 

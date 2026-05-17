# Kutira-Kushala (Self-Employment)

## Project Overview
Kutira-Kushala is a modern Android application designed for the MindMatrix VTU Internship Program. It serves as a "Micro-Factory Showcase" helping cottage industries and home-based businesses (e.g., basket weaving, agarbatti rolling, papad making, handicrafts, food production) establish a digital presence and connect with bulk buyers.

## Technology Stack
- **Language**: Kotlin
- **Architecture**: MVVM (Model-View-ViewModel)
- **UI Design**: XML Layouts, Modern Material UI
- **Backend/Database**: Firebase Authentication, Firestore, Firebase Storage
- **Image Loading**: Glide
- **Navigation**: Navigation Component

## Setup Instructions

1. **Open in Android Studio**:
   - Open Android Studio and select "Open an existing project".
   - Navigate to this directory (`Kutira-Kushala`) and select it.
   
2. **Firebase Configuration**:
   - Go to the [Firebase Console](https://console.firebase.google.com/).
   - Create a new project named "Kutira Kushala".
   - Add an Android App with the package name `com.mindmatrix.kutirakushala`.
   - Download the `google-services.json` file.
   - Place the `google-services.json` file in the `app/` directory of this project.
   - Enable Authentication (Email/Password), Firestore Database, and Storage in your Firebase console.

3. **Build and Run**:
   - Sync the project with Gradle files.
   - Run the application on an emulator or physical device.

## Core Features
- **Splash Screen**: Animated logo and background gradient.
- **Onboarding**: 3-step ViewPager2 guide highlighting app features.
- **Authentication**: Role-based login and registration (Entrepreneur vs Buyer) via Firebase.
- **Home Dashboard**: View featured industries, trending products, categories.
- **Business Profile**: Showcases workplace images, skills, capacity, contact details.
- **Product Catalog**: Entrepreneurs can upload products with wholesale prices.
- **Capacity Meter**: Real-time availability indicators (Ready, Available this week, Full).
- **Direct Connect**: One-click WhatsApp and Call integration.

# 🎬 Popular Movies App (Jetpack Compose)

An Android application that displays a **Most Popular Movies** list with **online and offline support**, built using **Jetpack Compose**, **MVVM architecture**, **Retrofit**, and **Room Database**.

## ✨ Features

- Displays **Most Popular Movies**
- Built entirely with **Jetpack Compose**
- Supports **online and offline** data access
- Caches movie data locally using **Room**
- Automatically loads cached data when offline
- Uses **MVVM architecture** for clean separation of concerns
- Reactive UI updates with **StateFlow / LiveData**

## ScreenShots

## <img src="./screen.png" width="250"/>

## 🏗️ Architecture (MVVM)

The app follows the **MVVM (Model–View–ViewModel)** pattern:

- **Model**
    - API response models
    - Room entities
- **View**
    - Jetpack Compose UI
- **ViewModel**
    - Manages UI state
    - Exposes data using `StateFlow` / `LiveData`
- **Repository**
    - Single source of truth
    - Fetches data from **Retrofit** and caches it in **Room**

## 🛠️ Tech Stack & Libraries

- **Kotlin**
- **Jetpack Compose**
- **MVVM Architecture**
- **Retrofit** – REST API communication
- **Room** – Local database for offline support
- **Coroutines** – Asynchronous operations
- **StateFlow / LiveData**
- **Hilt** (optional, if used) – Dependency Injection

## 🌐 Offline & Online Behavior

- **Online Mode**
    - Fetches popular movies from remote API
    - Saves the data into Room database
- **Offline Mode**
    - Loads movie list from Room database
    - Ensures app works without internet connection

## 📁 Project Structure
```
│
├── data
│ ├── local // Room DB, DAO, Entities
│ ├── remote // Retrofit API & DTOs
│ └── repository // Data repository
│
├── ui
│ ├── screens // Compose screens
│ └── components // Reusable Compose UI
│
├── viewmodel // ViewModels
│
└── utils // Helpers & constants
```

```
1. Clone the repository
   ```bash
   git clone https://github.com/your-username/your-repo-name.git
Open the project in Android Studio

Add your movie API key (e.g. TMDB) to local.properties

properties
Copy code
API_KEY=your_api_key_here
```# movie_app

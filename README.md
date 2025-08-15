# 📱 AdsApp

**AdsApp** is a modern Android application designed to demonstrate **Google AdMob Ads integration** with real-time **Firebase Remote Config** for ad unit IDs.  
It features a simple **Login/Register system**, smooth **ad display flow**, and modular ad-loading architecture — built entirely with **Kotlin** in **Android Studio**.

---

## 📸 Screenshots

### 🔐 Logo   
<p align="center">
  <img src="logo.jpg" width="200"/>
</p>

### 📰 Splash Screen  
<p align="center">
  <img src="splash.jpg" width="200"/>
</p>

### 🎬 Login Screen with banner Ad
<p align="center">
  <img src="login.jpg" width="200"/>
</p>

---

## 🚀 Features

- **🔓 User Authentication**
  - Simple **Login** and **Register** screens using activity navigation.
  - Clean UI with responsive layout.

- **📡 Firebase Ads Config**
  - Load **AdMob Ad Unit IDs** from Firebase Realtime Database.
  - Fallback to test IDs if Firebase load fails.

- **📢 Google AdMob Integration**
  - **App Open Ads** – Shown when the app launches or comes to foreground.
  - **Banner Ads** – Always visible in designated layout positions.
  - **Interstitial Ads** – Shown at logical break points (e.g., after actions).

- **⚡ Modular Ad Loader**
  - Reusable ad-loading functions.
  - Handles ad load failures gracefully.

- **🎨 Modern UI**
  - Built with **ConstraintLayout**.
  - Material Design components for buttons and inputs.

- **📱 Full Responsiveness**
  - Optimized for all screen sizes and orientations.

---

## 🛠️ Tech Stack

- **Kotlin (Android)**
- **Android SDK**
- **Google AdMob SDK**
- **Firebase Realtime Database**
- **ConstraintLayout**
- **ViewBinding**
- **Intent-based Activity Navigation**
- **Git & GitHub for version control**

---

## ⚙️ How It Works

1. **App Launch**  
   - Fetch Ad IDs from Firebase (`ads` node).
   - If fetch fails, use default test AdMob IDs.

2. **Ad Display Flow**
   - Show **App Open Ad** immediately after loading IDs.
   - Display **Banner Ads** persistently in UI.
   - Show **Interstitial Ads** at set triggers.

3. **User Navigation**
   - Login → Main Screen → Ad-Enabled Sections.
   - Register → Save User → Login flow.

---

## 📦 Dependencies

In your `app/build.gradle`:
```gradle
implementation 'com.google.android.gms:play-services-ads:23.3.0'
implementation 'com.google.firebase:firebase-database:21.0.0'
implementation 'com.google.firebase:firebase-core:21.1.1'

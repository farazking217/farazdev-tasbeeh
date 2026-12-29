<div align="center">

<img src="app/src/main/res/mipmap-xxxhdpi/ic_launcher_fg.png" width="120" alt="Tasbeeh Counter Icon" />

# 📿 Tasbeeh Counter

### **Premium Offline Islamic Digital Tasbeeh App**
*Crafted with devotion & luxury minimal design by **Faraz Dev***

[https://img.shields.io/badge/Platform-Android%207.0%2B-d4af37?style=for-the-badge&logo=android&logoColor=0b0b0b]
[https://img.shields.io/badge/Version-1.0-111614?style=for-the-badge&labelColor=d4af37&color=111614]
[https://img.shields.io/badge/100%25-Offline-2fc48c?style=for-the-badge]
[https://img.shields.io/badge/Build-GitHub%20Actions-181717?style=for-the-badge&logo=githubactions&logoColor=f6dc84]

---

</div>

## ✨ VIP Features

- **10 Built-in Tasbeehs & Zikrs** — Complete with Arabic text, transliteration, meaning, and recommended targets *(plus **+ Add Custom Tasbeeh**)*:
  - *SubhanAllah · Alhamdulillah · Allahu Akbar · La ilaha illallah · Astaghfirullah*
  - *Durood Shareef · SubhanAllahi wa Bihamdihi · La Hawla wa la Quwwata · Ya Hayyu Ya Qayyum · HasbunAllahu wa Ni'mal Wakeel*
- **VIP Opening Animation (Splash Screen)** — Solid luxury obsidian background featuring *Bismillah*, a glowing rotating golden tasbeeh ring, crescent moon emblem, and smooth progress bar (`Tasbeeh Counter • Powered by Faraz Dev`).
- **4 Lightweight Offline Tap Sounds** — Built with zero heavy audio files using the Web Audio API:
  - **Soft Click** · **Bell Chime** · **Water Drop** · **OFF (Silent)**
- **Haptic Vibration Feedback** — Instant `Vib: ON / OFF` toggle with celebratory patterns on round completion.
- **Smart Counting & Progress Tracking**
  - Animated SVG golden progress ring around the main `TAP` circle
  - Quick targets: **`33`** · **`100`** · **`1000`** · **Custom**
  - **Total Count**, **Round**, **Cycle**, **Today's Count**, and **Daily Streak**
  - **Daily Goal Progress Bar** (`100 / 300 / 500 / 1000`)
  - **Milestone Alerts** at `33`, `100`, `500`, `1,000`, and `5,000`
- **3 Luxury Themes** — **Gold** · **Emerald** · **Rose**
- **Keep Screen Awake** — Built-in Wake Lock toggle so your screen stays on during zikr.
- **Menu & Adab-e-Zikr** — Clean slide-up menu with Islamic etiquette reminders, *Tasbeeh-e-Fatimi* (`33-33-34`) guide, and app disclaimer.
- **100% Offline & Private** — All counts, streaks, custom zikrs, and settings save automatically on your device (`localStorage`). Zero internet required.
- **Borderless Adaptive App Icon** — Crisp full-size Android 8–14 launcher icon with zero white border.

---

## 📱 App Specifications

| Setting | Value |
| :--- | :--- |
| **App Name** | Tasbeeh Counter |
| **Package Name** | `com.farazdev.tasbeehcounter` |
| **Version** | `1.0` (`versionCode 1`) |
| **Min / Target SDK** | Android 7.0 (`API 24`) / Android 14 (`API 34`) |
| **Orientation** | Portrait |
| **APK Output** | `Tasbeeh-Counter-v1.0.apk` |
| **Built Using** | Android WebView + GitHub Actions (Gradle 8.5) |

---

## 🚀 Download & Install APK

1. Open the **[Actions](../../actions)** tab in this repository.
2. Select the latest **Build APK** run with a ✅ green checkmark.
3. Scroll down to **Artifacts** and download **`Tasbeeh-Counter-APK`**.
4. Extract the `.zip` archive and install **`Tasbeeh-Counter-v1.0.apk`** on your Android phone.

---

## 🗂️ Project Structure

```text
farazdev-tasbeeh/
├── .github/workflows/
│   └── build-apk.yml                 # Automated APK build workflow
├── app/
│   ├── build.gradle                  # App config & custom APK naming
│   └── src/main/
│       ├── AndroidManifest.xml       # Permissions, portrait lock & icon
│       ├── assets/
│       │   └── index.html            # Complete offline VIP Tasbeeh UI
│       ├── java/com/farazdev/tasbeehcounter/
│       │   └── MainActivity.java     # Native WebView host activity
│       └── res/
│           ├── mipmap-anydpi-v26/
│           │   └── ic_launcher.xml   # Adaptive icon definition
│           ├── mipmap-xxxhdpi/
│           │   └── ic_launcher_fg.png
│           └── values/
│               └── ic_launcher_background.xml
├── build.gradle
├── settings.gradle
└── README.md

# PhotoThemeSong 🎵

Turn any photo into the perfect soundtrack. Pick a picture, and the app analyzes it **entirely on-device** to detect its mood, then finds a matching song search on YouTube — no photo ever leaves the phone.

| Capture | Results |
| --- | --- |
| ![Capture screen](screenshots/capture_screen.png) | ![Results screen](screenshots/results_screen.png) |

## How it works

1. **Pick a photo** from the gallery.
2. **On-device analysis** — [ML Kit Image Labeling](https://developers.google.com/ml-kit/vision/image-labeling) detects objects/scenes in the photo (e.g. "Dog", "Beach", "Sunset").
3. **Mood mapping** — a keyword heuristic maps those labels to one of five moods: Happy, Chill, Energetic, Romantic, or Reflective.
4. **Song search** — the mood and top labels are combined into a YouTube search query, opened directly in the YouTube app/browser.

## Tech stack

- **Kotlin** + **Jetpack Compose** (Material 3)
- **Navigation Compose** for screen-to-screen navigation
- **ML Kit** (on-device image labeling)
- **Coil** for async image loading
- **Kotlin Coroutines** (`kotlinx-coroutines-play-services` for awaiting ML Kit tasks)

## Project structure

```
app/src/main/java/com/example/photothemesong/
├── core/navigation/        # NavGraph + route definitions
├── feature_capture/ui/     # Photo picker screen
├── feature_analyze/
│   ├── data/                # MlKitImageLabeler
│   └── mapper/               # MoodMapper, YouTubeQueryBuilder
├── feature_results/ui/     # Results screen + mood-to-UI styling
├── model/                   # Mood enum
├── ui/theme/                # Material 3 color scheme & theme
└── MainActivity.kt
```

## Getting started

**Requirements:** Android Studio (Ladybug or newer), JDK 17, Android SDK 35.

```bash
git clone <this-repo>
cd PhotoThemeSong
./gradlew assembleDebug
```

Or just open the project in Android Studio and hit Run — minSdk is 26 (Android 8.0+).

## Roadmap ideas

- In-app camera capture, not just gallery picker
- Smarter mood mapping (e.g. an on-device sentiment/scene model instead of keyword matching)
- Unit tests for `MoodMapper` and `YouTubeQueryBuilder`
# Namma Vastra — Android App
### MindMatrix VTU Internship Program | Project Title 03

A Weaver-to-Market Trend Guide for Ilkal and Molakalmuru handloom weavers.

---

## How to Open in Android Studio

1. **Extract** this ZIP file to a folder on your computer.
2. Open **Android Studio** (Arctic Fox or newer).
3. Click **File → Open** and select the `NammaVastra` folder.
4. Wait for **Gradle sync** to complete (requires internet for first-time dependency download).
5. Connect an Android device or start an **AVD emulator** (API 24+).
6. Click the **▶ Run** button.

---

## Project Structure

```
NammaVastra/
├── app/src/main/
│   ├── java/com/nammaVastra/app/
│   │   ├── SplashActivity.kt       — Branded splash screen
│   │   ├── MainActivity.kt         — Home dashboard with 4 feature cards
│   │   ├── TrendBoardActivity.kt   — City fashion trends + color palette
│   │   ├── TrendAdapter.kt         — RecyclerView adapter for trends
│   │   ├── LoomGalleryActivity.kt  — Saree gallery with WhatsApp inquiry
│   │   ├── GalleryAdapter.kt       — RecyclerView adapter for gallery
│   │   ├── PriceCalculatorActivity.kt — Live fair price calculator
│   │   ├── WeaverStoryActivity.kt  — Weaver profiles and stories
│   │   └── StoryAdapter.kt         — RecyclerView adapter for stories
│   ├── res/layout/                 — All XML layouts
│   └── res/values/                 — Colors, strings, themes
```

---

## Features Implemented

| Feature | Screen | Status |
|---------|--------|--------|
| Trending color insights | TrendBoardActivity | ✅ |
| Horizontal trend card scroller | TrendBoardActivity | ✅ |
| 8-color seasonal palette swatches | TrendBoardActivity | ✅ |
| Saree gallery (grid view) | LoomGalleryActivity | ✅ |
| WhatsApp inquiry per saree | LoomGalleryActivity | ✅ |
| Live price calculator (silk+cotton+hours) | PriceCalculatorActivity | ✅ |
| Profit breakdown display | PriceCalculatorActivity | ✅ |
| Weaver story profiles | WeaverStoryActivity | ✅ |
| Branded splash screen | SplashActivity | ✅ |
| Impact stats dashboard | MainActivity | ✅ |

---

## Price Formula
```
material = silk_cost + cotton_cost
labour   = hours × ₹80/hr
retail   = (material + labour) × 1.8
```

---

## Min SDK: 24 (Android 7.0) | Target SDK: 34 (Android 14)

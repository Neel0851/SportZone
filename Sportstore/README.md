# SportZone - Sports Shop Mobile App

SportZone is a modern e-commerce Android application built for a university assignment (CS2430 Mobile Computing, Lakehead University). It features a sleek, responsive UI for browsing sports gear, viewing product details, and managing a shopping cart.

## Project Structure

```text
app/src/main/java/com/lakehead/sportzone/
├── data/
│   ├── CartItem.kt          # Data class for items in the cart
│   ├── Product.kt           # Data class for products
│   └── ProductRepository.kt # Hardcoded sample product data
├── navigation/
│   ├── AppNavGraph.kt      # Main navigation host and routes
│   └── Screen.kt           # Sealed class defining navigation destinations
├── ui/
│   ├── components/
│   │   ├── BottomBar.kt     # Shared bottom navigation component
│   │   ├── CategoryChip.kt  # Selectable category filter chips
│   │   └── ProductCard.kt   # Individual product grid item
│   ├── screens/
│   │   ├── CartScreen.kt    # Shopping bag screen with +/- controls
│   │   ├── HomeScreen.kt    # Main dashboard with promo banner and grid
│   │   ├── ProductDetailScreen.kt # Full view of a single product
│   │   └── SplashScreen.kt  # Onboarding/Welcome screen
│   └── theme/
│       ├── Color.kt         # Custom color scheme (Orange #FF6B35)
│       ├── Theme.kt         # Material 3 theme configuration
│       └── Type.kt          # Typography settings
├── viewmodel/
│   └── CartViewModel.kt     # MVVM ViewModel managing cart state
└── MainActivity.kt          # Entry point and root Scaffold
```

## How to Open in Android Studio

1.  Open Android Studio (Hedgehog 2023.1.1 or newer).
2.  Select **File > Open**.
3.  Navigate to the `Sportstore` root folder and click **OK**.
4.  Wait for Gradle to sync (ensure you have an active internet connection).

## How to Add Product Images

The app expects 8 images in the `app/src/main/res/drawable` folder with the following names:
*   `product_1.png` (Nike Air Max)
*   `product_2.png` (Nike Crater Impact)
*   `product_3.png` (Adidas Pro Bounce)
*   `product_4.png` (Puma Future Z)
*   `product_5.png` (Wilson Pro Tennis Racket)
*   `product_6.png` (Spalding NBA Basketball)
*   `product_7.png` (Nike Premier League Ball)
*   `product_8.png` (Dri-FIT Sports Jersey)

*Note: If these files are missing, the project will show compilation errors. You can use any square PNG/JPG images and rename them accordingly.*

## How to Run

1.  **Emulator:** Select a device (e.g., Pixel 7) and click the **Run** (green triangle) button.
2.  **Real Device:** Enable "USB Debugging" on your phone, connect it via USB, select it in the device dropdown, and click **Run**.

## Screenshots

| Splash Screen | Home Screen | Product Detail | Cart Screen |
| :---: | :---: | :---: | :---: |
| [Placeholder] | [Placeholder] | [Placeholder] | [Placeholder] |

## Tech Stack
*   **Language:** Kotlin
*   **UI:** Jetpack Compose (Material 3)
*   **Architecture:** MVVM
*   **Navigation:** Jetpack Navigation Compose
*   **Image Loading:** Coil

## Author
*   **Student Name:** [Your Name]
*   **Course:** CS2430 Mobile Computing
*   **University:** Lakehead University

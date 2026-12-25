# SALSA MIE AYAM

A simple Android app displaying a menu of noodle dishes with detailed information.

## Features

- **Home Screen**: Browse 5 delicious noodle dishes with images, names, and prices
- **Detail Screen**: View full description, ingredients, and pricing for each dish
- **Bright Colors**: Orange, red, and yellow theme for an appetizing look
- **Beginner-Friendly**: Clean code with comments for easy understanding

## Project Structure

```
app/src/main/
├── java/com/salsaMieAyam/
│   ├── MainActivity.kt          # Home screen with dish list
│   ├── DetailActivity.kt        # Detail screen for selected dish
│   ├── NoodleDish.kt           # Data model and repository
│   └── DishAdapter.kt          # RecyclerView adapter
├── res/
│   ├── layout/
│   │   ├── activity_main.xml    # Main screen layout
│   │   ├── activity_detail.xml  # Detail screen layout
│   │   └── item_dish.xml        # Dish list item layout
│   ├── drawable/               # Drawable resources (placeholder images)
│   ├── values/
│   │   ├── strings.xml         # String resources
│   │   ├── colors.xml          # Color palette
│   │   └── styles.xml          # App theme
│   └── AndroidManifest.xml     # App manifest
```

## Building

To build the APK:

```bash
./gradlew build
```

The APK will be generated at:
```
app/build/outputs/apk/debug/app-debug.apk
```

For release APK:

```bash
./gradlew assembleRelease
```

## Menu Items

1. **Mie Ayam Kuning** - Rp 20.000 - Classic yellow noodles with chicken
2. **Mie Ayam Pedas** - Rp 22.000 - Spicy version with extra chili
3. **Mie Ayam Kuah** - Rp 21.000 - Noodles in rich broth
4. **Mie Ayam Goreng** - Rp 23.000 - Fried noodles version
5. **Mie Ayam Special** - Rp 25.000 - Premium version with premium ingredients

## Code Notes

- **Kotlin**: Modern Android development language
- **Data Model**: Simple `NoodleDish` class with repository pattern
- **RecyclerView**: Efficient list display with custom adapter
- **View Binding**: Type-safe view references
- **Material Design**: Following Android Material guidelines

## Requirements

- Android SDK 21 (Lollipop) or higher
- Android Studio with Gradle support

## Author

Built for a friend who loves noodles! 🍜

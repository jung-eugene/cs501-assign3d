# CS 501 Individual Assignment 3 Question 4

## Explanation
- Implements a `Scaffold` layout with three key parts:
  - **Top bar** displaying the app title.
  - **Bottom navigation bar** with three items: Home, Settings, Profile.
  - **Floating Action Button (FAB)** that shows a **Snackbar** message when tapped.
- The main content area updates to reflect the currently selected bottom navigation item.
- Proper `innerPadding` is applied so that the content does not overlap with the top bar, bottom bar, or FAB.

## How to Use
1. Run the app on an emulator or device (or view in the `@Preview`).
2. Tap a bottom bar icon (**Home**, **Settings**, or **Profile**) to update the screen content.
3. Tap the **FAB (+ icon)** to display a **Snackbar** at the bottom of the screen.

## Implementation
- `Scaffold` is used to combine the UI elements.
- **TopAppBar**: Displays a static title `"App Title"`.
- **BottomAppBar**: Contains three `IconButton`s for navigation, updating `selectedItem` state.
- **FloatingActionButton**: Triggers a coroutine to show a Snackbar via `SnackbarHostState`.
- **Content**: A `Box` with `Modifier.padding(innerPadding)` ensures content respects Scaffold insets.

# JavaFX Lab 9 - Complete Implementation

## Project Overview
This JavaFX application demonstrates advanced GUI components and event handling across multiple pages.

## Features Implemented

### 1. **Sample Application Page** (`sample.fxml`)
Demonstrates all required GUI components:

#### MenuBar with Menus:
- **File Menu**: New, Open, Save, Exit
- **Edit Menu**: Cut, Copy, Paste
- **Help Menu**: Documentation, Support
- **About Us Menu**: About, Version

#### Components:
- **TextArea**: Multi-line text input at the top with Lorem ipsum text
- **SplitPane**: Divides the interface into two sections
  - **Left Section**:
    - ListView with 5 items
    - ImageView below the list (displays selected images)
  - **Right Section**:
    - PieChart with 12 colorful segments
- **Status Bar**: Shows event messages at the bottom

#### Event Handling:
- Menu item clicks trigger actions and update status bar
- ListView selection changes the ImageView
- PieChart segments show hover effects with status updates
- Cut/Copy/Paste operations work with the TextArea

### 2. **Enhanced Registration Form** (`registration.fxml`)
A beautifully styled 2-page registration form:

#### Page 1 - Registration:
- **Styling**: Gradient background, card-style layout with shadows
- **Fields**:
  - First Name (with validation)
  - Last Name (with validation)
  - Gender (Male/Female radio buttons)
  - Mobile (with number validation 10-15 digits)
  - Address (multi-line TextArea)
- **Buttons**:
  - SUBMIT: Submit form and navigate to confirmation (with hover effects)
  - RESET: Clear all fields
  - VIEW SAMPLE: Navigate to sample app page

#### Page 2 - Confirmation (`confirmation.fxml`):
- **Displays**: All submitted data in a clean, styled layout
- **Features**:
  - Success checkmark and message
  - Formatted data display
  - Navigation buttons:
    - Back to Registration
    - View Sample App

### 3. **Navigation System**
The app supports seamless navigation between:
- Registration Form → Confirmation Page
- Registration Form → Sample App
- Confirmation Page → Registration Form
- Confirmation Page → Sample App

## Files Created/Modified

### FXML Files:
1. `registration.fxml` - Enhanced registration form
2. `confirmation.fxml` - Enhanced confirmation page
3. `sample.fxml` - Sample app with all components

### Java Controllers:
1. `RegistrationController.java` - Handles registration logic
2. `ConfirmationController.java` - Displays confirmation data
3. `SampleController.java` - Handles all sample app events

### Supporting Classes:
1. `RegistrationData.java` - Data transfer object
2. `App.java` - Main application with navigation support

## How to Run

```bash
mvn clean javafx:run
```

Or if using Maven Daemon:
```bash
mvnd clean javafx:run
```

## Application Flow

1. **Start**: Application opens with Registration Form
2. **Fill Form**: User enters their details
3. **Submit**: Validates and navigates to Confirmation
4. **View Sample**: Can navigate to Sample App from any page
5. **Navigate**: Use buttons to move between pages

## Event Handling Examples

### Menu Events:
- File → New: Clears text area
- Edit → Copy: Copies selected text
- Help → About: Shows information dialog

### Mouse Events:
- ListView Click: Updates ImageView
- PieChart Hover: Updates status bar
- Button Hover: Changes button color

### Form Events:
- Submit: Validates and passes data
- Reset: Clears all form fields
- Radio Selection: Captures gender choice

## Styling Highlights

- Modern gradient backgrounds
- Card-based layouts with drop shadows
- Hover effects on buttons
- Color-coded buttons (blue for primary, green for success, gray for reset)
- Clean typography with proper spacing
- Responsive layouts

## Validation Features

- Empty field checking
- Mobile number format validation (10-15 digits)
- Alert dialogs for user feedback
- Form reset functionality

---

**Created for**: SCD Lab 9
**Date**: November 24, 2025
**Status**: ✅ Complete

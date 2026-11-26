# JLearn

A desktop student and course management application built with Java Swing and styled using the FlatLaf look-and-feel library.

## Overview

JLearn is an object-oriented desktop interface designed to manage users, roles, and course permissions. It separates domain models from the graphical interface and uses `FlatMacDarkLaf` for a dark-mode window layout with a unified title bar and custom-styled Swing components.

### Current Features
* **Role-Based User Model:** Abstract `User` base class extended by `Admin` and `Student` roles, utilizing `EnumSet` and permission enums (`ADD_COURSE`, `REMOVE_COURSE`, `VIEW_COURSE`, etc.) to manage access privileges.
* **Authentication & Registration UI:** Modal dialogs (`LoginDialog` and `RegisterDialog`) wired with custom event listeners (`ButtonListener`) and basic credential validation.
* **Modern Swing Styling:** Custom FlatLaf client properties for unified title panes, centered window titles, and hover/pressed button states via a central `Utility` class.

## Project Structure

```text
JLearn/
├── pom.xml                                  # Maven configuration (Java 25 & FlatLaf 3.8)
└── src/main/java/com/jlearn/
    ├── Main.java                            # Entry point; initializes FlatMacDarkLaf and launches the UI
    ├── core/                                # Domain models, roles & permission logic
    │   ├── User.java                        # Abstract base class for system users
    │   ├── Admin.java                       # Admin role with course creation/deletion and full permissions
    │   ├── Student.java                     # Student role with view-only course and profile permissions
    │   ├── Course.java                      # Course storage and permission-checked operations
    │   └── Permissions.java                 # Enum defining role capabilities
    └── ui/                                  # Swing windows, dialogs & styling helpers
        ├── JuiState.java                    # Base window, toolbar, menu bar, and frame state setup
        ├── Interactive.java                 # Event handling, dialog triggers, and authentication logic
        ├── LoginDialog.java                 # Modal login prompt
        ├── RegisterDialog.java              # Modal user registration prompt
        ├── Init.java                        # UI component enums (Buttons, Menus, Fields)
        ├── ButtonListener.java              # Functional interface adapter for MouseListener
        ├── Colors.java                      # Hex color constants for component styling
        └── Utility.java                     # Helper methods for component layout and FlatLaf styling
```

## Prerequisites

* **Java Development Kit (JDK):** JDK 25
* **Apache Maven:** For building the project and resolving FlatLaf (`3.8`) and `flatlaf-extras` (`3.8`) automatically.

## How to Run

1. **Clone the repository:**
   ```bash
   git clone https://github.com/htg2387-debug/JLearn
   cd JLearn
   ```

2. **Build the project with Maven:**
   ```bash
   mvn clean compile
   ```

3. **Run the application:**
   ```bash
   mvn exec:java -Dexec.mainClass="com.jlearn.Main"
   ```

*(Alternatively, open the `JLearn` folder in VS Code, IntelliJ IDEA, or Eclipse and run `Main.java` directly.)*

## Default Test Credentials

* **Username:** `abc`
* **Password:** `123`

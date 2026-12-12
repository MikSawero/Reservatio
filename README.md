# 🏨 Reservatio — Desktop Hotel Directory & Booking Workspace (JavaFX)

![CI Status](https://github.com/MikSawero/Reservatio/actions/workflows/ci.yml/badge.svg)

A desktop hotel catalog and user management application built with **Java**, **JavaFX (FXML)**, **Maven**, and **SQLite**, structured around the **MVC (Model-View-Controller)** architectural pattern with accessibility features, keyboard shortcuts, and automated unit tests using **JUnit 5** and **Mockito**.

---

## 🚀 Key Features

* **MVC Architecture & Modular Java (`module-info.java`):**
  * Clear separation between data models (`ReservatioModel`, `User`, `ReservatioModelList`, `UserList`), controllers (`ReservatioController`, `ReservatioDataBaseController`), custom exceptions, and FXML views.
* **User Authentication & Persistence:**
  * Welcome, login, and registration panels backed by a **SQLite** database via JDBC (`PreparedStatement` queries for safe user insertion and lookup).
* **Hotel Catalog & Custom ListView Rendering:**
  * Loads structured hotel records from `HotelData.txt` (with interactive fallback file prompt via `TextInputDialog` if missing) and renders entries using custom FXML cells (`HotelCellController`).
* **Accessibility & Keyboard-First UX:**
  * Full keyboard shortcut accelerators across all panels (`Ctrl+L` login, `Ctrl+R` register, `Ctrl+F` search focus, `Ctrl+S` search trigger, `Ctrl+Enter` submit), tooltips, and screen-reader accessible descriptions (`AccessibleText`).
* **Unit Testing Suite:**
  * Automated unit and parameterized tests (`@ParameterizedTest` with `@CsvSource`) covering hotel list indexing, boundary exceptions, file loading errors, and user authentication using **JUnit 5** and **Mockito**.

---

## 🛠️ Tech Stack

* **Language & Runtime:** Java 17+ (JPMS Modules)
* **UI Framework:** JavaFX (`javafx.controls`, `javafx.fxml`)
* **Database:** SQLite (`sqlite-jdbc`)
* **Build Tool:** Apache Maven (`pom.xml`)
* **Testing:** JUnit 5 (Jupiter), Mockito

---

## 📂 Project Structure

    Reservatio/
    ├── src/
    │   ├── main/
    │   │   ├── java/
    │   │   │   ├── module-info.java
    │   │   │   └── pl/polsl/lab/ms306698/reservatioapp/
    │   │   │       ├── App.java                        # JavaFX Application entry point
    │   │   │       ├── controller/                     # Business logic & SQLite JDBC controller
    │   │   │       ├── exceptions/                     # Custom checked exceptions
    │   │   │       ├── model/                          # Java records, collections & UserService interface
    │   │   │       └── view/                           # FXML UI controllers & custom ListCell
    │   │   └── resources/
    │   │       └── pl/polsl/lab/ms306698/reservatioapp/ # FXML layout definitions
    │   └── test/
    │       └── java/
    │           └── pl/polsl/lab/ms306698/reservatioapp/ # JUnit 5 & Mockito test suites
    ├── HotelData.txt                                   # Default hotel dataset
    ├── pom.xml                                         # Maven build & dependency configuration
    └── README.md

---

## ⚙️ Getting Started

### Prerequisites

* **JDK 17** or newer
* **Apache Maven 3.8+**

### Build & Run the Application

1. **Clone the repository:**

       git clone https://github.com/MikSawero/Reservatio.git
       cd Reservatio

2. **Compile and launch with JavaFX Maven plugin:**

       mvn clean javafx:run

---

## 🧪 Running Unit Tests

Execute the JUnit 5 & Mockito test suite via Maven:

    mvn test
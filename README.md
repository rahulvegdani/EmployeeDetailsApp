# Employee Details App

An Android application developed using **Java and XML** that fetches employee information from a remote JSON API and displays it in a simple, user-friendly interface.

## Project Overview

The Employee Details App displays a list of employees retrieved from an online JSON API. Users can select an employee to view their individual details, including name, age, and salary.

## Features

- Fetches employee data from a remote JSON API.
- Displays all employees using Android ListView.
- Opens a separate Activity when an employee is selected.
- Displays employee name, age, and salary.
- Handles API errors with user-friendly messages.
- Uses background threading for network operations.

## Technologies Used

- **Language:** Java
- **UI:** XML
- **IDE:** Android Studio
- **Platform:** Android
- **API:** REST API (JSON)
- **Networking:** HttpURLConnection
- **JSON Parsing:** org.json
- **Version Control:** Git and GitHub

## API Used

Employee JSON API:

https://aamras.com/dummy/EmployeeDetails.json

## Application Screenshots

Screenshots of the Employee Directory and Employee Details screens can be added here.

## How to Run

1. Clone this repository:
   ```bash
   git clone https://github.com/rahulvegdani/EmployeeDetailsApp.git
   ```
2. Open the project in Android Studio.
3. Allow Gradle to sync.
4. Run the application on an Android emulator or physical Android device.
5. Ensure the device has an internet connection.

## Project Structure

- `MainActivity.java` – Displays the employee list.
- `Employee.java` – Employee data model.
- `EmployeeRepository.java` – Fetches and parses employee JSON data.
- `EmployeeDetailsActivity.java` – Displays selected employee details.
- `activity_main.xml` – Employee directory layout.
- `activity_employee_details.xml` – Employee details layout.

## Developer

**Rahul Vegdani**

GitHub: https://github.com/rahulvegdani

---

Developed as part of an Android Developer Internship assignment.

# HOSPITAL EMERGENCY TRIAGE AND PATIENT PROCESSING SYSTEM

## JAVA PROGRAMMING FINAL PROJECT

### TEAM 01

**Group Members:**

- LIMBAGA, MA. DANIELA AGATHA
- REAMBONANCIA, KYLA MAE
- BERING, GERALD

---

## 1. PROJECT DESCRIPTION

The Hospital Emergency Triage and Patient Processing System is a Java-based desktop application designed to manage emergency patients efficiently.

The system helps hospital staff register patients, assess their medical urgency, allocate available treatment rooms, process diagnostic requests, and generate hospital service reports.

It uses Java multithreading to allow multiple hospital workers to perform different tasks concurrently while maintaining accurate patient records.

## 2. PROJECT OBJECTIVES

- To develop an emergency patient management system.
- To register and validate patient information.
- To classify patients according to their urgency.
- To prioritize patients using triage categories.
- To allocate available treatment rooms.
- To process diagnostic requests.
- To record treatment outcomes.
- To generate waiting-time and service reports.
- To demonstrate Java multithreading.

## 3. TECHNOLOGIES USED

- Java JDK 17 or later
- Java Swing
- Java AWT
- Java Threads and Runnable
- Java Collections Framework
- Git and GitHub
- jGRASP IDE

## 4. SYSTEM FEATURES

### A. Patient Registration
- Register new emergency patients.
- Record patient ID and full name.
- Record patient age and symptoms.
- Record arrival time.
- Validate patient information.
- Prevent duplicate patient records.

### B. Emergency Triage
- Assess patient urgency.
- Classify patients into triage categories.
- Prioritize emergency cases.
- Organize patients for processing.

### C. Room Allocation
- Check available treatment rooms.
- Assign rooms to patients.
- Prevent duplicate room assignments.
- Handle unavailable treatment rooms.

### D. Diagnostic Processing
- Create diagnostic requests.
- Process pending diagnostic requests.
- Monitor diagnostic request status.

### E. Treatment Processing
- Record patient treatment outcomes.
- Manage treatment records.
- Support discharge and transfer information.

### F. Multithreading
- Execute multiple hospital workers.
- Process different hospital tasks concurrently.
- Coordinate worker execution.
- Prevent conflicting operations.

### G. Report Generation
- Display total registered patients.
- Summarize waiting patients.
- Display patients receiving treatment.
- Summarize discharged patients.
- Summarize transferred patients.
- Calculate waiting-time statistics.

## 5. PROJECT STRUCTURE

```text
Hospital Project/
│
├── screenshots/
│   └── .gitkeep
│
├── src/
│   ├── exception/
│   ├── gui/
│   ├── interfaces/
│   ├── model/
│   ├── service/
│   ├── worker/
│   └── Main.java
│
├── test/
│   └── HospitalSystemTest.java
│
├── results/
│   └── TEST-RESULTS.md
│
└── README.md
```

## 6. SYSTEM REQUIREMENTS

- Java Development Kit (JDK) 17 or later
- jGRASP IDE
- Windows, Linux, or macOS
- Git and GitHub

## 7. HOW TO INSTALL AND RUN

1. Install Java JDK 17 or later.
2. Install jGRASP.
3. Clone the project repository from GitHub.
4. Open the Java project files in jGRASP.
5. Compile the source files.
6. Run Main.java.
7. Follow the instructions displayed by the application.

## 8. TESTING

The system includes a testing program:

`test/HospitalSystemTest.java`

Testing documentation is available in:

`results/TEST-RESULTS.md`

The testing process covers patient registration, validation, triage, room allocation, diagnostic processing, concurrent execution, and report generation.

## 9. SCREENSHOTS

Application screenshots and testing evidence will be stored in the `screenshots` folder.

## 10. PROJECT PURPOSE

This project demonstrates the application of object-oriented programming, Java graphical user interfaces, exception handling, Java collections, and multithreading in a hospital emergency management environment.

---

**JAVA PROGRAMMING FINAL PROJECT**

**TEAM 01**

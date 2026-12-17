# java-final-group-01
# Hospital Emergency Triage System - Team 01

## Members & Responsibilities
- LIMBAGA - Member 1: Patient Registration, Triage Rules, Patient Model, Validation Tests
- BERING - Member 2: Room Allocation, Shared-Room Protection, Workers, Concurrency Tests
- REAMBONANCIA - Member 3: Diagnostics, Swing/AWT GUI, Reports, Integration Tests, README

## How to Compile & Run
cd src
javac *.java
java Main
java HospitalTest

## Features
- Priority Queue: CRITICAL > URGENT > ROUTINE, then Arrival Time, then Patient ID
- 3 Rooms only, no double-assign
- Multithreading: TriageWorker, RoomAllocationWorker, DiagnosticWorker, ReportWorker
- Synchronization: synchronized + lock objects
- Deadlock Prevention: Lock Ordering (patientLock -> roomLock -> diagnosticLock)
- Exceptions: Checked (InvalidPatientRecordException), Unchecked (RoomUnavailableException, DuplicatePatientException)
- GUI: Swing + AWT, BorderLayout, GridLayout, FlowLayout, ActionListener, WindowListener
- No join() on EDT - workers run in background threads

## Git Commits
- Member 1: feat(patient): registration + triage + validation
- Member 2: feat(room): allocation + workers + concurrency tests
- Member 3: feat(gui): diagnostics + GUI + reports + integration

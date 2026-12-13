
package model;

import java.time.LocalDateTime;
import java.time.Duration;

public class Patient {

    // Patient information
    private String patientId;
    private String name;
    private int age;
    private String symptoms;
    private LocalDateTime arrivalTime;
    private String triageCategory;
    private String status;

    // Treatment information
    private LocalDateTime treatmentStartTime;
    private LocalDateTime treatmentEndTime;
    private String assignedRoom;

    // Constructor
    public Patient(String patientId, String name, int age,
                   String symptoms, LocalDateTime arrivalTime,
                   String triageCategory) {

        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.symptoms = symptoms;
        this.arrivalTime = arrivalTime;
        this.triageCategory = triageCategory;
        this.status = "WAITING";
        this.assignedRoom = null;
    }

    // Getters
    public String getPatientId() {
        return patientId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getSymptoms() {
        return symptoms;
    }

    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }

    public String getTriageCategory() {
        return triageCategory;
    }

    public String getStatus() {
        return status;
    }

    public String getAssignedRoom() {
        return assignedRoom;
    }

    public LocalDateTime getTreatmentStartTime() {
        return treatmentStartTime;
    }

    public LocalDateTime getTreatmentEndTime() {
        return treatmentEndTime;
    }

    // Setters
    public void setStatus(String status) {
        this.status = status;
    }

    public void setTriageCategory(String triageCategory) {
        this.triageCategory = triageCategory;
    }

    public void setAssignedRoom(String assignedRoom) {
        this.assignedRoom = assignedRoom;
    }

    // Start treatment
    public void startTreatment() {
        this.treatmentStartTime = LocalDateTime.now();
        this.status = "IN_TREATMENT";
    }

    // End treatment
    public void endTreatment() {
        this.treatmentEndTime = LocalDateTime.now();
    }

    // Calculate waiting time in minutes
    public long getWaitingTime() {

        LocalDateTime endTime = (treatmentStartTime != null)
                ? treatmentStartTime
                : LocalDateTime.now();

        return Duration.between(arrivalTime, endTime).toMinutes();
    }

    // Calculate treatment duration in minutes
    public long getTreatmentDuration() {

        if (treatmentStartTime == null) {
            return 0;
        }

        LocalDateTime endTime = (treatmentEndTime != null)
                ? treatmentEndTime
                : LocalDateTime.now();

        return Duration.between(
                treatmentStartTime, endTime
        ).toMinutes();
    }

    // Display patient information
    @Override
    public String toString() {

        return "Patient ID: " + patientId +
               "\nName: " + name +
               "\nAge: " + age +
               "\nSymptoms: " + symptoms +
               "\nArrival Time: " + arrivalTime +
               "\nTriage Category: " + triageCategory +
               "\nStatus: " + status +
               "\nAssigned Room: " + assignedRoom;
    }
}

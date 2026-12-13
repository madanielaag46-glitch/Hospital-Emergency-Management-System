
package model;

public class TreatmentRoom {

    private String roomId;
    private String roomName;
    private boolean available;
    private String assignedPatientId;

    // Constructor
    public TreatmentRoom(String roomId, String roomName) {
        this.roomId = roomId;
        this.roomName = roomName;
        this.available = true;
        this.assignedPatientId = null;
    }

    // Getters
    public String getRoomId() {
        return roomId;
    }

    public String getRoomName() {
        return roomName;
    }

    public boolean isAvailable() {
        return available;
    }

    public String getAssignedPatientId() {
        return assignedPatientId;
    }

    // Assign patient to room
    public synchronized boolean assignPatient(String patientId) {

        if (!available) {
            return false;
        }

        this.available = false;
        this.assignedPatientId = patientId;

        return true;
    }

    // Release room
    public synchronized void releaseRoom() {

        this.available = true;
        this.assignedPatientId = null;
    }

    // Display room information
    @Override
    public String toString() {

        return "Room ID: " + roomId +
               "\nRoom Name: " + roomName +
               "\nStatus: " + (available ? "AVAILABLE" : "OCCUPIED") +
               "\nAssigned Patient: " +
               (assignedPatientId == null ? "None" : assignedPatientId);
    }
}

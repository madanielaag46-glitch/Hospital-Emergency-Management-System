
package model;

public class TreatmentRoom {

    private String roomId;
    private String roomName;
    private String assignedPatientId;
    private boolean available;

    public TreatmentRoom(String roomId, String roomName) {

        this.roomId = roomId;
        this.roomName = roomName;
        this.assignedPatientId = null;
        this.available = true;
    }

    public String getRoomId() {
        return roomId;
    }

    public String getRoomName() {
        return roomName;
    }

    public String getAssignedPatientId() {
        return assignedPatientId;
    }

    public synchronized boolean isAvailable() {
        return available;
    }

    public synchronized boolean assignPatient(String patientId) {

        if (!available || patientId == null ||
            patientId.isBlank()) {
            return false;
        }

        assignedPatientId = patientId;
        available = false;

        return true;
    }

    public synchronized void releaseRoom() {

        assignedPatientId = null;
        available = true;
    }

    @Override
    public String toString() {

        return "Room ID: " + roomId +
               "\nRoom Name: " + roomName +
               "\nAvailable: " + available +
               "\nAssigned Patient: " + assignedPatientId;
    }
}

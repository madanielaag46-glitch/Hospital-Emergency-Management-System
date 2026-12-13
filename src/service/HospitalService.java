
package service;

import model.Patient;
import model.TreatmentRoom;
import model.DiagnosticRequest;
import model.TreatmentOutcome;

import exception.InvalidPatientRecordException;
import exception.DuplicatePatientException;
import exception.RoomUnavailableException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class HospitalService {

    // Hospital records
    private final ArrayList<Patient> patients;
    private final ArrayList<DiagnosticRequest> diagnosticRequests;
    private final ArrayList<TreatmentOutcome> treatmentOutcomes;

    // Available treatment rooms
    private final TreatmentRoom[] rooms;

    // Rejected registration counter
    private int rejectedRecords;

    // Constructor
    public HospitalService() {

        patients = new ArrayList<>();
        diagnosticRequests = new ArrayList<>();
        treatmentOutcomes = new ArrayList<>();

        rejectedRecords = 0;

        // Initialize hospital treatment rooms
        rooms = new TreatmentRoom[5];

        rooms[0] = new TreatmentRoom("R001", "Emergency Room 1");
        rooms[1] = new TreatmentRoom("R002", "Emergency Room 2");
        rooms[2] = new TreatmentRoom("R003", "Emergency Room 3");
        rooms[3] = new TreatmentRoom("R004", "Emergency Room 4");
        rooms[4] = new TreatmentRoom("R005", "Emergency Room 5");
    }

    // Validate patient information
    private void validatePatient(Patient patient)
            throws InvalidPatientRecordException {

        if (patient == null) {
            throw new InvalidPatientRecordException(
                "Patient record cannot be empty."
            );
        }

        if (patient.getPatientId() == null ||
            patient.getPatientId().isBlank()) {

            throw new InvalidPatientRecordException(
                "Patient ID is required."
            );
        }

        if (patient.getName() == null ||
            patient.getName().isBlank()) {

            throw new InvalidPatientRecordException(
                "Patient name is required."
            );
        }

        if (patient.getAge() < 1 || patient.getAge() > 120) {

            throw new InvalidPatientRecordException(
                "Patient age must be between 1 and 120."
            );
        }

        if (patient.getSymptoms() == null ||
            patient.getSymptoms().isBlank()) {

            throw new InvalidPatientRecordException(
                "Patient symptoms are required."
            );
        }

        if (patient.getArrivalTime() == null ||
            patient.getArrivalTime().isAfter(LocalDateTime.now())) {

            throw new InvalidPatientRecordException(
                "Invalid patient arrival time."
            );
        }

        String category = patient.getTriageCategory();

        if (category == null ||
            !(category.equalsIgnoreCase("CRITICAL") ||
              category.equalsIgnoreCase("URGENT") ||
              category.equalsIgnoreCase("ROUTINE"))) {

            throw new InvalidPatientRecordException(
                "Invalid triage category."
            );
        }
    }

    // Register patient
    public synchronized void registerPatient(Patient patient)
            throws InvalidPatientRecordException,
                   DuplicatePatientException {

        try {

            // Validate patient record
            validatePatient(patient);

            // Check duplicate active patient ID
            for (Patient existing : patients) {

                if (existing.getPatientId().equalsIgnoreCase(
                        patient.getPatientId())
                    && !existing.getStatus().equals("DISCHARGED")
                    && !existing.getStatus().equals("TRANSFERRED")
                    && !existing.getStatus().equals("REJECTED")) {

                    throw new DuplicatePatientException(
                        "Patient ID " + patient.getPatientId()
                        + " is already active."
                    );
                }
            }

            // Add valid patient to records
            patients.add(patient);

        } catch (InvalidPatientRecordException e) {

            rejectedRecords++;
            throw e;

        }
    }

    // Search patient using ID
    public synchronized Patient findPatientById(String patientId) {

        for (Patient patient : patients) {

            if (patient.getPatientId().equalsIgnoreCase(patientId)) {
                return patient;
            }
        }

        return null;
    }

    // Get sorted waiting list
    public synchronized ArrayList<Patient> getSortedWaitingList() {

        ArrayList<Patient> waitingList = new ArrayList<>();

        for (Patient patient : patients) {

            if (patient.getStatus().equals("WAITING")) {
                waitingList.add(patient);
            }
        }

        // Priority: CRITICAL, URGENT, ROUTINE
        // Then arrival time, then patient ID
        Collections.sort(waitingList,
            Comparator
                .comparingInt((Patient p) ->
                    getTriagePriority(p.getTriageCategory()))
                .thenComparing(Patient::getArrivalTime)
                .thenComparing(Patient::getPatientId)
        );

        return waitingList;
    }

    // Triage priority rule
    public int getTriagePriority(String category) {

        if (category.equalsIgnoreCase("CRITICAL")) {
            return 1;
        }

        if (category.equalsIgnoreCase("URGENT")) {
            return 2;
        }

        if (category.equalsIgnoreCase("ROUTINE")) {
            return 3;
        }

        return 4;
    }

    // Assign available treatment room
    public synchronized TreatmentRoom assignRoom(String patientId) {

        Patient patient = findPatientById(patientId);

        if (patient == null ||
            !patient.getStatus().equals("WAITING")) {

            throw new IllegalStateException(
                "Patient is not available for room assignment."
            );
        }

        for (TreatmentRoom room : rooms) {

            if (room.isAvailable()) {

                if (room.assignPatient(patientId)) {

                    patient.setAssignedRoom(room.getRoomId());
                    patient.startTreatment();

                    return room;
                }
            }
        }

        throw new RoomUnavailableException(
            "No available treatment rooms."
        );
    }

    // Release treatment room
    public synchronized void releaseRoom(String patientId) {

        Patient patient = findPatientById(patientId);

        if (patient == null) {
            throw new IllegalArgumentException(
                "Patient not found."
            );
        }

        String roomId = patient.getAssignedRoom();

        if (roomId == null) {
            throw new IllegalStateException(
                "Patient has no assigned room."
            );
        }

        for (TreatmentRoom room : rooms) {

            if (room.getRoomId().equals(roomId) &&
                patientId.equalsIgnoreCase(room.getAssignedPatientId())) {

                patient.endTreatment();
                room.releaseRoom();
                patient.setAssignedRoom(null);

                return;
            }
        }

        throw new IllegalStateException(
            "Assigned room could not be found."
        );
    }

    // Add diagnostic request
    public synchronized void addDiagnosticRequest(
            DiagnosticRequest request) {

        if (request == null ||
            findPatientById(request.getPatientId()) == null) {

            throw new IllegalArgumentException(
                "Invalid diagnostic request or patient."
            );
        }

        diagnosticRequests.add(request);
    }

    // Add treatment outcome
    public synchronized void addTreatmentOutcome(
            TreatmentOutcome outcome) {

        if (outcome == null ||
            findPatientById(outcome.getPatientId()) == null) {

            throw new IllegalArgumentException(
                "Invalid treatment outcome or patient."
            );
        }

        treatmentOutcomes.add(outcome);
    }

    // Get patient records
    public synchronized ArrayList<Patient> getPatients() {
        return new ArrayList<>(patients);
    }

    // Get treatment rooms
    public synchronized TreatmentRoom[] getRooms() {
        return rooms.clone();
    }

    // Get diagnostic requests
    public synchronized ArrayList<DiagnosticRequest>
            getDiagnosticRequests() {

        return new ArrayList<>(diagnosticRequests);
    }

    // Get treatment outcomes
    public synchronized ArrayList<TreatmentOutcome>
            getTreatmentOutcomes() {

        return new ArrayList<>(treatmentOutcomes);
    }

    // Get rejected record count
    public synchronized int getRejectedRecords() {
        return rejectedRecords;
    }

    // Count completed patients
    public synchronized int getCompletedPatients() {

        int count = 0;

        for (Patient patient : patients) {

            if (patient.getStatus().equals("DISCHARGED") ||
                patient.getStatus().equals("TRANSFERRED")) {

                count++;
            }
        }

        return count;
    }
}

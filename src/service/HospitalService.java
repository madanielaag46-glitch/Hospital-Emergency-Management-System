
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

    // Treatment rooms
    private final TreatmentRoom[] rooms;

    // Rejected patient records
    private int rejectedRecords;

    // Constructor
    public HospitalService() {

        patients = new ArrayList<>();
        diagnosticRequests = new ArrayList<>();
        treatmentOutcomes = new ArrayList<>();

        rejectedRecords = 0;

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

        if (patient.getAge() < 1 ||
            patient.getAge() > 120) {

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

            validatePatient(patient);

            // Check duplicate patient ID
            for (Patient existing : patients) {

                if (existing.getPatientId().equalsIgnoreCase(
                        patient.getPatientId().trim())) {

                    String status = existing.getStatus();

                    if (status == null ||
                        !(status.equalsIgnoreCase("DISCHARGED") ||
                          status.equalsIgnoreCase("TRANSFERRED") ||
                          status.equalsIgnoreCase("REJECTED"))) {

                        throw new DuplicatePatientException(
                            "Patient ID already exists: "
                            + patient.getPatientId()
                        );
                    }
                }
            }

            // Register valid patient
            patients.add(patient);

        } catch (InvalidPatientRecordException e) {

            rejectedRecords++;
            throw e;
        }
    }

    // Find patient by ID
    public synchronized Patient findPatientById(String patientId) {

        if (patientId == null || patientId.isBlank()) {
            return null;
        }

        for (Patient patient : patients) {

            if (patient.getPatientId().equalsIgnoreCase(
                    patientId.trim())) {

                return patient;
            }
        }

        return null;
    }

    // Get sorted waiting list
    public synchronized ArrayList<Patient> getSortedWaitingList() {

        ArrayList<Patient> waitingList = new ArrayList<>();

        for (Patient patient : patients) {

            if ("WAITING".equalsIgnoreCase(patient.getStatus())) {
                waitingList.add(patient);
            }
        }

        // Priority:
        // 1. CRITICAL
        // 2. URGENT
        // 3. ROUTINE
        // Then arrival time and patient ID

        Collections.sort(
            waitingList,

            Comparator
                .comparingInt((Patient p) ->
                    getTriagePriority(p.getTriageCategory()))

                .thenComparing(Patient::getArrivalTime)

                .thenComparing(
                    Patient::getPatientId,
                    String.CASE_INSENSITIVE_ORDER
                )
        );

        return waitingList;
    }

    // Triage priority rule
    public int getTriagePriority(String category) {

        if (category == null) {
            return 4;
        }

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

    // Assign treatment room
    public synchronized TreatmentRoom assignRoom(String patientId) {

        Patient patient = findPatientById(patientId);

        if (patient == null ||
            !"WAITING".equalsIgnoreCase(patient.getStatus())) {

            throw new IllegalStateException(
                "Patient is not available for room assignment."
            );
        }

        // Find available room
        for (TreatmentRoom room : rooms) {

            if (room.isAvailable()) {

                if (room.assignPatient(patient.getPatientId())) {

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

        if (roomId == null || roomId.isBlank()) {

            throw new IllegalStateException(
                "Patient has no assigned room."
            );
        }

        for (TreatmentRoom room : rooms) {

            if (room.getRoomId().equalsIgnoreCase(roomId) &&
                patient.getPatientId().equalsIgnoreCase(
                    room.getAssignedPatientId())) {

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

        if (request == null) {

            throw new IllegalArgumentException(
                "Diagnostic request cannot be empty."
            );
        }

        Patient patient = findPatientById(request.getPatientId());

        if (patient == null) {

            throw new IllegalArgumentException(
                "Patient not found for diagnostic request."
            );
        }

        diagnosticRequests.add(request);
    }

    // Add treatment outcome
    public synchronized void addTreatmentOutcome(
            TreatmentOutcome outcome) {

        if (outcome == null) {

            throw new IllegalArgumentException(
                "Treatment outcome cannot be empty."
            );
        }

        Patient patient = findPatientById(outcome.getPatientId());

        if (patient == null) {

            throw new IllegalArgumentException(
                "Patient not found for treatment outcome."
            );
        }

        treatmentOutcomes.add(outcome);
    }

    // Get all patients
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

    // Get rejected records
    public synchronized int getRejectedRecords() {

        return rejectedRecords;
    }

    // Count completed patients
    public synchronized int getCompletedPatients() {

        int count = 0;

        for (Patient patient : patients) {

            String status = patient.getStatus();

            if ("DISCHARGED".equalsIgnoreCase(status) ||
                "TRANSFERRED".equalsIgnoreCase(status)) {

                count++;
            }
        }

        return count;
    }
}


package service;

import model.Patient;

public class TriageService {

    // Classify patient based on urgency
    public String classifyPatient(Patient patient) {

        if (patient == null) {
            throw new IllegalArgumentException(
                "Patient record cannot be null."
            );
        }

        String category = patient.getTriageCategory();

        if (category == null || category.isBlank()) {
            throw new IllegalArgumentException(
                "Triage category is required."
            );
        }

        if (category.equalsIgnoreCase("CRITICAL")) {
            return "CRITICAL";
        }

        if (category.equalsIgnoreCase("URGENT")) {
            return "URGENT";
        }

        if (category.equalsIgnoreCase("ROUTINE")) {
            return "ROUTINE";
        }

        throw new IllegalArgumentException(
            "Invalid triage category: " + category
        );
    }

    // Get priority number
    public int getPriority(String category) {

        switch (category.toUpperCase()) {

            case "CRITICAL":
                return 1;

            case "URGENT":
                return 2;

            case "ROUTINE":
                return 3;

            default:
                return 4;
        }
    }

    // Compare two patients by triage priority
    public boolean hasHigherPriority(
            Patient patient1, Patient patient2) {

        return getPriority(
            classifyPatient(patient1)
        ) < getPriority(
            classifyPatient(patient2)
        );
    }

    // Get triage description
    public String getTriageDescription(String category) {

        switch (category.toUpperCase()) {

            case "CRITICAL":
                return "Immediate emergency attention required.";

            case "URGENT":
                return "Requires prompt medical attention.";

            case "ROUTINE":
                return "Can wait for available medical staff.";

            default:
                return "Unknown triage category.";
        }
    }
}

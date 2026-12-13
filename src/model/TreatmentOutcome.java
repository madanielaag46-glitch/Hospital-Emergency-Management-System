
package model;

import java.time.LocalDateTime;

public class TreatmentOutcome {

    private String outcomeId;
    private String patientId;
    private String outcomeType;
    private String remarks;
    private LocalDateTime outcomeTime;

    // Constructor
    public TreatmentOutcome(String outcomeId, String patientId,
                            String outcomeType, String remarks) {

        this.outcomeId = outcomeId;
        this.patientId = patientId;
        this.outcomeType = outcomeType;
        this.remarks = remarks;
        this.outcomeTime = LocalDateTime.now();
    }

    // Getters
    public String getOutcomeId() {
        return outcomeId;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getOutcomeType() {
        return outcomeType;
    }

    public String getRemarks() {
        return remarks;
    }

    public LocalDateTime getOutcomeTime() {
        return outcomeTime;
    }

    // Display outcome information
    @Override
    public String toString() {

        return "Outcome ID: " + outcomeId +
               "\nPatient ID: " + patientId +
               "\nOutcome: " + outcomeType +
               "\nRemarks: " + remarks +
               "\nDate and Time: " + outcomeTime;
    }
}


package model;

import java.time.LocalDateTime;

public class DiagnosticRequest {

    private String requestId;
    private String patientId;
    private String diagnosticType;
    private String description;
    private LocalDateTime requestTime;
    private String status;

    // Constructor
    public DiagnosticRequest(String requestId, String patientId,
                             String diagnosticType, String description) {

        this.requestId = requestId;
        this.patientId = patientId;
        this.diagnosticType = diagnosticType;
        this.description = description;
        this.requestTime = LocalDateTime.now();
        this.status = "PENDING";
    }

    // Getters
    public String getRequestId() {
        return requestId;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getDiagnosticType() {
        return diagnosticType;
    }

    public String getDescription() {
        return description;
    }

    public LocalDateTime getRequestTime() {
        return requestTime;
    }

    public String getStatus() {
        return status;
    }

    // Update diagnostic status
    public void setStatus(String status) {
        this.status = status;
    }

    // Display diagnostic information
    @Override
    public String toString() {

        return "Request ID: " + requestId +
               "\nPatient ID: " + patientId +
               "\nDiagnostic Type: " + diagnosticType +
               "\nDescription: " + description +
               "\nRequest Time: " + requestTime +
               "\nStatus: " + status;
    }
}

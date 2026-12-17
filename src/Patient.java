public class Patient {
    private String patientId;
    private String name;
    private int age;
    private String symptoms;
    private String arrivalTime;
    private TriageCategory triageCategory;
    private PatientStatus status;
    private String assignedRoom;
    private long waitingTime;
    private long treatmentDuration;

    public Patient(String patientId, String name, int age, String symptoms, String arrivalTime, TriageCategory triageCategory) throws InvalidPatientRecordException {
        if (patientId == null || patientId.isBlank())
            throw new InvalidPatientRecordException("Patient ID cannot be blank");
        if (name == null || name.isBlank())
            throw new InvalidPatientRecordException("Name cannot be blank");
        if (age <= 0 || age > 130)
            throw new InvalidPatientRecordException("Invalid age: " + age);
        if (symptoms == null || symptoms.isBlank())
            throw new InvalidPatientRecordException("Symptoms cannot be blank");

        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.symptoms = symptoms;
        this.arrivalTime = arrivalTime;
        this.triageCategory = triageCategory;
        this.status = PatientStatus.WAITING;
    }

    // Getters / Setters
    public String getPatientId() { return patientId; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getSymptoms() { return symptoms; }
    public String getArrivalTime() { return arrivalTime; }
    public TriageCategory getTriageCategory() { return triageCategory; }
    public void setTriageCategory(TriageCategory c) { this.triageCategory = c; }
    public PatientStatus getStatus() { return status; }
    public void setStatus(PatientStatus s) { this.status = s; }
    public String getAssignedRoom() { return assignedRoom; }
    public void setAssignedRoom(String r) { this.assignedRoom = r; }
    public long getWaitingTime() { return waitingTime; }
    public void setWaitingTime(long w) { this.waitingTime = w; }
    public long getTreatmentDuration() { return treatmentDuration; }
    public void setTreatmentDuration(long d) { this.treatmentDuration = d; }

    @Override
    public String toString() {
        return patientId + " | " + name + " | " + triageCategory + " | " + status + " | Room: " + assignedRoom;
    }
}

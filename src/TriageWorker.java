// TriageWorker.java
public class TriageWorker extends Thread {
    private HospitalSystem system; private Patient patient;
    public TriageWorker(HospitalSystem s, Patient p){ this.system=s; this.patient=p; }
    @Override public void run(){
        try {
            System.out.println("TriageWorker validating: "+patient.getPatientId());
            Thread.sleep(500); // simulate work
            patient.setStatus(PatientStatus.ASSESSED);
            System.out.println("Triage done: "+patient.getPatientId());
        } catch (InterruptedException e){
            System.out.println("TriageWorker interrupted for "+patient.getPatientId());
            Thread.currentThread().interrupt();
        }
    }
}

// RoomAllocationWorker.java
class RoomAllocationWorker extends Thread {
    private HospitalSystem system; private Patient patient;
    public RoomAllocationWorker(HospitalSystem s, Patient p){ this.system=s; this.patient=p; }
    @Override public void run(){
        try {
            Thread.sleep(400);
            String room = system.assignRoom(patient);
            System.out.println("Room assigned: "+room+" to "+patient.getPatientId());
        } catch (RoomUnavailableException e){
            System.out.println("Room failed: "+e.getMessage());
        } catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }
    }
}

// DiagnosticWorker.java
class DiagnosticWorker extends Thread {
    private HospitalSystem system;
    public DiagnosticWorker(HospitalSystem s){ this.system=s; }
    @Override public void run(){
        try {
            Patient p;
            while((p = system.pollDiagnostic()) != null){
                System.out.println("Diagnosing: "+p.getPatientId());
                Thread.sleep(600);
                if(Thread.currentThread().isInterrupted()){
                    System.out.println("Diagnostic cancelled safely");
                    break;
                }
                p.setTreatmentDuration(30);
            }
        } catch (InterruptedException e){
            System.out.println("DiagnosticWorker interrupted - safe cancellation");
            Thread.currentThread().interrupt();
        }
    }
}

// ReportWorker.java
class ReportWorker extends Thread {
    private HospitalSystem system;
    public ReportWorker(HospitalSystem s){ this.system=s; }
    @Override public void run(){
        try { Thread.sleep(300); System.out.println(system.generateReport()); }
        catch (InterruptedException e){ Thread.currentThread().interrupt(); }
    }
}

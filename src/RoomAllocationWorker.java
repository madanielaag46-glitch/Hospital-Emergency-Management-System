public class RoomAllocationWorker extends Thread {
    private HospitalSystem system; private Patient patient;
    public RoomAllocationWorker(HospitalSystem s, Patient p){ this.system=s; this.patient=p; }
    @Override public void run(){
        try {
            System.out.println("[RoomWorker] Assigning room to "+patient.getPatientId());
            Thread.sleep(400);
            if (Thread.currentThread().isInterrupted()) { System.out.println("[RoomWorker] Cancelled"); return; }
            String room = system.assignRoom(patient);
            System.out.println("[RoomWorker] Assigned "+room+" to "+patient.getPatientId());
            Thread.sleep(300);
            System.out.println("[RoomWorker] Patient "+patient.getPatientId()+" in treatment");
        } catch (RoomUnavailableException e){
            System.out.println("[RoomWorker] FAILED: "+e.getMessage());
            patient.setStatus(PatientStatus.WAITING);
        } catch (InterruptedException e){
            System.out.println("[RoomWorker] Interrupted");
            Thread.currentThread().interrupt();
        } catch (Exception e){ System.out.println("[RoomWorker] Error: "+e.getMessage()); }
        finally { System.out.println("[RoomWorker] Finished for "+patient.getPatientId()); }
    }
}

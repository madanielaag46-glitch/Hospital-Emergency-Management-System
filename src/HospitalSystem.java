import java.util.*;
import java.util.concurrent.*;

public class HospitalSystem {
    private final List<Patient> patients = new ArrayList<>();
    private final List<String> availableRooms = new ArrayList<>(Arrays.asList("Room-1","Room-2","Room-3"));
    private final Set<String> occupiedRooms = new HashSet<>();
    private final Queue<Patient> diagnosticQueue = new LinkedList<>();
    private final Object patientLock = new Object();
    private final Object roomLock = new Object();

    // DEADLOCK PREVENTION: Always lock in order -> patientLock THEN roomLock. Never reverse.
    public void registerPatient(Patient p) throws InvalidPatientRecordException {
        synchronized (patientLock) {
            for (Patient existing : patients) {
                if (existing.getPatientId().equals(p.getPatientId()) && existing.getStatus() != PatientStatus.DISCHARGED && existing.getStatus() != PatientStatus.REJECTED) {
                    throw new DuplicatePatientException("Duplicate active patient ID: " + p.getPatientId());
                }
            }
            patients.add(p);
            sortWaitingList();
        }
    }

    public void sortWaitingList() {
        // Sorting: triage level, then arrival time, then patient ID
        patients.sort((a,b) -> {
            int cmp = Integer.compare(a.getTriageCategory().getPriority(), b.getTriageCategory().getPriority());
            if (cmp != 0) return cmp;
            cmp = a.getArrivalTime().compareTo(b.getArrivalTime());
            if (cmp != 0) return cmp;
            return a.getPatientId().compareTo(b.getPatientId());
        });
    }

    public String assignRoom(Patient p) {
        synchronized (patientLock) {
            synchronized (roomLock) { // LOCK ORDERING prevents deadlock
                if (availableRooms.isEmpty()) throw new RoomUnavailableException("No room available for " + p.getPatientId());
                String room = availableRooms.remove(0);
                occupiedRooms.add(room);
                p.setAssignedRoom(room);
                p.setStatus(PatientStatus.IN_TREATMENT);
                return room;
            }
        }
    }

    public void releaseRoom(Patient p) {
        synchronized (patientLock) {
            synchronized (roomLock) {
                if (p.getAssignedRoom() != null) {
                    availableRooms.add(p.getAssignedRoom());
                    occupiedRooms.remove(p.getAssignedRoom());
                    p.setAssignedRoom(null);
                }
            }
        }
    }

    public List<Patient> getPatients() { synchronized(patientLock){ return new ArrayList<>(patients); } }
    public int getAvailableRoomCount() { synchronized(roomLock){ return availableRooms.size(); } }
    public void addDiagnosticRequest(Patient p) { synchronized(patientLock){ diagnosticQueue.add(p); } }
    public Patient pollDiagnostic() { synchronized(patientLock){ return diagnosticQueue.poll(); } }

    public String generateReport() {
        synchronized (patientLock) {
            long critical = patients.stream().filter(p -> p.getTriageCategory()==TriageCategory.CRITICAL).count();
            long urgent = patients.stream().filter(p -> p.getTriageCategory()==TriageCategory.URGENT).count();
            long routine = patients.stream().filter(p -> p.getTriageCategory()==TriageCategory.ROUTINE).count();
            long rejected = patients.stream().filter(p -> p.getStatus()==PatientStatus.REJECTED).count();
            long completed = patients.stream().filter(p -> p.getStatus()==PatientStatus.DISCHARGED).count();
            double avgWait = patients.stream().mapToLong(Patient::getWaitingTime).average().orElse(0);
            return "=== REPORT ===\nCritical: "+critical+"\nUrgent: "+urgent+"\nRoutine: "+routine+
                   "\nRejected: "+rejected+"\nCompleted: "+completed+
                   "\nAvailable Rooms: "+availableRooms.size()+"\nOccupied: "+occupiedRooms.size()+
                   "\nAvg Waiting Time: "+avgWait+" mins\nTotal Served: "+completed;
        }
    }
}

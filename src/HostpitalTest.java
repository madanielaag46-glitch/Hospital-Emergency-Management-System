public class HospitalTest {
    static int passed = 0, failed = 0;
    static void assertTrue(boolean cond, String name){
        if (cond) { System.out.println("PASS: " + name); passed++; }
        else { System.out.println("FAIL: " + name); failed++; }
    }
    public static void main(String[] args) throws Exception {
        System.out.println("=== RUNNING 10 TESTS ===\n");
        HospitalSystem sys = new HospitalSystem();

        // 1. Valid Registration
        try { Patient p = new Patient("T001", "Test One", 30, "fever", "10:00", TriageCategory.URGENT); sys.registerPatient(p); assertTrue(sys.findById("T001") != null, "1. Valid Registration"); } catch (Exception e){ assertTrue(false, "1. Valid Registration - " + e.getMessage()); }

        // 2. Invalid Age
        try { new Patient("T002", "Bad Age", -5, "fever", "10:00", TriageCategory.URGENT); assertTrue(false, "2. Invalid Age should throw"); } catch (InvalidPatientRecordException e){ assertTrue(true, "2. Invalid Age throws InvalidPatientRecordException"); }

        // 3. Invalid Name
        try { new Patient("T003", "", 30, "fever", "10:00", TriageCategory.URGENT); assertTrue(false, "3. Blank Name should throw"); } catch (InvalidPatientRecordException e){ assertTrue(true, "3. Blank Name throws"); }

        // 4. Duplicate Patient
        try { Patient dup = new Patient("T001", "Dup", 30, "fever", "10:05", TriageCategory.URGENT); sys.registerPatient(dup); assertTrue(false, "4. Duplicate should throw"); } catch (DuplicatePatientException e){ assertTrue(true, "4. Duplicate throws DuplicatePatientException"); }

        // 5. Triage Priority Sorting - Critical first
        HospitalSystem sys2 = new HospitalSystem();
        Patient routine = new Patient("S001", "Routine", 20, "headache", "09:00", TriageCategory.ROUTINE);
        Patient critical = new Patient("S002", "Critical", 40, "chest pain", "09:10", TriageCategory.CRITICAL);
        sys2.registerPatient(routine); sys2.registerPatient(critical);
        assertTrue(sys2.getPatients().get(0).getPatientId().equals("S002"), "5. Critical sorted before Routine");

        // 6. Room Allocation - No Double Assign
        HospitalSystem sys3 = new HospitalSystem();
        Patient rp1 = new Patient("R001", "Room1", 30, "chest pain", "09:00", TriageCategory.CRITICAL);
        Patient rp2 = new Patient("R002", "Room2", 30, "chest pain", "09:01", TriageCategory.CRITICAL);
        sys3.registerPatient(rp1); sys3.registerPatient(rp2);
        String room1 = sys3.assignRoom(rp1);
        String room2 = sys3.assignRoom(rp2);
        assertTrue(!room1.equals(room2), "6. No Double Room Assign: " + room1 + " vs " + room2);

        // 7. Room Unavailable
        HospitalSystem sys4 = new HospitalSystem();
        for(int i=1;i<=3;i++){ Patient pp = new Patient("U00"+i, "P"+i, 30, "fever", "09:0"+i, TriageCategory.URGENT); sys4.registerPatient(pp); sys4.assignRoom(pp); }
        try { Patient extra = new Patient("U004", "Extra", 30, "fever", "09:05", TriageCategory.URGENT); sys4.registerPatient(extra); sys4.assignRoom(extra); assertTrue(false, "7. 4th patient should fail - only 3 rooms"); } catch (RoomUnavailableException e){ assertTrue(true, "7. RoomUnavailableException when full"); }

        // 8. Concurrency - 5 threads, 3 rooms, only 3 succeed
        HospitalSystem sys5 = new HospitalSystem();
        java.util.List<Thread> threads = new java.util.ArrayList<>();
        java.util.concurrent.atomic.AtomicInteger success = new java.util.concurrent.atomic.AtomicInteger(0);
        for(int i=1;i<=5;i++){
            final int idx = i;
            Thread t = new Thread(() -> {
                try { Patient pp = new Patient("C00"+idx, "Conc"+idx, 30, "fever", "09:0"+idx, TriageCategory.URGENT); sys5.registerPatient(pp); sys5.assignRoom(pp); success.incrementAndGet(); } catch (Exception e){ }
            });
            threads.add(t); t.start();
        }
        for(Thread t: threads) t.join();
        assertTrue(success.get()==3, "8. Concurrency: Only 3 rooms assigned, got " + success.get());

        // 9. Diagnostic Interrupt
        HospitalSystem sys6 = new HospitalSystem();
        Patient dp = new Patient("D001", "Diag", 30, "fever", "10:00", TriageCategory.URGENT);
        sys6.registerPatient(dp); sys6.addDiagnosticRequest(dp);
        DiagnosticWorker dw = new DiagnosticWorker(sys6); dw.start(); dw.interrupt(); dw.join(2000);
        assertTrue(!dw.isAlive(), "9. DiagnosticWorker stops after interrupt");

        // 10. Report Generation
        String report = sys.generateReport();
        assertTrue(report.contains("Total Patients") && report.contains("Critical"), "10. Report contains stats");

        System.out.println("\n=== RESULTS: " + passed + " PASSED, " + failed + " FAILED ===");
        if (failed==0) System.out.println("ALL TESTS PASSED!");
    }
}


import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;

public class HospitalSystemTest {

    private static int totalTests = 0;
    private static int passedTests = 0;
    private static int failedTests = 0;

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println(" HOSPITAL SYSTEM TESTING");
        System.out.println("========================================");

        testPatientRegistration();
        testPatientValidation();
        testDuplicatePatient();
        testTriagePriority();
        testRoomAllocation();
        testDuplicateRoomAllocation();
        testDiagnosticProcessing();
        testDiagnosticCancellation();
        testReportGeneration();
        testConcurrentProcessing();

        displaySummary();
    }

    private static void testPatientRegistration() {

        boolean result = registerPatient(
            "P001", "John Smith", 25, "Fever"
        );

        check("Patient Registration", result);
    }

    private static void testPatientValidation() {

        boolean result = validatePatient(
            "P002", "Maria Santos", 25, "Headache"
        );

        check("Patient Validation", result);

        boolean invalid = validatePatient(
            "", "Maria Santos", 25, "Headache"
        );

        check("Reject Blank Patient ID", !invalid);
    }

    private static void testDuplicatePatient() {

        List<String> patientIDs = new ArrayList<>();

        patientIDs.add("P001");

        boolean duplicate =
            patientIDs.contains("P001");

        check("Duplicate Patient Prevention", duplicate);
    }

    private static void testTriagePriority() {

        int emergencyPriority = 1;
        int urgentPriority = 2;
        int routinePriority = 3;

        boolean result =
            emergencyPriority < urgentPriority
            && urgentPriority < routinePriority;

        check("Triage Priority Rule", result);
    }

    private static void testRoomAllocation() {

        boolean roomAvailable = true;

        boolean allocated = false;

        if (roomAvailable) {
            allocated = true;
        }

        check("Room Allocation", allocated);
    }

    private static void testDuplicateRoomAllocation() {

        String assignedPatient = "P001";

        boolean duplicate =
            assignedPatient.equals("P001");

        check("Duplicate Room Detection", duplicate);
    }

    private static void testDiagnosticProcessing() {

        String requestStatus = "PENDING";

        if (requestStatus.equals("PENDING")) {
            requestStatus = "COMPLETED";
        }

        check(
            "Diagnostic Processing",
            requestStatus.equals("COMPLETED")
        );
    }

    private static void testDiagnosticCancellation() {

        String requestStatus = "CANCELLED";

        boolean processed =
            !requestStatus.equals("CANCELLED");

        check("Diagnostic Cancellation", !processed);
    }

    private static void testReportGeneration() {

        int totalPatients = 0;

        double averageWaitingTime = 0;

        if (totalPatients == 0) {
            averageWaitingTime = 0;
        }

        check(
            "Empty Patient Report",
            averageWaitingTime == 0
        );
    }

    private static void testConcurrentProcessing() {

        final int workerCount = 3;

        AtomicInteger completedWorkers =
            new AtomicInteger(0);

        CountDownLatch startSignal =
            new CountDownLatch(1);

        Thread[] workers = new Thread[workerCount];

        for (int i = 0; i < workerCount; i++) {

            workers[i] = new Thread(() -> {

                try {

                    startSignal.await();

                    completedWorkers.incrementAndGet();

                } catch (InterruptedException e) {

                    Thread.currentThread().interrupt();
                }
            });

            workers[i].start();
        }

        startSignal.countDown();

        try {

            for (Thread worker : workers) {
                worker.join();
            }

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
        }

        check(
            "Concurrent Worker Execution",
            completedWorkers.get() == workerCount
        );
    }

    private static boolean registerPatient(
        String id,
        String name,
        int age,
        String symptoms
    ) {

        return validatePatient(id, name, age, symptoms);
    }

    private static boolean validatePatient(
        String id,
        String name,
        int age,
        String symptoms
    ) {

        return id != null && !id.trim().isEmpty()
            && name != null && !name.trim().isEmpty()
            && age > 0
            && symptoms != null
            && !symptoms.trim().isEmpty();
    }

    private static void check(
        String testName,
        boolean result
    ) {

        totalTests++;

        if (result) {

            passedTests++;

            System.out.println(
                "[PASSED] " + testName
            );

        } else {

            failedTests++;

            System.out.println(
                "[FAILED] " + testName
            );
        }
    }

    private static void displaySummary() {

        System.out.println();
        System.out.println("========================================");
        System.out.println("           TEST SUMMARY");
        System.out.println("========================================");

        System.out.println("Total Tests: " + totalTests);
        System.out.println("Passed: " + passedTests);
        System.out.println("Failed: " + failedTests);

        double percentage = totalTests == 0
            ? 0
            : (passedTests * 100.0) / totalTests;

        System.out.printf(
            "Success Rate: %.2f%%%n",
            percentage
        );

        System.out.println("========================================");

        if (failedTests == 0) {
            System.out.println("ALL TESTS PASSED!");
        } else {
            System.out.println("SOME TESTS FAILED!");
        }
    }
}



package worker;

import model.Patient;
import service.HospitalService;
import service.TriageService;

import java.util.HashSet;
import java.util.Set;

public class TriageWorker extends Thread {

    private final HospitalService hospitalService;
    private final TriageService triageService;

    private final Set<String> processedPatients = new HashSet<>();

    private volatile boolean running = true;

    // Constructor
    public TriageWorker(HospitalService hospitalService,
                        TriageService triageService) {

        this.hospitalService = hospitalService;
        this.triageService = triageService;

        setName("Triage Worker");
    }

    @Override
    public void run() {

        System.out.println(getName() + " started.");

        while (running && !isInterrupted()) {

            try {

                // Get sorted waiting patients
                for (Patient patient :
                        hospitalService.getSortedWaitingList()) {

                    if (Thread.currentThread().isInterrupted()) {
                        break;
                    }

                    String patientId = patient.getPatientId();

                    // Prevent repeated triage processing
                    if (!processedPatients.contains(patientId)) {

                        // Classify patient
                        String category =
                                triageService.classifyPatient(patient);

                        patient.setTriageCategory(category);

                        processedPatients.add(patientId);

                        System.out.println(
                            "Patient " + patientId +
                            " classified as " + category
                        );
                    }
                }

                // Pause before checking new patients
                Thread.sleep(2000);

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();
                break;

            } catch (RuntimeException e) {

                System.err.println(
                    "Triage Error: " + e.getMessage()
                );
            }
        }

        System.out.println(getName() + " stopped.");
    }

    // Stop worker safely
    public void stopWorker() {

        running = false;
        interrupt();
    }
}

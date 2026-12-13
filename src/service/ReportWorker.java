
package worker;

import model.Patient;
import service.HospitalService;
import service.TriageService;

public class TriageWorker extends Thread {

    private final HospitalService hospitalService;
    private final TriageService triageService;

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

                for (Patient patient :
                        hospitalService.getSortedWaitingList()) {

                    if (Thread.currentThread().isInterrupted()) {
                        break;
                    }

                    String category =
                            triageService.classifyPatient(patient);

                    patient.setTriageCategory(category);

                    System.out.println(
                        "Patient " + patient.getPatientId()
                        + " classified as " + category
                    );
                }

                // Pause before checking again
                Thread.sleep(2000);

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();
                break;

            } catch (RuntimeException e) {

                System.err.println(
                    "Triage error: " + e.getMessage()
                );
            }
        }

        System.out.println(getName() + " stopped.");
    }

    // Stop worker
    public void stopWorker() {

        running = false;
        interrupt();
    }
}

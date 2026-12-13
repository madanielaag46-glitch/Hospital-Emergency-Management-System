
package worker;

import interfaces.Processable;
import model.Patient;
import service.HospitalService;

public class RoomAllocationWorker implements Runnable, Processable {

    private final HospitalService hospitalService;

    private volatile boolean completed = false;
    private volatile boolean running = true;

    private volatile Patient currentPatient;

    private int allocatedCount = 0;
    private int unallocatedCount = 0;

    public RoomAllocationWorker(HospitalService hospitalService) {
        this.hospitalService = hospitalService;
    }

    @Override
    public void process() {

        completed = false;

        allocatedCount = 0;
        unallocatedCount = 0;

        System.out.println("==================================");
        System.out.println("ROOM ALLOCATION WORKER STARTED");
        System.out.println("==================================");

        for (Patient patient : hospitalService.getPatients()) {

            if (!running) {
                break;
            }

            if (patient.getStatus() != null
                    && patient.getStatus().toString().equals("ASSESSED")) {

                currentPatient = patient;

                System.out.println(
                    "Checking patient: " + patient.getPatientId()
                );

                try {

                    Thread.sleep(2000);

                    boolean allocated =
                        hospitalService.allocateRoom(patient);

                    if (allocated) {

                        allocatedCount++;

                        System.out.println(
                            "Room successfully allocated to: "
                            + patient.getName()
                        );

                    } else {

                        unallocatedCount++;

                        System.out.println(
                            "No available room for: "
                            + patient.getName()
                        );
                    }

                } catch (InterruptedException e) {

                    Thread.currentThread().interrupt();

                    System.out.println(
                        "Room allocation worker interrupted."
                    );

                    break;
                }
            }
        }

        currentPatient = null;

        completed = true;

        System.out.println("==================================");
        System.out.println("ROOM ALLOCATION SUMMARY");
        System.out.println("Successfully allocated: " + allocatedCount);
        System.out.println("Not allocated: " + unallocatedCount);
        System.out.println("ROOM ALLOCATION WORKER FINISHED");
        System.out.println("==================================");
    }

    @Override
    public void run() {

        running = true;

        process();
    }

    @Override
    public boolean isCompleted() {

        return completed;
    }

    public void stopWorker() {

        running = false;
    }

    public Patient getCurrentPatient() {

        return currentPatient;
    }

    public int getAllocatedCount() {

        return allocatedCount;
    }

    public int getUnallocatedCount() {

        return unallocatedCount;
    }

}



package worker;

import interfaces.Processable;
import model.DiagnosticRequest;
import service.HospitalService;

public class DiagnosticWorker implements Runnable, Processable {

    private final HospitalService hospitalService;

    private volatile boolean completed = false;
    private volatile boolean running = true;

    private volatile DiagnosticRequest currentRequest;

    // Constructor
    public DiagnosticWorker(HospitalService hospitalService) {
        this.hospitalService = hospitalService;
    }

    // Process diagnostic requests
    @Override
    public void process() {

        System.out.println("Diagnostic Worker started.");

        while (running && !Thread.currentThread().isInterrupted()) {

            boolean foundRequest = false;

            for (DiagnosticRequest request :
                    hospitalService.getDiagnosticRequests()) {

                if (!running ||
                    Thread.currentThread().isInterrupted()) {
                    break;
                }

                if ("PENDING".equalsIgnoreCase(request.getStatus())) {

                    foundRequest = true;
                    currentRequest = request;

                    try {

                        // Mark request as processing
                        request.setStatus("PROCESSING");

                        System.out.println(
                            "Processing diagnostic request: "
                            + request.getRequestId()
                        );

                        // Simulate diagnostic processing
                        Thread.sleep(3000);

                        if (!running ||
                            Thread.currentThread().isInterrupted()) {

                            request.setStatus("CANCELLED");
                            break;
                        }

                        // Complete request
                        request.setStatus("COMPLETED");

                        System.out.println(
                            "Diagnostic completed: "
                            + request.getRequestId()
                        );

                    } catch (InterruptedException e) {

                        // Safely cancel current request
                        request.setStatus("CANCELLED");

                        System.out.println(
                            "Diagnostic request cancelled: "
                            + request.getRequestId()
                        );

                        Thread.currentThread().interrupt();
                        break;

                    } finally {

                        currentRequest = null;
                    }
                }
            }

            if (!foundRequest) {
                break;
            }
        }

        completed = true;

        System.out.println("Diagnostic Worker finished.");
    }

    // Runnable implementation
    @Override
    public void run() {
        process();
    }

    // Check completion
    @Override
    public boolean isCompleted() {
        return completed;
    }

    // Stop worker
    public void stopWorker() {

        running = false;
    }
}

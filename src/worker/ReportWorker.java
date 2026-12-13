
package worker;

import interfaces.Processable;
import service.HospitalService;
import service.ReportService;

public class ReportWorker implements Runnable, Processable {

    private final HospitalService hospitalService;
    private final ReportService reportService;

    private volatile boolean completed = false;
    private String generatedReport;

    public ReportWorker(HospitalService hospitalService) {

        this.hospitalService = hospitalService;
        this.reportService = new ReportService();
    }

    @Override
    public void process() {

        System.out.println("Report Worker started.");

        try {

            generatedReport =
                    reportService.generateReport(hospitalService);

            System.out.println(generatedReport);

        } finally {

            completed = true;

            System.out.println("Report Worker finished.");
        }
    }

    @Override
    public void run() {
        process();
    }

    @Override
    public boolean isCompleted() {
        return completed;
    }

    public String getGeneratedReport() {
        return generatedReport;
    }
}

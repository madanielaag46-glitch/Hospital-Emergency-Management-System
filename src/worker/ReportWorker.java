
package worker;

import interfaces.Processable;
import model.Patient;
import service.HospitalService;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReportWorker implements Runnable, Processable {

    private final HospitalService hospitalService;

    private volatile boolean completed = false;
    private volatile boolean running = true;

    private String reportContent = "";

    private int totalPatients = 0;
    private int waitingPatients = 0;
    private int treatedPatients = 0;
    private int dischargedPatients = 0;
    private int transferredPatients = 0;

    private double totalWaitingTime = 0;
    private double averageWaitingTime = 0;

    // Constructor
    public ReportWorker(HospitalService hospitalService) {
        this.hospitalService = hospitalService;
    }

    @Override
    public void process() {

        completed = false;

        System.out.println("======================================");
        System.out.println("HOSPITAL REPORT WORKER STARTED");
        System.out.println("======================================");

        totalPatients = 0;
        waitingPatients = 0;
        treatedPatients = 0;
        dischargedPatients = 0;
        transferredPatients = 0;

        totalWaitingTime = 0;
        averageWaitingTime = 0;

        if (!running) {
            completed = true;
            return;
        }

        for (Patient patient : hospitalService.getPatients()) {

            if (!running) {
                break;
            }

            totalPatients++;

            String status = String.valueOf(patient.getStatus());

            if (status.equalsIgnoreCase("WAITING")
                    || status.equalsIgnoreCase("ASSESSED")) {

                waitingPatients++;

            } else if (status.equalsIgnoreCase("IN_TREATMENT")) {

                treatedPatients++;

            } else if (status.equalsIgnoreCase("DISCHARGED")) {

                dischargedPatients++;

            } else if (status.equalsIgnoreCase("TRANSFERRED")) {

                transferredPatients++;
            }

            LocalDateTime arrivalTime = patient.getArrivalTime();

            if (arrivalTime != null) {

                LocalDateTime currentTime = LocalDateTime.now();

                long waitingMinutes = Duration.between(
                    arrivalTime,
                    currentTime
                ).toMinutes();

                if (waitingMinutes >= 0) {

                    totalWaitingTime += waitingMinutes;
                }
            }
        }

        if (totalPatients > 0) {

            averageWaitingTime =
                totalWaitingTime / totalPatients;
        }

        generateReport();

        completed = true;

        System.out.println(reportContent);

        System.out.println("======================================");
        System.out.println("HOSPITAL REPORT WORKER FINISHED");
        System.out.println("======================================");
    }

    private void generateReport() {

        DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        String currentDate =
            LocalDateTime.now().format(formatter);

        StringBuilder report = new StringBuilder();

        report.append("\n");
        report.append("========================================\n");
        report.append("       HOSPITAL EMERGENCY REPORT        \n");
        report.append("========================================\n");

        report.append("Report Date: ")
              .append(currentDate)
              .append("\n");

        report.append("----------------------------------------\n");

        report.append("PATIENT SUMMARY\n");

        report.append("Total Registered Patients: ")
              .append(totalPatients)
              .append("\n");

        report.append("Waiting Patients: ")
              .append(waitingPatients)
              .append("\n");

        report.append("Patients in Treatment: ")
              .append(treatedPatients)
              .append("\n");

        report.append("Discharged Patients: ")
              .append(dischargedPatients)
              .append("\n");

        report.append("Transferred Patients: ")
              .append(transferredPatients)
              .append("\n");

        report.append("----------------------------------------\n");

        report.append("WAITING TIME SUMMARY\n");

        report.append("Total Waiting Time: ")
              .append(totalWaitingTime)
              .append(" minutes\n");

        report.append("Average Waiting Time: ")
              .append(String.format("%.2f", averageWaitingTime))
              .append(" minutes\n");

        report.append("----------------------------------------\n");

        report.append("REPORT STATUS: COMPLETED\n");

        report.append("========================================\n");

        reportContent = report.toString();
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

    public String getReportContent() {

        return reportContent;
    }

    public int getTotalPatients() {

        return totalPatients;
    }

    public int getWaitingPatients() {

        return waitingPatients;
    }

    public int getTreatedPatients() {

        return treatedPatients;
    }

    public int getDischargedPatients() {

        return dischargedPatients;
    }

    public int getTransferredPatients() {

        return transferredPatients;
    }

    public double getAverageWaitingTime() {

        return averageWaitingTime;
    }

}

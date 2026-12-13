
package service;

import model.Patient;
import model.TreatmentRoom;

import java.util.ArrayList;
import java.util.Locale;

public class ReportService {

    private final HospitalService hospitalService;

    // Constructor
    public ReportService(HospitalService hospitalService) {
        this.hospitalService = hospitalService;
    }

    // Generate hospital report
    public String generateReport() {

        ArrayList<Patient> patients =
                hospitalService.getPatients();

        TreatmentRoom[] rooms =
                hospitalService.getRooms();

        int totalPatients = patients.size();

        int criticalCount = 0;
        int urgentCount = 0;
        int routineCount = 0;
        int waitingCount = 0;
        int completedCount = 0;
        int occupiedRooms = 0;

        long totalWaitingTime = 0;
        long totalTreatmentDuration = 0;

        int patientsWithWaitingTime = 0;
        int patientsWithTreatment = 0;

        // Analyze patient records
        for (Patient patient : patients) {

            String category = patient.getTriageCategory();
            String status = patient.getStatus();

            if (category.equalsIgnoreCase("CRITICAL")) {
                criticalCount++;
            } else if (category.equalsIgnoreCase("URGENT")) {
                urgentCount++;
            } else if (category.equalsIgnoreCase("ROUTINE")) {
                routineCount++;
            }

            if (status.equals("WAITING")) {
                waitingCount++;
            }

            if (status.equals("DISCHARGED") ||
                status.equals("TRANSFERRED")) {

                completedCount++;
            }

            // Calculate waiting time
            if (patient.getTreatmentStartTime() != null) {

                totalWaitingTime += patient.getWaitingTime();
                patientsWithWaitingTime++;

                totalTreatmentDuration +=
                        patient.getTreatmentDuration();

                patientsWithTreatment++;
            }
        }

        // Calculate occupied rooms
        for (TreatmentRoom room : rooms) {

            if (!room.isAvailable()) {
                occupiedRooms++;
            }
        }

        // Calculate room utilization
        double roomUtilization = 0;

        if (rooms.length > 0) {
            roomUtilization =
                    (occupiedRooms * 100.0) / rooms.length;
        }

        // Calculate average waiting time
        double averageWaitingTime = 0;

        if (patientsWithWaitingTime > 0) {
            averageWaitingTime =
                    (double) totalWaitingTime /
                    patientsWithWaitingTime;
        }

        // Calculate average treatment duration
        double averageTreatmentDuration = 0;

        if (patientsWithTreatment > 0) {
            averageTreatmentDuration =
                    (double) totalTreatmentDuration /
                    patientsWithTreatment;
        }

        // Build report
        StringBuilder report = new StringBuilder();

        report.append("====================================\n");
        report.append("     HOSPITAL SERVICE REPORT\n");
        report.append("====================================\n\n");

        report.append("PATIENT STATISTICS\n");
        report.append("------------------------------------\n");

        report.append("Total Registered Patients: ")
              .append(totalPatients).append("\n");

        report.append("Critical Patients: ")
              .append(criticalCount).append("\n");

        report.append("Urgent Patients: ")
              .append(urgentCount).append("\n");

        report.append("Routine Patients: ")
              .append(routineCount).append("\n");

        report.append("Currently Waiting: ")
              .append(waitingCount).append("\n");

        report.append("Completed Patients: ")
              .append(completedCount).append("\n");

        report.append("Rejected Records: ")
              .append(hospitalService.getRejectedRecords())
              .append("\n\n");

        report.append("ROOM UTILIZATION\n");
        report.append("------------------------------------\n");

        report.append("Total Rooms: ")
              .append(rooms.length).append("\n");

        report.append("Occupied Rooms: ")
              .append(occupiedRooms).append("\n");

        report.append("Available Rooms: ")
              .append(rooms.length - occupiedRooms).append("\n");

        report.append("Room Utilization: ")
              .append(String.format(
                  Locale.US, "%.2f%%", roomUtilization))
              .append("\n\n");

        report.append("SERVICE PERFORMANCE\n");
        report.append("------------------------------------\n");

        report.append("Average Waiting Time: ")
              .append(String.format(
                  Locale.US, "%.2f minutes", averageWaitingTime))
              .append("\n");

        report.append("Average Treatment Duration: ")
              .append(String.format(
                  Locale.US, "%.2f minutes",
                  averageTreatmentDuration))
              .append("\n");

        report.append("\n====================================\n");
        report.append("          END OF REPORT\n");
        report.append("====================================\n");

        return report.toString();
    }
}

class DiagnosticWorker extends Thread {
    private HospitalSystem system;
    public DiagnosticWorker(HospitalSystem s){ this.system=s; }
    @Override public void run(){
        try {
            Patient p;
            while ((p = system.pollDiagnostic()) != null) {
                System.out.println("[Diagnostic] Diagnosing: "+p.getPatientId());
                Thread.sleep(600);
                if (Thread.currentThread().isInterrupted()) {
                    System.out.println("[Diagnostic] Cancelled safely - requeueing "+p.getPatientId());
                    system.addDiagnosticRequest(p);
                    break;
                }
                p.setTreatmentDuration(30);
                System.out.println("[Diagnostic] Done: "+p.getPatientId());
            }
            System.out.println("[Diagnostic] Queue empty, worker ending");
        } catch (InterruptedException e){
            System.out.println("[Diagnostic] Interrupted - safe cancellation");
            Thread.currentThread().interrupt();
        } catch (Exception e){ System.out.println("[Diagnostic] Error: "+e.getMessage()); }
        finally { System.out.println("[Diagnostic] Worker finished"); }
    }
}

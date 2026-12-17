class ReportWorker extends Thread {
    private HospitalSystem system;
    public ReportWorker(HospitalSystem s){ this.system=s; }
    @Override public void run(){
        try {
            Thread.sleep(300);
            System.out.println(system.generateReport());
        } catch (InterruptedException e){
            System.out.println("[ReportWorker] Interrupted");
            Thread.currentThread().interrupt();
        } catch (Exception e){ System.out.println("[ReportWorker] Error: "+e.getMessage()); }
        finally { System.out.println("[ReportWorker] Finished"); }
    }
}

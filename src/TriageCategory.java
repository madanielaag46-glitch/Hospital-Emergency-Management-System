public enum TriageCategory {
    CRITICAL(1), URGENT(2), ROUTINE(3);
    private final int priority;
    TriageCategory(int p) { this.priority = p; }
    public int getPriority() { return priority; }
}

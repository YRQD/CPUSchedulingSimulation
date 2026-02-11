public class Process {
    int n, burstTime, priority;
    String state;
    int waitingTime, turnaroundTime;
    int lastTimeProcessed;

    public Process (int n, int burstTime, int priority) {
        this.n = n;
        this.burstTime = burstTime;
        this.priority = priority;
    }
}

import java.util.LinkedList;

public class Algorithms {

    public static StringBuilder FCFS(LinkedList<Process> processesList) {
        int time = 0;
        float avgWaitingTime = 0;
        float avgTurnaroundTime = 0;
        StringBuilder output = new StringBuilder();

        for (Process p : processesList) {
            p.state = "Ready";
            p.turnaroundTime = p.waitingTime = 0;
        }

        for (Process p : processesList) {
            p.state = "Running";
            output.append("Time ").append(time).append("\n");

            for (Process pp : processesList)
                output.append("P").append(pp.n).append(" ").append(pp.state).append("\n");
            output.append("\n");

            avgWaitingTime += p.waitingTime = time;
            avgTurnaroundTime += p.turnaroundTime += time += p.burstTime;
            p.state = "Terminated";
        }

        for (Process p : processesList) {
            output.append("P").append(p.n).append("\nWaiting Time ").append(p.waitingTime).append("\nTurnaround Time ").append(p.turnaroundTime).append("\n");
        }
        output.append("\nAverage Waiting Time ").append(avgWaitingTime / processesList.size()).append("\nAverage Turnaround Time ").append(avgTurnaroundTime / processesList.size());

        return output;
    }

    public static StringBuilder SJF(LinkedList<Process> processesList) {
        burstTimeSort(processesList);
        return FCFS(processesList);
    }

    public static StringBuilder RR(LinkedList<Process> processesList, int timeQuantum) {
        LinkedList<Process> finishedList = new LinkedList<>();
        int time = 0;
        float avgWaitingTime = 0;
        float avgTurnaroundTime = 0;
        StringBuilder output = new StringBuilder();

        for (Process p : processesList) {
            p.state = "Ready";
            p.turnaroundTime = p.waitingTime = 0;
        }

        while (!processesList.isEmpty()) {
            for (int i = 0; i < processesList.size(); i++) {
                Process currentProcess = processesList.get(i);
                currentProcess.state = "Running";

                output.append("Time ").append(time).append("\n");
                for (Process p : processesList)
                    output.append("P").append(p.n).append(" ").append(p.state).append("\n");
                output.append("\n");

                if (timeQuantum >= currentProcess.burstTime) {
                    currentProcess.waitingTime += time - currentProcess.lastTimeProcessed;
                    time += currentProcess.burstTime;
                    currentProcess.turnaroundTime = time;
                    finishedList.add(currentProcess);
                    processesList.remove(i--);
                } else {
                    currentProcess.state = "Ready";
                    currentProcess.burstTime -= timeQuantum;
                    currentProcess.waitingTime += time - currentProcess.lastTimeProcessed;
                    time += timeQuantum;
                    currentProcess.lastTimeProcessed = time;
                }
            }
        }

        for (Process p : finishedList) {
            avgWaitingTime += p.waitingTime;
            avgTurnaroundTime += p.turnaroundTime;
            output.append("P").append(p.n).append("\nWaiting Time: ").append(p.waitingTime).append("\nTurnaround Time: ").append(p.turnaroundTime).append("\n");
        }

        output.append("\nAverage Waiting Time: ").append(avgWaitingTime / finishedList.size()).append("\nAverage Turnaround Time: ").append(avgTurnaroundTime / finishedList.size()).append("\n");

        return output;
    }

    public static StringBuilder PRIO(LinkedList<Process> processesList) {
        prioritySort(processesList);
        return FCFS(processesList);
    }

    private static void burstTimeSort(LinkedList<Process> processes) {
        boolean swapped;
        int size = processes.size();
        for (int i = 0; i < size - 1; i++) {
            swapped = false;
            for (int j = 0; j < size - i - 1; j++) {
                if (processes.get(j).burstTime > processes.get(j + 1).burstTime) {
                    Process tempProcess = processes.get(j);
                    processes.set(j, processes.get(j + 1));
                    processes.set(j + 1, tempProcess);
                    swapped = true;
                }
            }
            if (!swapped)
                break;
        }
    }

    private static void prioritySort(LinkedList<Process> processes) {
        boolean swapped;
        int size = processes.size();
        for (int i = 0; i < size - 1; i++) {
            swapped = false;
            for (int j = 0; j < size - i - 1; j++) {
                if (processes.get(j).priority > processes.get(j + 1).priority) {
                    Process tempProcess = processes.get(j);
                    processes.set(j, processes.get(j + 1));
                    processes.set(j + 1, tempProcess);
                    swapped = true;
                }
            }
            if (!swapped)
                break;
        }
    }
}

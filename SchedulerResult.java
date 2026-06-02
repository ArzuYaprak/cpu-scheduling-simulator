import java.util.ArrayList;
import java.util.List;

public class SchedulerResult {

    private List<String> cpuTimeline;
    private List<String> ioTimeline;
    private List<Process> processes;

    private double averageWaitingTime;
    private double cpuUtilization;

    public SchedulerResult() {
        cpuTimeline = new ArrayList<>();
        ioTimeline = new ArrayList<>();
        processes = new ArrayList<>();
    }

    public List<String> getCpuTimeline() {
        return cpuTimeline;
    }

    public List<String> getIoTimeline() {
        return ioTimeline;
    }

    public List<Process> getProcesses() {
        return processes;
    }

    public void setProcesses(List<Process> processes) {
        this.processes = processes;
    }

    public double getAverageWaitingTime() {
        return averageWaitingTime;
    }

    public void setAverageWaitingTime(double averageWaitingTime) {
        this.averageWaitingTime = averageWaitingTime;
    }

    public double getCpuUtilization() {
        return cpuUtilization;
    }

    public void setCpuUtilization(double cpuUtilization) {
        this.cpuUtilization = cpuUtilization;
    }

    public void addCpuEntry(String value) {
        cpuTimeline.add(value);
    }

    public void addIoEntry(String value) {
        ioTimeline.add(value);
    }
}
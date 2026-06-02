import java.util.ArrayList;
import java.util.List;

public class Process {

    private String processId;
    private int arrivalTime;
    private List<Burst> bursts;

    private int currentBurstIndex;
    private int remainingTime;
    private int completionTime;
    private int turnaroundTime;
    private int waitingTime;

    public Process(String processId, int arrivalTime) {
        this.processId = processId;
        this.arrivalTime = arrivalTime;
        this.bursts = new ArrayList<>();
        this.currentBurstIndex = 0;
        this.remainingTime = 0;
    }

    public Process(Process other) {
        this.processId = other.processId;
        this.arrivalTime = other.arrivalTime;
        this.bursts = new ArrayList<>();
        for (Burst b : other.bursts) {
            this.bursts.add(new Burst(b.getType(), b.getDuration()));
        }
        this.currentBurstIndex = 0;
        this.remainingTime = bursts.isEmpty() ? 0 : bursts.get(0).getDuration();
    }

    public void addBurst(Burst burst) {
        bursts.add(burst);
        if (bursts.size() == 1) {
            remainingTime = burst.getDuration();
        }
    }

    public String getProcessId() {
        return processId;
    }

    public int getArrivalTime() {
        return arrivalTime;
    }

    public List<Burst> getBursts() {
        return bursts;
    }

    public Burst getCurrentBurst() {
        if (currentBurstIndex < bursts.size()) {
            return bursts.get(currentBurstIndex);
        }
        return null;
    }

    public int getCurrentBurstIndex() {
        return currentBurstIndex;
    }

    public void moveToNextBurst() {
        currentBurstIndex++;
        if (currentBurstIndex < bursts.size()) {
            remainingTime = bursts.get(currentBurstIndex).getDuration();
        } else {
            remainingTime = 0;
        }
    }

    public boolean isFinished() {
        return currentBurstIndex >= bursts.size();
    }

    public int getRemainingTime() {
        return remainingTime;
    }
    public void setRemainingTime(int remainingTime) {
    this.remainingTime = remainingTime;
}

    public void decreaseRemainingTime() {
        if (remainingTime > 0) {
            remainingTime--;
        }
    }

    public boolean isCurrentBurstFinished() {
        return remainingTime == 0;
    }

    public int getCompletionTime() {
        return completionTime;
    }

    public void setCompletionTime(int completionTime) {
        this.completionTime = completionTime;
    }

    public int getTurnaroundTime() {
        return turnaroundTime;
    }

    public void setTurnaroundTime(int turnaroundTime) {
        this.turnaroundTime = turnaroundTime;
    }

    public int getWaitingTime() {
        return waitingTime;
    }

    public void setWaitingTime(int waitingTime) {
        this.waitingTime = waitingTime;
    }

    public int getTotalCpuTime() {
        int total = 0;
        for (Burst burst : bursts) {
            if (burst.getType().equalsIgnoreCase("CPU")) {
                total += burst.getDuration();
            }
        }
        return total;
    }

    public int getTotalIoTime() {
        int total = 0;
        for (Burst burst : bursts) {
            if (burst.getType().equalsIgnoreCase("IO")) {
                total += burst.getDuration();
            }
        }
        return total;
    }

    @Override
    public String toString() {
        return processId;
    }
}
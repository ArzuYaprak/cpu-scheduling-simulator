import java.util.*;

public class SimulatorEngine {

    public SchedulerResult runFCFS(List<Process> originalProcesses) {
        SchedulerResult result = new SchedulerResult();

        List<Process> processes = copyProcesses(originalProcesses);
        processes.sort(Comparator.comparingInt(Process::getArrivalTime));

        Queue<Process> readyQueue = new LinkedList<>();
        Queue<Process> ioQueue = new LinkedList<>();

        Process runningCpu = null;
        Process runningIo = null;

        int currentTime = 0;
        int completedCount = 0;
        int totalCpuBusy = 0;

        while (completedCount < processes.size()) {

            for (Process p : processes) {
                if (p.getArrivalTime() == currentTime) {
                    readyQueue.add(p);
                }
            }

            if (runningCpu == null && !readyQueue.isEmpty()) {
                runningCpu = readyQueue.poll();
            }

            if (runningIo == null && !ioQueue.isEmpty()) {
                runningIo = ioQueue.poll();
            }

            if (runningCpu != null) {
                result.addCpuEntry(runningCpu.getProcessId());
                runningCpu.decreaseRemainingTime();
                totalCpuBusy++;
            } else {
                result.addCpuEntry("IDLE");
            }

            if (runningIo != null) {
                result.addIoEntry(runningIo.getProcessId());
                runningIo.decreaseRemainingTime();
            } else {
                result.addIoEntry("IDLE");
            }

            currentTime++;

            if (runningCpu != null && runningCpu.isCurrentBurstFinished()) {
                runningCpu.moveToNextBurst();

                if (runningCpu.isFinished()) {
                    runningCpu.setCompletionTime(currentTime);
                    completedCount++;
                } else if (runningCpu.getCurrentBurst().getType().equalsIgnoreCase("IO")) {
                    ioQueue.add(runningCpu);
                } else {
                    readyQueue.add(runningCpu);
                }

                runningCpu = null;
            }

            if (runningIo != null && runningIo.isCurrentBurstFinished()) {
                runningIo.moveToNextBurst();

                if (runningIo.isFinished()) {
                    runningIo.setCompletionTime(currentTime);
                    completedCount++;
                } else if (runningIo.getCurrentBurst().getType().equalsIgnoreCase("CPU")) {
                    readyQueue.add(runningIo);
                } else {
                    ioQueue.add(runningIo);
                }

                runningIo = null;
            }
        }

        calculateMetrics(processes, result, totalCpuBusy);
        return result;
    }

    public SchedulerResult runRR(List<Process> originalProcesses, int quantum) {
        SchedulerResult result = new SchedulerResult();

        List<Process> processes = copyProcesses(originalProcesses);
        processes.sort(Comparator.comparingInt(Process::getArrivalTime));

        Queue<Process> readyQueue = new LinkedList<>();
        Queue<Process> ioQueue = new LinkedList<>();

        Process runningCpu = null;
        Process runningIo = null;

        int currentTime = 0;
        int completedCount = 0;
        int totalCpuBusy = 0;
        int quantumCounter = 0;

        while (completedCount < processes.size()) {

            for (Process p : processes) {
                if (p.getArrivalTime() == currentTime) {
                    readyQueue.add(p);
                }
            }

            if (runningCpu == null && !readyQueue.isEmpty()) {
                runningCpu = readyQueue.poll();
                quantumCounter = 0;
            }

            if (runningIo == null && !ioQueue.isEmpty()) {
                runningIo = ioQueue.poll();
            }

            if (runningCpu != null) {
                result.addCpuEntry(runningCpu.getProcessId());
                runningCpu.decreaseRemainingTime();
                quantumCounter++;
                totalCpuBusy++;
            } else {
                result.addCpuEntry("IDLE");
            }

            if (runningIo != null) {
                result.addIoEntry(runningIo.getProcessId());
                runningIo.decreaseRemainingTime();
            } else {
                result.addIoEntry("IDLE");
            }

            currentTime++;

            if (runningCpu != null && runningCpu.isCurrentBurstFinished()) {
                runningCpu.moveToNextBurst();

                if (runningCpu.isFinished()) {
                    runningCpu.setCompletionTime(currentTime);
                    completedCount++;
                } else if (runningCpu.getCurrentBurst().getType().equalsIgnoreCase("IO")) {
                    ioQueue.add(runningCpu);
                } else {
                    readyQueue.add(runningCpu);
                }

                runningCpu = null;
                quantumCounter = 0;

            } else if (runningCpu != null && quantumCounter == quantum) {
                readyQueue.add(runningCpu);
                runningCpu = null;
                quantumCounter = 0;
            }

            if (runningIo != null && runningIo.isCurrentBurstFinished()) {
                runningIo.moveToNextBurst();

                if (runningIo.isFinished()) {
                    runningIo.setCompletionTime(currentTime);
                    completedCount++;
                } else if (runningIo.getCurrentBurst().getType().equalsIgnoreCase("CPU")) {
                    readyQueue.add(runningIo);
                } else {
                    ioQueue.add(runningIo);
                }

                runningIo = null;
            }
        }

        calculateMetrics(processes, result, totalCpuBusy);
        return result;
    }

    public SchedulerResult runSTCF(List<Process> originalProcesses) {
        SchedulerResult result = new SchedulerResult();

        List<Process> processes = copyProcesses(originalProcesses);
        processes.sort(Comparator.comparingInt(Process::getArrivalTime));

        Queue<Process> ioQueue = new LinkedList<>();

        Process runningCpu;
        Process runningIo = null;

        int currentTime = 0;
        int completedCount = 0;
        int totalCpuBusy = 0;

        while (completedCount < processes.size()) {

            runningCpu = findShortestReadyProcess(processes, currentTime);

            if (runningIo == null && !ioQueue.isEmpty()) {
                runningIo = ioQueue.poll();
            }

            if (runningCpu != null) {
                result.addCpuEntry(runningCpu.getProcessId());
                runningCpu.decreaseRemainingTime();
                totalCpuBusy++;
            } else {
                result.addCpuEntry("IDLE");
            }

            if (runningIo != null) {
                result.addIoEntry(runningIo.getProcessId());
                runningIo.decreaseRemainingTime();
            } else {
                result.addIoEntry("IDLE");
            }

            currentTime++;

            if (runningCpu != null && runningCpu.isCurrentBurstFinished()) {
                runningCpu.moveToNextBurst();

                if (runningCpu.isFinished()) {
                    runningCpu.setCompletionTime(currentTime);
                    completedCount++;
                } else if (runningCpu.getCurrentBurst().getType().equalsIgnoreCase("IO")) {
                    ioQueue.add(runningCpu);
                }
            }

            if (runningIo != null && runningIo.isCurrentBurstFinished()) {
                runningIo.moveToNextBurst();

                if (runningIo.isFinished()) {
                    runningIo.setCompletionTime(currentTime);
                    completedCount++;
                }

                runningIo = null;
            }
        }

        calculateMetrics(processes, result, totalCpuBusy);
        return result;
    }

    private Process findShortestReadyProcess(List<Process> processes, int currentTime) {
        Process shortest = null;

        for (Process p : processes) {
            if (p.getArrivalTime() <= currentTime
                    && !p.isFinished()
                    && p.getCurrentBurst() != null
                    && p.getCurrentBurst().getType().equalsIgnoreCase("CPU")) {

                if (shortest == null ||
                        p.getRemainingTime() < shortest.getRemainingTime()) {
                    shortest = p;
                }
            }
        }

        return shortest;
    }

    private List<Process> copyProcesses(List<Process> originalProcesses) {
        List<Process> copy = new ArrayList<>();

        for (Process p : originalProcesses) {
            copy.add(new Process(p));
        }

        return copy;
    }

    private void calculateMetrics(List<Process> processes,
                                  SchedulerResult result,
                                  int totalCpuBusy) {

        double totalWaiting = 0;

        for (Process p : processes) {
            int turnaround = p.getCompletionTime() - p.getArrivalTime();
            int waiting = turnaround - p.getTotalCpuTime() - p.getTotalIoTime();

            p.setTurnaroundTime(turnaround);
            p.setWaitingTime(waiting);

            totalWaiting += waiting;
        }

        double averageWaiting = totalWaiting / processes.size();
        double cpuUtilization =
                100.0 * totalCpuBusy / result.getCpuTimeline().size();

        result.setProcesses(processes);
        result.setAverageWaitingTime(averageWaiting);
        result.setCpuUtilization(cpuUtilization);
    }
}
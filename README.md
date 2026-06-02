# CPU Scheduling Simulator

A Java-based CPU Scheduling Simulator developed for Operating Systems coursework. The simulator provides an interactive graphical user interface (GUI) for visualizing and comparing different CPU scheduling algorithms, including FCFS, Round Robin (RR), and STCF (Shortest Time to Completion First).

The project supports process arrival times, CPU and I/O bursts, scheduling visualization through a dual-row Gantt chart, performance metrics calculation, and simulation control features such as pause, resume, and reset.

---

## Features

- First-Come First-Served (FCFS) Scheduling
- Round Robin (RR) Scheduling with configurable quantum
- Shortest Time to Completion First (STCF) Scheduling
- CPU and I/O Burst Support
- Dual-Row Gantt Chart Visualization
- Process Arrival Time Management
- Waiting Time Calculation
- Turnaround Time Calculation
- Completion Time Calculation
- CPU Utilization Calculation
- Pause / Resume Simulation
- Reset Simulation
- Add and Remove Processes
- Statistics Table for Process Metrics
- Java Swing Graphical User Interface

---

## Scheduling Algorithms

### FCFS (First-Come First-Served)

Processes are executed according to their arrival order. Once a process starts running, it continues until the current CPU burst is completed.

### Round Robin (RR)

Processes share CPU resources using a configurable time quantum. When the quantum expires, the running process is preempted and returned to the ready queue.

### STCF (Shortest Time to Completion First)

The scheduler continuously selects the process with the shortest remaining CPU burst time. If a shorter process arrives, preemption occurs automatically.

---

## Project Structure

```text
COE302_Assignment3/
│
├── Main.java
├── Process.java
├── Burst.java
├── SchedulerResult.java
├── SimulatorEngine.java
├── GanttPanel.java
└── SchedulerGUI.java
```

---

## Example Input

```text
P1 | Arrival: 0 | CPU:8
P2 | Arrival: 2 | CPU:3
P3 | Arrival: 4 | CPU:2
```

Or with CPU and I/O bursts:

```text
P1 | Arrival: 0 | CPU:8,IO:4,CPU:3
P2 | Arrival: 1 | CPU:5,IO:3,CPU:4
P3 | Arrival: 2 | CPU:4,IO:2,CPU:3
```

---

## Performance Metrics

The simulator automatically calculates:

- Completion Time
- Turnaround Time
- Waiting Time
- Average Waiting Time
- CPU Utilization

Results are displayed in a statistics table after each simulation.

---

## Visualization

The simulator provides a dual-row Gantt Chart:

- CPU Timeline
- I/O Timeline

Each process is displayed using a different color for easier analysis of scheduling behavior and preemption events.

---

## Technologies Used

- Java
- Java Swing
- Object-Oriented Programming (OOP)
- Scheduling Algorithms
- Operating Systems Concepts

---

## How to Run

Compile all Java files:

```bash
javac *.java
```

Run the application:

```bash
java Main
```

---

## Educational Objectives

This project was developed to:

- Understand CPU scheduling concepts
- Compare scheduling algorithms
- Visualize process execution
- Analyze scheduling performance metrics
- Demonstrate operating system scheduling behavior

---

## Future Improvements

- Priority Scheduling
- Shortest Job First (SJF)
- Multilevel Queue Scheduling
- Multilevel Feedback Queue Scheduling
- Multi-Core CPU Support
- Context Switch Overhead Simulation
- Export Results to CSV

---

## Author

Arzu YAPRAK



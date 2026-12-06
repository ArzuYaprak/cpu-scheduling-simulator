# CPU Scheduling Simulator

Java Swing simulator for FCFS, Round Robin and STCF scheduling with CPU/I/O timelines and process metrics.

**Türkçe:** CPU zamanlama algoritmalarını, Gantt çizelgelerini ve süreç ölçümlerini gösteren Java Swing uygulaması.

## Technology

Java · Swing · CPU scheduling · Object-oriented design

## What it demonstrates

- Compare FCFS, Round Robin and STCF (shortest remaining CPU burst).
- Configure arrival times, CPU/I/O bursts and Round Robin quantum.
- Visualize CPU and I/O activity on a dual-row Gantt chart.
- Inspect completion, turnaround and waiting times, plus CPU utilization.
- Add/remove processes and pause, resume or reset a simulation.

## Getting started

Install a JDK (reviewed with JDK 17 available) and use a desktop environment. From the repository root:

```sh
javac *.java
java Main
```

Example process: arrival `0`, bursts `CPU:8,IO:4,CPU:3`.

## Code map

- [`Main.java`](<Main.java>): GUI entry point
- [`SimulatorEngine.java`](<SimulatorEngine.java>): scheduling and simulation engine
- [`SchedulerGUI.java`](<SchedulerGUI.java>): controls and metrics
- [`GanttPanel.java`](<GanttPanel.java>): timeline rendering
- [`Process.java`](<Process.java>): process state
- [`Burst.java`](<Burst.java>): CPU/I/O bursts

## Current scope

A teaching simulator for a single CPU and the implemented I/O model. Multicore scheduling and context-switch overhead are outside the current scope.

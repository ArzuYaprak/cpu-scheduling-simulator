import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class SchedulerGUI extends JFrame {

    private JTextField processField;
    private JTextField arrivalField;
    private JTextField burstField;
    private JComboBox<String> algorithmBox;
    private JTextField quantumField;

    private JTable table;
    private DefaultTableModel model;

    private JTable statsTable;
    private DefaultTableModel statsModel;

    private GanttPanel ganttPanel;

    private JLabel avgWaitingLabel;
    private JLabel cpuUtilLabel;

    private List<Process> processes;

    private Timer animationTimer;
    private SchedulerResult currentResult;
    private int animationIndex = 0;
    private boolean paused = false;

    public SchedulerGUI() {
        processes = new ArrayList<>();

        setTitle("CPU Scheduling Simulator");
        setSize(1400, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initializeUI();
    }

    private void initializeUI() {
        JPanel topPanel = new JPanel(new GridLayout(2, 6, 10, 10));

        processField = new JTextField();
        arrivalField = new JTextField();
        burstField = new JTextField();

        algorithmBox = new JComboBox<>();
        algorithmBox.addItem("FCFS");
        algorithmBox.addItem("RR");
        algorithmBox.addItem("STCF");
        algorithmBox.setSelectedIndex(0);

        quantumField = new JTextField("4");
        quantumField.setColumns(5);
        quantumField.setEnabled(false);

        topPanel.add(new JLabel("Process ID"));
        topPanel.add(new JLabel("Arrival Time"));
        topPanel.add(new JLabel("Burst Sequence"));
        topPanel.add(new JLabel("Algorithm"));
        topPanel.add(new JLabel("Quantum"));
        topPanel.add(new JLabel(""));

        topPanel.add(processField);
        topPanel.add(arrivalField);
        topPanel.add(burstField);
        topPanel.add(algorithmBox);
        topPanel.add(quantumField);

        JButton addButton = new JButton("Add Process");
        JButton removeButton = new JButton("Remove Process");
        JPanel buttonPanel = new JPanel(new GridLayout(2,1));

        buttonPanel.add(addButton);
        buttonPanel.add(removeButton);

        topPanel.add(buttonPanel);

        add(topPanel, BorderLayout.NORTH);

        model = new DefaultTableModel(
                new String[]{"Process", "Arrival", "Burst Sequence"}, 0);

        table = new JTable(model);

        statsModel = new DefaultTableModel(
                new String[]{"Process", "Finish", "Turnaround", "Waiting"}, 0);

        statsTable = new JTable(statsModel);

        JSplitPane leftPanel =
                new JSplitPane(
                        JSplitPane.VERTICAL_SPLIT,
                        new JScrollPane(table),
                        new JScrollPane(statsTable));

        leftPanel.setDividerLocation(350);
        add(leftPanel, BorderLayout.WEST);

        ganttPanel = new GanttPanel();
        add(new JScrollPane(ganttPanel), BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();

        JButton runButton = new JButton("Start Simulation");
        JButton pauseButton = new JButton("Pause");
        JButton resetButton = new JButton("Reset");

        avgWaitingLabel = new JLabel("Average Waiting: -");
        cpuUtilLabel = new JLabel("CPU Utilization: -");

        bottomPanel.add(runButton);
        bottomPanel.add(pauseButton);
        bottomPanel.add(resetButton);
        bottomPanel.add(avgWaitingLabel);
        bottomPanel.add(cpuUtilLabel);

        add(bottomPanel, BorderLayout.SOUTH);

        addButton.addActionListener(e -> addProcess());
        removeButton.addActionListener(e -> removeProcess());
        runButton.addActionListener(e -> startSimulation());
        pauseButton.addActionListener(e -> togglePause(pauseButton));
        resetButton.addActionListener(e -> resetSimulation());

        algorithmBox.addActionListener(e -> {
            String selected = (String) algorithmBox.getSelectedItem();
            quantumField.setEnabled("RR".equals(selected));
        });
    }

    private void addProcess() {
        try {
            String pid = processField.getText().trim();

            int arrival = Integer.parseInt(
                    arrivalField.getText().trim());

            String sequence = burstField.getText().trim();

            Process process = new Process(pid, arrival);

            String[] parts = sequence.split(",");

            for (String part : parts) {
                String[] values = part.split(":");

                String type = values[0].trim();
                int duration = Integer.parseInt(values[1].trim());

                process.addBurst(new Burst(type, duration));
            }

            processes.add(process);

            model.addRow(new Object[]{
                    pid,
                    arrival,
                    sequence
            });

            processField.setText("");
            arrivalField.setText("");
            burstField.setText("");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Invalid Input! Example: CPU:8,IO:4,CPU:3");
        }
    }
    private void removeProcess() {

    int selectedRow = table.getSelectedRow();

    if (selectedRow == -1) {

        JOptionPane.showMessageDialog(
                this,
                "Please select a process.");

        return;
    }

    processes.remove(selectedRow);

    model.removeRow(selectedRow);
}

    private void startSimulation() {
        if (processes.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Please add at least one process.");
            return;
        }

        if (animationTimer != null && animationTimer.isRunning()) {
            animationTimer.stop();
        }

        String algorithm = (String) algorithmBox.getSelectedItem();

        SimulatorEngine engine = new SimulatorEngine();

        if ("RR".equals(algorithm)) {

    int quantum = Integer.parseInt(
            quantumField.getText().trim());

    if (quantum <= 0) {

        JOptionPane.showMessageDialog(
                this,
                "Quantum must be greater than 0.");

        return;
    }

    currentResult = engine.runRR(processes, quantum);

        } else if ("STCF".equals(algorithm)) {
            currentResult = engine.runSTCF(processes);

        } else {
            currentResult = engine.runFCFS(processes);
        }

        animationIndex = 0;
        paused = false;

        statsModel.setRowCount(0);
        avgWaitingLabel.setText("Average Waiting: -");
        cpuUtilLabel.setText("CPU Utilization: -");

        ganttPanel.setTimelines(
                new ArrayList<>(),
                new ArrayList<>());

        animationTimer = new Timer(300, e -> animateStep());
        animationTimer.start();
    }

    private void animateStep() {
        if (currentResult == null) {
            return;
        }

        if (animationIndex <= currentResult.getCpuTimeline().size()) {

            List<String> partialCpu =
                    new ArrayList<>(
                            currentResult.getCpuTimeline()
                                    .subList(0, animationIndex));

            List<String> partialIo =
                    new ArrayList<>(
                            currentResult.getIoTimeline()
                                    .subList(0, animationIndex));

            ganttPanel.setTimelines(partialCpu, partialIo);

            animationIndex++;

        } else {
            animationTimer.stop();
            showFinalStatistics();
        }
    }

    private void showFinalStatistics() {
        avgWaitingLabel.setText(
                String.format(
                        "Average Waiting: %.2f",
                        currentResult.getAverageWaitingTime()));

        cpuUtilLabel.setText(
                String.format(
                        "CPU Utilization: %.2f%%",
                        currentResult.getCpuUtilization()));

        statsModel.setRowCount(0);

        for (Process p : currentResult.getProcesses()) {
            statsModel.addRow(new Object[]{
                    p.getProcessId(),
                    p.getCompletionTime(),
                    p.getTurnaroundTime(),
                    p.getWaitingTime()
            });
        }
    }

    private void togglePause(JButton pauseButton) {
        if (animationTimer == null) {
            return;
        }

        if (!paused) {
            animationTimer.stop();
            paused = true;
            pauseButton.setText("Resume");
        } else {
            animationTimer.start();
            paused = false;
            pauseButton.setText("Pause");
        }
    }

    private void resetSimulation() {
        if (animationTimer != null) {
            animationTimer.stop();
        }

        processes.clear();

        model.setRowCount(0);
        statsModel.setRowCount(0);

        ganttPanel.setTimelines(
                new ArrayList<>(),
                new ArrayList<>());

        avgWaitingLabel.setText("Average Waiting: -");
        cpuUtilLabel.setText("CPU Utilization: -");

        processField.setText("");
        arrivalField.setText("");
        burstField.setText("");

        algorithmBox.setSelectedIndex(0);
        quantumField.setText("4");

        currentResult = null;
        animationIndex = 0;
        paused = false;
    }
}
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;

public class GanttPanel extends JPanel {

    private List<String> cpuTimeline;
    private List<String> ioTimeline;

    public GanttPanel() {
        cpuTimeline = new ArrayList<>();
        ioTimeline = new ArrayList<>();

        setPreferredSize(new Dimension(1200, 250));
        setBackground(Color.WHITE);
    }

    public void setTimelines(List<String> cpuTimeline,
                             List<String> ioTimeline) {

        this.cpuTimeline = cpuTimeline;
        this.ioTimeline = ioTimeline;

        int blockWidth = 35;
        int width = Math.max(1200, 100 + cpuTimeline.size() * blockWidth);
        setPreferredSize(new Dimension(width, 250));

        revalidate();
        repaint();
    }

    private Color getProcessColor(String processId) {

        if (processId == null || processId.equals("IDLE") || processId.trim().isEmpty()) {
            return Color.LIGHT_GRAY;
        }

        switch (processId) {
            case "P1":
                return new Color(52, 152, 219);
            case "P2":
                return new Color(231, 76, 60);
            case "P3":
                return new Color(46, 204, 113);
            case "P4":
                return new Color(241, 196, 15);
            case "P5":
                return new Color(155, 89, 182);
            default:
                return new Color(149, 165, 166);
        }
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

        int blockWidth = 35;
        int blockHeight = 40;

        int cpuY = 50;
        int ioY = 130;

        g2.setFont(new Font("Arial", Font.BOLD, 14));

        g2.setColor(Color.BLACK);
        g2.drawString("CPU", 10, cpuY + 25);
        g2.drawString("I/O", 10, ioY + 25);

        for (int i = 0; i < cpuTimeline.size(); i++) {

            int x = 60 + (i * blockWidth);
            String cpu = cpuTimeline.get(i);

            g2.setColor(getProcessColor(cpu));
            g2.fillRect(x, cpuY, blockWidth, blockHeight);

            g2.setColor(Color.BLACK);
            g2.drawRect(x, cpuY, blockWidth, blockHeight);

            g2.drawString(cpu, x + 5, cpuY + 25);
            g2.drawString(String.valueOf(i), x, cpuY - 5);
        }

        for (int i = 0; i < ioTimeline.size(); i++) {

            int x = 60 + (i * blockWidth);
            String io = ioTimeline.get(i);

            g2.setColor(getProcessColor(io));
            g2.fillRect(x, ioY, blockWidth, blockHeight);

            g2.setColor(Color.BLACK);
            g2.drawRect(x, ioY, blockWidth, blockHeight);

            g2.drawString(io, x + 5, ioY + 25);
        }

        if (!cpuTimeline.isEmpty()) {
            int lastX = 60 + (cpuTimeline.size() * blockWidth);
            g2.drawString(String.valueOf(cpuTimeline.size()), lastX, cpuY - 5);
        }
    }
}
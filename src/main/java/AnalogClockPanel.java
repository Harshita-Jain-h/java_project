/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import javax.swing.*;
import java.awt.*;
import java.util.Calendar;

/**
 *
 * @author harsh
 */
public class AnalogClockPanel extends JPanel {
    public AnalogClockPanel() {
        setPreferredSize(new Dimension(200, 200));
        Timer timer = new Timer(1000, e -> repaint());
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int width = getWidth();
        int height = getHeight();
        int radius = Math.min(width, height) / 2 - 10;
        int centerX = width / 2;
        int centerY = height / 2;

        // Draw clock circle
        g2.setColor(Color.WHITE);
        g2.fillOval(centerX - radius, centerY - radius, radius * 2, radius * 2);
        g2.setColor(Color.BLACK);
        g2.drawOval(centerX - radius, centerY - radius, radius * 2, radius * 2);

        // Draw clock numbers
        for (int i = 1; i <= 12; i++) {
            double angle = Math.toRadians(i * 30 - 90);
            int x = centerX + (int) ((radius - 25) * Math.cos(angle));
            int y = centerY + (int) ((radius - 25) * Math.sin(angle));
            g2.drawString(String.valueOf(i), x - 5, y + 5);
        }

        // Get current time
        Calendar now = Calendar.getInstance();
        int hour = now.get(Calendar.HOUR);
        int minute = now.get(Calendar.MINUTE);
        int second = now.get(Calendar.SECOND);

        // Draw hands
        drawHand(g2, centerX, centerY, (hour + minute/60.0) * 30 - 90, radius - 60, 6); // Hour
        drawHand(g2, centerX, centerY, minute * 6 - 90, radius - 40, 4); // Minute
        drawHand(g2, centerX, centerY, second * 6 - 90, radius - 20, 2, Color.RED); // Second
    }

    private void drawHand(Graphics2D g2, int x, int y, double angle, int length, int width) {
        drawHand(g2, x, y, angle, length, width, Color.BLACK);
    }

    private void drawHand(Graphics2D g2, int x, int y, double angle, int length, int width, Color color) {
        g2.setColor(color);
        g2.setStroke(new BasicStroke(width));
        int xEnd = x + (int) (length * Math.cos(Math.toRadians(angle)));
        int yEnd = y + (int) (length * Math.sin(Math.toRadians(angle)));
        g2.drawLine(x, y, xEnd, yEnd);
    }
}

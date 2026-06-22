import java.awt.*;
import javax.swing.*;

public class AppleDrawing extends JPanel {

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        // Smooth edges
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                            RenderingHints.VALUE_ANTIALIAS_ON);

       
        g2.setColor(new Color(220, 20, 60)); // red color
        g2.fillOval(100, 100, 120, 120);
        g2.fillOval(160, 100, 120, 120);

        // Blend center to make it look round
        g2.setColor(new Color(200, 0, 40));
        g2.fillOval(130, 120, 120, 120);

        // 🍃 Leaf
        g2.setColor(new Color(34, 139, 34)); // green
        int[] leafX = {180, 200, 220};
        int[] leafY = {80, 60, 80};
        g2.fillPolygon(leafX, leafY, 3);

    
        g2.setColor(new Color(139, 69, 19)); // brown
        g2.setStroke(new BasicStroke(6));
        g2.drawLine(190, 90, 190, 60);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Apple Diagram");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 400);
        frame.add(new AppleDrawing());
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}

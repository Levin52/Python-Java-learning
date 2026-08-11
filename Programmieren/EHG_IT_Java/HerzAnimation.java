import javax.swing.*;
import java.awt.*;
import java.awt.geom.GeneralPath;
import java.util.Random;

public class HerzAnimation extends JPanel {

    private static final int WIDTH = 600;
    private static final int HEIGHT = 600;
    private static float scale = 1f; // fuer Herzschlag
    private static final Random rand = new Random();

    private static final int TOTAL_POINTS = 1000;
    private Point[] herzPunkte = new Point[TOTAL_POINTS];
    private int gefuelltePunkte = 0;

    public static void main(String[] args) throws InterruptedException {
        JFrame fenster = new JFrame("Pulsierendes Herz");
        HerzAnimation panel = new HerzAnimation();
        panel.setPreferredSize(new Dimension(WIDTH, HEIGHT));
        fenster.add(panel);
        fenster.pack();
        fenster.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        fenster.setVisible(true);

        // Herzschlag-Animation
        new Thread(() -> {
            try {
                for (int i = 0; i < 200; i++) {
                    scale = 1f + 0.05f * (float)Math.sin(i * 0.2);
                    panel.repaint();
                    Thread.sleep(30);
                }
            } catch (Exception e) {}
        }).start();

        // Herz zufaellig fuellen
        for (int i = 0; i < panel.herzPunkte.length; i++) {
            panel.herzPunkte[i] = panel.randomPointInHeart();
        }

        for (int i = 0; i < panel.herzPunkte.length; i++) {
            panel.gefuelltePunkte++;
            panel.repaint();
            Thread.sleep(50);
        }

        // Herz 20 Sekunden stehen lassen
        Thread.sleep(20000);

        fenster.dispose();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(Color.WHITE);
        g2.fillRect(0, 0, WIDTH, HEIGHT);

        int centerX = WIDTH / 2;
        int centerY = HEIGHT / 2 + 50;

        // Herzform
        GeneralPath herz = new GeneralPath();
        herz.moveTo(centerX, centerY - 100);
        herz.curveTo(centerX + 150, centerY - 200, centerX + 200, centerY + 50, centerX, centerY + 150);
        herz.curveTo(centerX - 200, centerY + 50, centerX - 150, centerY - 200, centerX, centerY - 100);
        herz.closePath();

        // Herzrand schwarz
        g2.setColor(Color.BLACK);
        g2.setStroke(new BasicStroke(4));
        g2.draw(herz);

        // Herz pulsieren
        g2.translate(centerX, centerY);
        g2.scale(scale, scale);
        g2.translate(-centerX, -centerY);

        // Herz fuellen: random Punkte zeichnen
        g2.setColor(Color.RED);
        for (int i = 0; i < gefuelltePunkte; i++) {
            Point p = herzPunkte[i];
            g2.fillRect(p.x, p.y, 3, 3);
        }
    }

    // Generiert zufaelligen Punkt innerhalb des Herz
    private Point randomPointInHeart() {
        int centerX = WIDTH / 2;
        int centerY = HEIGHT / 2 + 50;
        while (true) {
            int x = rand.nextInt(WIDTH);
            int y = rand.nextInt(HEIGHT);
            GeneralPath herz = new GeneralPath();
            herz.moveTo(centerX, centerY - 100);
            herz.curveTo(centerX + 150, centerY - 200, centerX + 200, centerY + 50, centerX, centerY + 150);
            herz.curveTo(centerX - 200, centerY + 50, centerX - 150, centerY - 200, centerX, centerY - 100);
            herz.closePath();
            if (herz.contains(x, y)) return new Point(x, y);
        }
    }
}

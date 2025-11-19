import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.awt.image.BufferedImage;

/**
 * Single-file Java 25 demo:
 * - Complex bright background: lines every 2 px
 * - Ellipse at mouse position
 * - Explicit double buffering with BufferedImage
 */
public class Main extends JFrame {

    public Main() {
        super("Complex Bright Background + Ellipse (Double Buffering)");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        DrawPanel panel = new DrawPanel();
        add(panel, BorderLayout.CENTER);

        setSize(800, 600);
        setLocationRelativeTo(null);
    }

    static void main() {
        SwingUtilities.invokeLater(() -> {
            Main frame = new Main();
            frame.setVisible(true);
        });
    }

    /**
     * Панель, где всё рисуется.
     * Используем ручной дабл-буфер через BufferedImage.
     */
    private static class DrawPanel extends JPanel implements MouseMotionListener, MouseListener {

        // Эллипс
        private static final int ELLIPSE_WIDTH = 120;
        private static final int ELLIPSE_HEIGHT = 80;
        // Позиция мыши
        private int mouseX = -1;
        private int mouseY = -1;
        // Дабл-буфер
        private BufferedImage backBuffer;

        public DrawPanel() {
            setBackground(Color.BLACK);
            addMouseMotionListener(this);
            addMouseListener(this);
            setDoubleBuffered(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            if (backBuffer == null || backBuffer.getWidth() != getWidth() || backBuffer.getHeight() != getHeight()) {
                if (getWidth() > 0 && getHeight() > 0) {
                    backBuffer = new BufferedImage(getWidth(), getHeight(), BufferedImage.TYPE_INT_ARGB);
                } else {
                    return;
                }
            }

            Graphics2D g2 = backBuffer.createGraphics();
            try {
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Базовый фон остаётся тёмным, чтобы яркие цвета были контрастными
                g2.setColor(new Color(10, 10, 15));
                g2.fillRect(0, 0, getWidth(), getHeight());

                // Яркий сложный фон
                drawComplexBackground(g2);

                // Эллипс на позиции мыши
                if (mouseX >= 0 && mouseY >= 0) {
                    drawEllipseAtMouse(g2);
                }
            } finally {
                g2.dispose();
            }

            g.drawImage(backBuffer, 0, 0, null);
        }

        private void drawComplexBackground(Graphics2D g2) {
            // Яркие неоновые цвета
            // Вертикальные линии — сине-голубые
            Color v1 = new Color(0, 190, 255);    // яркий голубой
            Color v2 = new Color(0, 130, 255);    // более тёмный синий

            // Горизонтальные линии — розово-фиолетовые
            Color h1 = new Color(255, 80, 190);   // яркий розовый
            Color h2 = new Color(220, 120, 255);  // фиолетовый

            // Вертикальные линии каждые 2 px
            for (int x = 0; x < getWidth(); x += 2) {
                g2.setColor((x / 2) % 2 == 0 ? v1 : v2);
                g2.drawLine(x, 0, x, getHeight());
            }

            // Горизонтальные линии каждые 2 px
            for (int y = 0; y < getHeight(); y += 2) {
                g2.setColor((y / 2) % 2 == 0 ? h1 : h2);
                g2.drawLine(0, y, getWidth(), y);
            }

            // Цветной градиент поверх, чтобы фон выглядел ещё сложнее,
            // но не перебивал сетку (полупрозрачный)
            GradientPaint gp = new GradientPaint(
                    0, 0, new Color(0, 0, 0, 40),
                    getWidth(), getHeight(), new Color(40, 0, 60, 120) // тёмный фиолетовый оттенок
            );
            g2.setPaint(gp);
            g2.fillRect(0, 0, getWidth(), getHeight());
        }

        private void drawEllipseAtMouse(Graphics2D g2) {
            int x = mouseX - ELLIPSE_WIDTH / 2;
            int y = mouseY - ELLIPSE_HEIGHT / 2;

            // Тень эллипса — чуть более мягкая и прозрачная
            g2.setColor(new Color(0, 0, 0, 90));
            g2.fillOval(x + 5, y + 5, ELLIPSE_WIDTH, ELLIPSE_HEIGHT);

            // Яркий основной эллипс, но прозрачно, чтобы фон явно просвечивал
            g2.setColor(new Color(0, 255, 200, 120)); // ещё ярче по цвету, но с хорошей прозрачностью
            g2.fillOval(x, y, ELLIPSE_WIDTH, ELLIPSE_HEIGHT);

            // Обводка — яркая, чтобы чётко отделяться от фона
            g2.setStroke(new BasicStroke(3f));
            g2.setColor(new Color(255, 255, 120, 230)); // тёплый почти-жёлтый
            g2.drawOval(x, y, ELLIPSE_WIDTH, ELLIPSE_HEIGHT);
        }

        // ===== Mouse events =====

        @Override
        public void mouseMoved(MouseEvent e) {
            mouseX = e.getX();
            mouseY = e.getY();
            repaint();
        }

        @Override
        public void mouseDragged(MouseEvent e) {
            mouseMoved(e);
        }

        @Override
        public void mouseClicked(MouseEvent e) {
            // не обязателен для ТЗ
        }

        @Override
        public void mousePressed(MouseEvent e) {
            // not used
        }

        @Override
        public void mouseReleased(MouseEvent e) {
            // not used
        }

        @Override
        public void mouseEntered(MouseEvent e) {
            // not used
        }

        @Override
        public void mouseExited(MouseEvent e) {
            mouseX = -1;
            mouseY = -1;
            repaint();
        }
    }
}

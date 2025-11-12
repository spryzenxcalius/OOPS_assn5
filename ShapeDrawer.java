package assn5;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.geom.Ellipse2D;
import java.util.ArrayList;

public class ShapeDrawer extends JFrame {
	private static final long serialVersionUID = 1L;
    public ShapeDrawer() {
        setTitle("Shape Drawer");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        add(new DrawPanel());
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ShapeDrawer::new);
    }
}

class DrawPanel extends JPanel {
    private final ArrayList<Shape> shapes = new ArrayList<>();
    private Point start, end;
    private String shapeType = "Rectangle";

    public DrawPanel() {
        setBackground(Color.WHITE);
        MouseAdapter mouseHandler = new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                start = e.getPoint();
            }
            public void mouseReleased(MouseEvent e) {
                end = e.getPoint();
                addShape();
                repaint();
            }
        };
        addMouseListener(mouseHandler);
        addMouseMotionListener(mouseHandler);

        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                if (e.getKeyChar() == 'r') shapeType = "Rectangle";
                if (e.getKeyChar() == 'c') shapeType = "Circle";
            }
        });
    }

    private void addShape() {
        if (start != null && end != null) {
            int x = Math.min(start.x, end.x);
            int y = Math.min(start.y, end.y);
            int w = Math.abs(start.x - end.x);
            int h = Math.abs(start.y - end.y);
            if ("Rectangle".equals(shapeType))
                shapes.add(new Rectangle(x, y, w, h));
            else if ("Circle".equals(shapeType)) {
                int diameter = Math.max(w, h);
                shapes.add(new Ellipse2D.Float(x, y, diameter, diameter));
            }
        }
        start = end = null;
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setColor(Color.BLUE);
        for (Shape shape : shapes)
            g2.draw(shape);
    }
}
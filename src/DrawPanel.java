import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import javax.imageio.ImageIO;
import javax.swing.*;

// This panel represents the animated part of the view with the car images.

public class DrawPanel extends JPanel {
    // To keep track of a single car's position
    ArrayList<Point> points = new ArrayList<>();
    ArrayList<BufferedImage> images = new ArrayList<>();

    void addCar(Car car) {
        BufferedImage image = loadImage(car.getModelName());
        images.add(image);
        points.add(new Point());
    }

    private BufferedImage loadImage(String modelName) {
        try {
            return ImageIO.read(DrawPanel.class.getResourceAsStream("pics/" + modelName + ".jpg"));
        } catch (IOException | IllegalArgumentException e) {
            e.printStackTrace();
            return null;
        }
    }

    void moveit(int index, int x, int y) {
        points.get(index).x = x;
        points.get(index).y = y;
    }

    // Initializes the panel and reads the images
    public DrawPanel(int x, int y) {
        this.setDoubleBuffered(true);
        this.setPreferredSize(new Dimension(x, y));
        this.setBackground(Color.green);
    }

    // This method is called each time the panel updates/refreshes/repaints itself
    // TODO: Change to suit your needs.
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (int i = 0; i < points.size(); i++) {
            g.drawImage(images.get(i), points.get(i).x, points.get(i).y, null);
        }
    }
}

import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

/**
 * This class represents the full view of the MVC pattern of your car simulator.
 * It initializes with being center on the screen and attaching its controller in its state.
 * It communicates with the Controller by calling its methods when an action fires in
 * its components.
 * TODO: Write more actionListeners and wire the rest of the buttons
 **/

public class CarView extends JFrame implements CarObserver {
    public static final int X = 800;
    public static final int Y = 800;

    public void actOnModelChange(List<Car> cars) {
        // Makes sure that drawPanel has registered all cars in the list
        while (drawPanel.points.size() < cars.size()) {
            Car carToAdd = cars.get(drawPanel.points.size());
            drawPanel.addCar(carToAdd);
        }
        while (drawPanel.points.size() > cars.size()) {
            drawPanel.points.remove(drawPanel.points.size() - 1);
            drawPanel.images.remove(drawPanel.images.size() - 1);
        }
        // Updates the positions and repaints
        for (int i = 0; i < cars.size(); i++) {
            Car car = cars.get(i);
            int x = Math.round(car.getX_coordinate());
            int y = Math.round(car.getY_coordinate());
            drawPanel.moveit(i, x, y);
        }
        drawPanel.repaint();
    }

    DrawPanel drawPanel = new DrawPanel(X, Y-240);

    // Constructor
    public CarView(String framename, JPanel controls) {
        initComponents(framename, controls);
    }

    private void initComponents(String title, JPanel controls) {
        this.setTitle(title);
        this.setPreferredSize(new Dimension(X,Y));
        this.setLayout(new FlowLayout(FlowLayout.LEFT, 0, 0));

        this.add(drawPanel);
        this.add(controls);

        this.pack();

        Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();

        this.setLocation(dim.width/2-this.getSize().width/2, dim.height/2-this.getSize().height/2);

        this.setVisible(true);

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    }
}
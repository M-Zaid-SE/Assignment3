import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

/*
 * This class represents the Controller part in the MVC pattern.
 * Its responsibilities are to listen to the View and responds in a appropriate manner by
 * modifying the model state and the updating the view.
 */

public class CarController {
    public static final int X = 840;

    CarModel model;

    JPanel panel = new JPanel();

    JPanel controlPanel = new JPanel();

    JPanel gasPanel = new JPanel();
    JPanel brakePanel = new JPanel();
    JSpinner gasSpinner;
    JSpinner brakeSpinner;
    int gasAmount = 50;
    int brakeAmount = 0; //added
    JLabel gasLabel = new JLabel("Amount of gas");
    JLabel brakeLabel = new JLabel("Amount of brake");

    JButton gasButton = new JButton("Gas");
    JButton brakeButton = new JButton("Brake");
    JButton leftButton = new JButton("← Turn left ←");
    JButton rightButton = new JButton("→ Turn right →");
    JButton turboOnButton = new JButton("Saab Turbo on");
    JButton turboOffButton = new JButton("Saab Turbo off");

    JButton startButton = new JButton("Start all cars");
    JButton stopButton = new JButton("Stop all cars");

    JButton addCarButton = new JButton("Add car");
    JButton removeCarButton = new JButton("Remove car");


    public CarController(CarModel model) {
        this.model = model;
        initComponents();
    }

    private void initComponents() {
        panel.setLayout(new FlowLayout(FlowLayout.LEFT, 0, 0));

        SpinnerModel spinnerModel =
                new SpinnerNumberModel(gasAmount, //initial value
                        0, //min
                        100, //max
                        1);//step
        gasSpinner = new JSpinner(spinnerModel);
        gasSpinner.addChangeListener(e -> {
            gasAmount = (int) ((JSpinner) e.getSource()).getValue();
        });

        gasPanel.setLayout(new BorderLayout());
        gasPanel.add(gasLabel, BorderLayout.PAGE_START);
        gasPanel.add(gasSpinner, BorderLayout.PAGE_END);

        panel.add(gasPanel);

        SpinnerModel spinnerModelBrake =
                new SpinnerNumberModel(brakeAmount, //initial value
                        0, //min
                        100, //max
                        1);//step
        brakeSpinner = new JSpinner(spinnerModelBrake);
        brakeSpinner.addChangeListener(e -> {
            brakeAmount = (int) ((JSpinner) e.getSource()).getValue();
        });

        brakePanel.setLayout(new BorderLayout());
        brakePanel.add(brakeLabel, BorderLayout.PAGE_START);
        brakePanel.add(brakeSpinner, BorderLayout.PAGE_END);

        panel.add(brakePanel);

        controlPanel.setLayout(new GridLayout(3, 3));

        controlPanel.add(gasButton, 0);
        controlPanel.add(turboOnButton, 1);
        controlPanel.add(brakeButton, 2);
        controlPanel.add(turboOffButton, 3);
        controlPanel.add(leftButton, 4);
        controlPanel.add(rightButton, 5);
        controlPanel.add(addCarButton, 6);
        controlPanel.add(removeCarButton, 7);
        controlPanel.setPreferredSize(new Dimension((X / 2) + 4, 200));
        panel.add(controlPanel);
        controlPanel.setBackground(Color.CYAN);


        startButton.setBackground(Color.blue);
        startButton.setForeground(Color.green);
        startButton.setPreferredSize(new Dimension(X / 5 - 15, 200));
        panel.add(startButton);

        stopButton.setBackground(Color.red);
        stopButton.setForeground(Color.black);
        stopButton.setPreferredSize(new Dimension(X / 5 - 15, 200));
        panel.add(stopButton);

        // This actionListener is for the gas button only
        // TODO: Create more for each component as necessary
        gasButton.addActionListener(e -> {
            model.gas(gasAmount);
        });

        brakeButton.addActionListener(e -> {
            model.brake(brakeAmount);
        });

        leftButton.addActionListener(e -> {
            model.turnLeft();
        });

        rightButton.addActionListener(e -> {
            model.turnRight();
        });

        stopButton.addActionListener(e -> {
            model.stopCar();
        });

        startButton.addActionListener(e -> {
            model.startCar();
        });

        turboOnButton.addActionListener(e -> {
            model.turboOn();
        });

        turboOffButton.addActionListener(e -> model.turboOff());

        addCarButton.addActionListener(e -> model.addCar());

        removeCarButton.addActionListener(e -> model.removeCar());
    }
}





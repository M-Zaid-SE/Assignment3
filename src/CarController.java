import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

/*
 * This class represents the Controller part in the MVC pattern.
 * Its responsibilities are to listen to the View and responds in a appropriate manner by
 * modifying the model state and the updating the view.
 */

public class CarController {
    // The delay (ms) corresponds to 20 updates/second (hz)
    private final int delay = 50;
    // The timer is started with a listener (see below) that executes the statements
    // each step between delays.
    private Timer timer = new Timer(delay, new TimerListener());

    // The frame that represents this instance View of the MVC pattern
    CarView frame;
    // TODO A list of cars, modify if needed
    ArrayList<Car> cars = new ArrayList<>();

    public void startTimer() {
        this.timer.start();
    }

    /* Each step, the TimerListener moves all cars in the list and tells the
     * view to update its images. TODO Change this method to your needs.
     */
    private class TimerListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            for(int i = 0; i < cars.size(); i++) {
                Car car = cars.get(i);
                car.move();
                int x = Math.round(car.getX_coordinate());
                int y = Math.round(car.getY_coordinate());
                if (x > 700 || x < 0 || y > 500 || y < 0) {
                    car.stopEngine();
                    car.turnLeft();
                    car.turnLeft();
                    car.startEngine();
                }
                frame.drawPanel.moveit(i, x, y);
            }
            frame.drawPanel.repaint();
        }
    }

    void registerCars() {
        for (Car car : cars) {
            if (car instanceof Saab95) frame.drawPanel.addCar(frame.drawPanel.saabImage);
            else frame.drawPanel.addCar(frame.drawPanel.volvoImage);    }
    }

    void gas(int amount) {

        double gas = ((double) amount) / 100;
        for (Car car : cars) {
            car.gas(gas);
        }

    }

    void brake(int amount){
        double brake = ((double) amount) / 100;
        for (Car car : cars) {
            car.brake(brake);
        }
    }

    void turnLeft(){
        for (Car car : cars) {
            car.turnRight();
        }
    }

    void turnRight(){
        for (Car car : cars) {
            car.turnLeft();
        }
    }

    void stopCar(){
        for (Car car : cars) {
            car.stopEngine();
        }
    }

    void startCar(){
        for (Car car : cars) {
            car.startEngine();
        }
    }

    void turboOn() {
        for (Car car : cars) {
            car.setTurboOn();
        }
    }
    void turboOff() {
       for (Car car : cars) {
           car.setTurboOff();
            }
        }
    }


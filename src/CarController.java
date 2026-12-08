import javax.swing.*;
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
    private final int delay = 50;
    private Timer timer;

    // The frame that represents this instance View of the MVC pattern
    ArrayList<Car> cars = new ArrayList<>();
    private List<CarObserver> observers = new ArrayList<>();

    public void addObserver(CarObserver observer) {
        observers.add(observer);
    }

    // Initializes the timer in a constructor once frame is available
    public void startTimer() {
        this.timer = new Timer(delay, new TimerListener(cars, observers));
        this.timer.start();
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


import javax.swing.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class CarModel {
    private final int delay = 50;
    private Timer timer;

    ArrayList<Car> cars = new ArrayList<>();
    private List<CarObserver> observers = new ArrayList<>();
    private final int maxCars = 5;

    public void addObserver(CarObserver observer) {
        observers.add(observer);
    }

    public void startTimer() {
        this.timer = new Timer(delay, new TimerListener());
        this.timer.start();
    }

    private class TimerListener implements ActionListener {
        @Override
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
            }
            notifyObservers();
        }
    }

    private void notifyObservers() {
        for (CarObserver observer : observers) {
            observer.actOnModelChange(cars);
        }
    }

    void addCar() {
        if (cars.size() >= maxCars) return;
        Car car;
        if (new Random().nextBoolean()) car = CarFactory.createVolvo240();
        else car = CarFactory.createSaab95();
        car.x_coordinate = new Random().nextInt(600);
        cars.add(car);
    }

    void removeCar() {
        if (cars.isEmpty()) return;
        cars.remove(cars.size()- 1);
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


import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class TimerListener implements ActionListener {
    private ArrayList<Car> cars;
    private List<CarObserver> observers;

    //To receive the need from the reference
    public TimerListener(ArrayList<Car> cars, List<CarObserver> observers) {
        this.cars = cars;
        this.observers = observers;
    }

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

    private void notifyObservers() {
        for (CarObserver observer : observers) {
            observer.actOnModelChange(cars);
        }
    }
}
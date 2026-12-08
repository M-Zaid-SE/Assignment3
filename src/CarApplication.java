void main() {
    // Instance of this class
    CarController cc = new CarController();

    cc.cars.add(new Volvo240());

    Saab95 saab = new Saab95();
    saab.x_coordinate = 200;
    cc.cars.add(saab);

    // Start a new view and send a reference to the controller
    CarView frame = new CarView("CarSim 1.0", cc);
    cc.addObserver(frame);
    cc.startTimer();
}
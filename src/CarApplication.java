void main() {
    CarModel model = new CarModel();

    model.cars.add(CarFactory.createVolvo240());

    Car saab = CarFactory.createSaab95();
    saab.x_coordinate = 200;
    model.cars.add(saab);

    CarController cc = new CarController(model);

    CarView frame = new CarView("CarSim 1.0", cc.panel);
    model.addObserver(frame);
    model.startTimer();
}
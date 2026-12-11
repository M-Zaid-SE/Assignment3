import java.awt.*;
import java.util.Objects;

public abstract class Car implements Movable{
    public String direction = "North";
    public int x_coordinate = 0;
    public int y_coordinate = 0;
    public int nrDoors;
    public double enginePower;
    public double currentSpeed;
    public Color color;
    public String modelName;
    private Engine engine;

    public Car(int nrDoors, int enginePower, Color color, String modelName, Engine engine) {
        this.nrDoors = nrDoors;
        this.enginePower = enginePower;
        this.color = color;
        this.modelName = modelName;
        this.engine = engine;
        stopEngine();
    }

    public String getModelName() {
        return modelName;
    }

    public int getNrDoors() {
        return nrDoors;
    }

    public double getEnginePower() {
        return enginePower;
    }

    public double getCurrentSpeed() {
        // sanity check
        if(0 <= currentSpeed && currentSpeed <= enginePower){ return currentSpeed;}
        else{IO.println("Current speed should be between 0 and "+ enginePower); return 0.0;}}

    public Color getColor() {
        return color;
    }

    public int getX_coordinate() {
        return this.x_coordinate;
    }


    public int getY_coordinate() {

        return this.y_coordinate;
    }

    public void setTurboOn() {
        engine.setTurbo(true);
    }

    public void setTurboOff() {
        engine.setTurbo(false);
    }

    public void setColor(Color clr) {
        color = clr;
    }

    public void startEngine() {
        if(currentSpeed == 0) {currentSpeed = 0.1;}
    }

    public void stopEngine() {
        currentSpeed = 0;
    }

    public double speedFactor() {
        return engine.getSpeedFactor();
    }

    public void incrementSpeed(double amount) { currentSpeed = getCurrentSpeed() + speedFactor() * amount;}

    public void decrementSpeed(double amount) {
        currentSpeed = getCurrentSpeed() - speedFactor() * amount;
    }

    public void gas(double amount) {
        if(0 <= amount && amount <= 1) {incrementSpeed(amount);}
        else{IO.println("Gas must be value between 0 and 1.");}
    }

    public void brake(double amount) {
        if(0 <= amount && amount <= 1) {decrementSpeed(amount);}
        else{IO.println("Brake must be value between 0 and 1.");}
    }




    @Override
    public void move(){
        if(Objects.equals(direction, "North")){y_coordinate += currentSpeed;}
        else if(Objects.equals(direction, "East")){x_coordinate += currentSpeed;}
        else if(Objects.equals(direction, "South")){y_coordinate -= currentSpeed;}
        else if(Objects.equals(direction, "West")){x_coordinate -= currentSpeed;}
    }

    @Override
    public void turnLeft() {
        if(Objects.equals(direction, "North")){direction = "West";}
        else if(Objects.equals(direction, "East")){direction = "North";}
        else if(Objects.equals(direction, "South")){direction = "East";}
        else if(Objects.equals(direction, "West")){direction = "South";}
    }
    @Override
    public void turnRight() {
        if(Objects.equals(direction, "North")){direction = "East";}
        else if(Objects.equals(direction, "East")){direction = "South";}
        else if(Objects.equals(direction, "South")){direction = "West";}
        else if(Objects.equals(direction, "West")){direction = "North";}
    }

}



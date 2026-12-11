public class TurboEngine implements Engine {
    private double enginePower;
    private boolean turboOn;

    public TurboEngine(double enginePower) {
        this.enginePower = enginePower;
    }

    public double getSpeedFactor() {
        double turbo = 1;
        if(turboOn) turbo = 1.3;
        return enginePower * 0.01 * turbo;
    }

    public void setTurbo(boolean on) {
        turboOn = on;
    }
}

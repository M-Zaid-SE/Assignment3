public class StandardEngine implements Engine {
    private double enginePower;
    private double trimFactor;

    public StandardEngine(double enginePower, double trimFactor) {
        this.enginePower = enginePower;
        this.trimFactor = trimFactor;
    }

    public double getSpeedFactor() {
        return enginePower * 0.01 * trimFactor;
    }

    public void setTurbo(boolean on) { }
}

package engine;

public class MixedHybridEngine implements Engine {
    private Engine gas = new GasolineEngine();
    private Engine electric = new ElectronicEngine();
    private int currentCarSpeed = 0;

    public void updateCarSpeed(int speed) {
        this.currentCarSpeed = speed;
    }

    private Engine getActiveEngine() {
        return (currentCarSpeed < 50) ? electric : gas;
    }

    public void increase() { getActiveEngine().increase(); }
    public void decrease() { getActiveEngine().decrease(); }
    public int getInternalSpeed() { return getActiveEngine().getInternalSpeed(); }
    public String getName() {
        return "Mixed Hybrid [" + getActiveEngine().getName() + " Active]";
    }
}

package engine;

public class GasolineEngine implements Engine {
    private int speed = 0;

    @Override
    public void increase() {
        speed++;
    }

    @Override
    public void decrease() {
        speed--;
    }

    @Override
    public int getInternalSpeed() {
        return speed;
    }

    @Override
    public String getName() {
        return "Gasoline Engine";
    }
}

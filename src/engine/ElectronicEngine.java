package engine;

public class ElectronicEngine implements Engine{
    private int speed = 0;

    @Override public void increase() { speed++; }
    @Override public void decrease() { speed--; }
    @Override public int getInternalSpeed() { return speed; }
    @Override public String getName() { return "Electronic Engine"; }
}

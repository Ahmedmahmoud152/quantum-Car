package engine;

public class ElectronicEngine implements Engine{
    private int speed = 0;
    public void increase() { speed++; }
    public void decrease() { speed--; }
    public int getInternalSpeed() { return speed; }
    public String getName() { return "Electronic Engine"; }
}

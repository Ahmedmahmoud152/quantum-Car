import car.Car;
import factory.CarFactory;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // Create a Hybrid Car
        Car myCar = CarFactory.createCar(CarFactory.EngineType.HYBRID);

        myCar.start();

        // Accelerate past 50 to see hybrid logic switch from Electric to Gas
        for (int i = 0; i < 4; i++) {
            myCar.accelerate();
        }

        // Replace engine on the fly
        myCar.setEngine(CarFactory.produceEngine(CarFactory.EngineType.ELECTRIC));
        myCar.brake();
    }
}
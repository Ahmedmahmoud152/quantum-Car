import car.Car;
import factory.CarFactory;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Car myCar = CarFactory.createCar(CarFactory.EngineType.HYBRID);

        myCar.start();

        for (int i = 0; i < 4; i++) {
            myCar.accelerate();
        }


        myCar.setEngine(CarFactory.produceEngine(CarFactory.EngineType.ELECTRIC));
        myCar.brake();
    }
}
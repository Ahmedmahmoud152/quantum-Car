package factory;

import car.Car;
import engine.ElectronicEngine;
import engine.Engine;
import engine.GasolineEngine;
import engine.MixedHybridEngine;

public class CarFactory {
    public enum EngineType { GAS, ELECTRIC, HYBRID }

    public static Car createCar(EngineType type) {
        return new Car(produceEngine(type));
    }

    public static Engine produceEngine(EngineType type) {
        switch (type) {
            case GAS: return new GasolineEngine();
            case ELECTRIC: return new ElectronicEngine();
            case HYBRID: return new MixedHybridEngine();
            default: throw new IllegalArgumentException("Unknown Engine Type");
        }
    }
}
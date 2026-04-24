package car;

import engine.Engine;
import engine.MixedHybridEngine;

public class Car {
    private Engine engine;
    private int speed = 0;

    public Car(Engine engine) {
        this.engine = engine;
    }

    public void setEngine(Engine engine) {
        this.engine = engine;
        System.out.println("Engine replaced with: " + engine.getName());
    }

    public void start() {
        this.speed = 0;
        System.out.println("Car started. Speed: " + speed);
    }

    public void stop() {
        if (speed == 0) {
            System.out.println("Engine stopped.");
        } else {
            System.out.println("Cannot stop! Speed must be 0. Current speed: " + speed);
        }
    }

    public void accelerate() {
        if (speed <= 180) {
            speed += 20;
            syncEngine();
            System.out.println("Accelerating... Speed: " + speed + " km/h (" + engine.getName() + ")");
        }
    }

    public void brake() {
        if (speed >= 20) {
            speed -= 20;
            syncEngine();
            System.out.println("Braking... Speed: " + speed + " km/h (" + engine.getName() + ")");
        }
    }

    private void syncEngine() {
        // Advise the engine of current speed (specifically for Hybrid logic)
        if (engine instanceof MixedHybridEngine) {
            ((MixedHybridEngine) engine).updateCarSpeed(this.speed);
        }
        // Requirement: Car advises engine to increase/decrease speed
        engine.increase();
    }
}

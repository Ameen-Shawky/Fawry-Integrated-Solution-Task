public class Car {
    Engine activeEngine;
    int currentSpeed;

    public Car(Engine e) {
        this.activeEngine = e;
        this.currentSpeed = 0;
    }

    public void setEngine(Engine e) {
        if (currentSpeed > 0) {
            System.out.println("can't swap engine, car is moving");
            return;
        }
        
        if (activeEngine.isRunning()) {
            activeEngine.stop();
        }
        
        activeEngine = e;
    }

    public Engine getEngine() {
        return activeEngine;
    }

    public void start() {
        currentSpeed = 0;
        activeEngine.start();
    }

    public void stop() {
        if (currentSpeed > 0) {
            System.out.println("warning: stop the car first");
            return;
        }
        activeEngine.stop();
    }

    public void accelerate() {
        if (!activeEngine.isRunning()) {
            return;
        }

        currentSpeed += 20;
        if (currentSpeed > 200) {
            currentSpeed = 200;
        }
        
        activeEngine.adjustSpeedTo(currentSpeed);
        System.out.println("speed: " + currentSpeed);
    }

    public void brake() {
        if (currentSpeed > 0) {
            currentSpeed -= 20;
            if (currentSpeed < 0) {
                currentSpeed = 0;
            }
            activeEngine.adjustSpeedTo(currentSpeed);
            System.out.println("speed: " + currentSpeed);
        }
    }

    public int getSpeed() {
        return currentSpeed;
    }
}

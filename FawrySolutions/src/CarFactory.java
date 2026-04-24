public class CarFactory {
    public Car createGasCar() {
        return new Car(new GasolineEngine());
    }

    public Car createElectricCar() {
        return new Car(new ElectronicEngine());
    }

    public Car createHybridCar() {
        return new Car(new MixedHybridEngine());
    }

    public void replaceCarEngine(Car car, String type) {
        if (type.equals("gas")) {
            car.setEngine(new GasolineEngine());
        } else if (type.equals("electric")) {
            car.setEngine(new ElectronicEngine());
        } else if (type.equals("hybrid")) {
            car.setEngine(new MixedHybridEngine());
        }
    }
}

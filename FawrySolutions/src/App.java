public class App {
    public static void main(String[] args) {
        CarFactory factory = new CarFactory();

        System.out.println("testing gas car...");
        Car c1 = factory.createGasCar();
        c1.start();
        c1.accelerate();
        c1.brake();
        c1.stop();

        System.out.println("\ntesting electric car...");
        Car c2 = factory.createElectricCar();
        c2.start();
        c2.accelerate();
        c2.accelerate();
        c2.brake();
        c2.brake();
        c2.stop();

        System.out.println("\ntesting hybrid car...");
        Car c3 = factory.createHybridCar();
        c3.start();
        c3.accelerate(); 
        c3.accelerate(); 
        c3.accelerate(); 
        c3.accelerate(); 
        c3.brake();
        c3.brake();
        c3.brake();
        c3.brake();
        c3.stop();

        System.out.println("\ntesting engine replace...");
        factory.replaceCarEngine(c3, "gas");
        c3.start();
        c3.accelerate();
        c3.brake();
        c3.stop();
    }
}

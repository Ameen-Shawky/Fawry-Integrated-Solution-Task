public interface Engine {
    void start();
    void stop();
    void increase();
    void decrease();
    
    // Core interaction with the car
    void adjustSpeedTo(int targetSpeed);
    
    int getSpeed();
    boolean isRunning();
}

public abstract class BaseEngine implements Engine {
    protected int speed = 0;
    protected boolean running = false;

    @Override
    public void start() {
        this.running = true;
        this.speed = 0;
        System.out.println(getClass().getSimpleName() + " is now running.");
    }

    @Override
    public void stop() {
        this.running = false;
        this.speed = 0;
        System.out.println(getClass().getSimpleName() + " is turned off.");
    }

    @Override
    public void increase() {
        if (running) {
            speed++;
        }
    }

    @Override
    public void decrease() {
        if (running && speed > 0) {
            speed--;
        }
    }

    @Override
    public void adjustSpeedTo(int targetSpeed) {
        if (!running) {
            return;
        }

        // adjusting the speed to reach target
        if (speed < targetSpeed) {
            int gap = targetSpeed - speed;
            for (int i = 0; i < gap; i++) {
                increase();
            }
        } else if (speed > targetSpeed) {
            int gap = speed - targetSpeed;
            for (int i = 0; i < gap; i++) {
                decrease();
            }
        }
    }

    @Override
    public int getSpeed() {
        return speed;
    }

    @Override
    public boolean isRunning() {
        return running;
    }
}

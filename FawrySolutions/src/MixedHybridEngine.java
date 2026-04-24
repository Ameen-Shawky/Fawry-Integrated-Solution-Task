public class MixedHybridEngine implements Engine {
    GasolineEngine gas;
    ElectronicEngine elec;
    int spd;
    boolean on;

    public MixedHybridEngine() {
        gas = new GasolineEngine();
        elec = new ElectronicEngine();
    }

    @Override
    public void start() {
        on = true;
        spd = 0;
        elec.start(); // initial pull uses batter
    }

    @Override
    public void stop() {
        on = false;
        spd = 0;
        
        if (elec.isRunning()) {
            elec.stop();
        }
        if (gas.isRunning()) {
            gas.stop();
        }
    }

    @Override
    public void increase() {
        spd++;
    }

    @Override
    public void decrease() {
        if (spd > 0) {
            spd--;
        }
    }

    @Override
    public void adjustSpeedTo(int targetSpeed) {
        if (!on) {
            return;
        }

        if (targetSpeed < 50) {
            if (gas.isRunning()) {
                gas.stop();
            }
            if (!elec.isRunning()) {
                elec.start();
            }

            spd = elec.getSpeed();
            
            if (spd < targetSpeed) {
                int diff = targetSpeed - spd;
                for (int i=0; i < diff; i++) {
                    elec.increase();
                    increase();
                }
            } else if (spd > targetSpeed) {
                int diff = spd - targetSpeed;
                for (int i=0; i < diff; i++) {
                    elec.decrease();
                    decrease();
                }
            }
        } else {
            if (elec.isRunning()) {
                elec.stop();
            }
            if (!gas.isRunning()) {
                gas.start();
            }

            spd = gas.getSpeed();
            
            if (spd < targetSpeed) {
                int diff = targetSpeed - spd;
                for (int i=0; i < diff; i++) {
                    gas.increase();
                    increase();
                }
            } else if (spd > targetSpeed) {
                int diff = spd - targetSpeed;
                for (int i=0; i < diff; i++) {
                    gas.decrease();
                    decrease();
                }
            }
        }
    }

    @Override
    public int getSpeed() {
        return spd;
    }

    @Override
    public boolean isRunning() {
        return on;
    }
}

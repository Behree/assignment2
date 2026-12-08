import java.awt.*;

//Child 2
public class Saab95 extends Car implements TurboCapable {
    private boolean turboOn;

    public Saab95() {
        super(2, 125, 0, Color.red, "Saab95");
        turboOn = false;
    }

    @Override
    public void setTurbo(boolean enabled) {
        turboOn = enabled;
    }

    @Override
    protected double speedFactor() {
        double turbo = 1;
        if (turboOn) turbo = 1.3;
        return getEnginePower() * 0.01 * turbo;
    }
}


import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.List;

/**
 * The model: holds the cars and all the rules (moving, walls, commands).
 * It does not depend on the view or the controller.
 */

public class CarModel {
    private final List<Car> cars = new ArrayList<>();
    private final Map<Car, CarSpec> specs = new HashMap<>();
    private final DrivingBounds bounds;

    public enum Turn {LEFT, RIGHT}

    public CarModel(DrivingBounds bounds) {
        this.bounds = bounds;
    }

    public void addCar(Car car, CarSpec spec) {
        if (car == null || spec == null) {
            throw new IllegalArgumentException("car and spec must not be null");
        }
        cars.add(car);
        specs.put(car, spec);
    }

    public void step() {
        for (Car car : cars) {
            car.move();
            checkWall(car);
        }
    }

    public List<CarRenderState> renderStates() {
        List<CarRenderState> states = new ArrayList<>();
        for (Car car : cars) {
            states.add(new CarRenderState(car.getX(), car.getY(), car.getModelName()));
        }
        return states;
    }

    public void gasAll(double amount) {
        for (Car car : cars) {
            car.gas(amount);
        }
    }

    public void brakeAll(double amount) {
        for (Car car : cars) {
            car.brake(amount);
        }
    }

    public void startAll() {
        for (Car car : cars) {
            car.startEngine();
        }
    }

    public void stopAll() {
        for (Car car : cars) {
            car.stopEngine();
        }
    }

    public void turnAll(Turn direction) {
        for (Car car : cars) {
            if (direction == Turn.LEFT) {
                car.turnLeft();
            } else {
                car.turnRight();
            }
        }
    }

    public void setTurbo(boolean enabled) {
        for (Car car : cars) {
            if (car instanceof TurboCapable turboCar) {
                turboCar.setTurbo(enabled);
            }
        }
    }

    private void turnAround(Car car) {
        car.stopEngine();
        car.turnRight();
        car.turnRight();
        car.startEngine();
    }

    private void checkWall(Car car) {
        CarSpec spec = specs.get(car);
        double x = car.getX();
        double y = car.getY();
        if (car.getDirection() == 1 && x + spec.width() >= bounds.width()) {   //Moving right, its right edge touched the right wall.
            turnAround(car);
        }
        if (car.getDirection() == 3 && x <= 0) {   //Moving left, it reached the left wall at 0.
            turnAround(car);
        }
        if (car.getDirection() == 0 && y + spec.height() >= bounds.height()) {  //Moving down, its bottom edge touched the bottom wall.
            turnAround(car);
        }
        if (car.getDirection() == 2 && y <= 0) {           //Moving up, it reached the top wall at 0.
            turnAround(car);
        }
    }
}


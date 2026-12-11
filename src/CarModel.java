import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.List;

/**
 * The model: holds the cars and all the rules (moving, walls, commands).
 * It does not depend on the view or the controller.
 */

public class CarModel {
    private static final int MAX_CARS = 10;
    private final List<Car> cars = new ArrayList<>();
    private final Map<Car, CarSpec> specs = new HashMap<>();
    private final DrivingBounds bounds;
    // Stores observers (like CarView) that want updates when model state changes
    private final List<CarModelListener> listeners = new ArrayList<>();

    public enum Turn {LEFT, RIGHT}

    public CarModel(DrivingBounds bounds) {
        this.bounds = bounds;
    }

    public void addCar(Car car, CarSpec spec) {
        if (car == null || spec == null) {
            throw new IllegalArgumentException("car and spec must not be null");
        }

        if (cars.size() >= MAX_CARS) {
            return;
        }

        cars.add(car);
        specs.put(car, spec);
        // Notifies after adding a new car
        notifyListeners();
    }

    public void addCarAtStartingPosition(Car car, CarSpec spec) {
        if (cars.size() >= MAX_CARS) {
            return;
        }

        // Spread new cars across the starting area so their images are visible.
        double columnWidth = spec.width() + 10;
        int columns = Math.max(1, (int) ((bounds.width() + 10) / columnWidth));
        int index = cars.size();
        double x = index % columns * columnWidth;
        double y = Math.min(index / columns * (spec.height() + 10),
                Math.max(0, bounds.height() - spec.height()));
        car.setPosition(x, y);
        addCar(car, spec);
    }

    public void removeCar() {
        if (cars.isEmpty()) {
            return;
        }

        Car removedCar = cars.remove(cars.size() - 1);
        specs.remove(removedCar);
        notifyListeners();
    }
    // Registers a listener to be notified when model changes
    public void addListener(CarModelListener listener) {
        if (listener != null && !listeners.contains(listener)) {
            listeners.add(listener);
        }
    }
    // Removes previously registered listener
    public void removeListener(CarModelListener listener) {
        listeners.remove(listener);
    }
    // Helper method that alerts every registered listener when model state changes.
    private void notifyListeners() {
        for (CarModelListener listener: listeners) {
            listener.onModelChanged();
        }
    }

    public void step() {
        for (Car car : cars) {
            car.move();
            checkWall(car);
        }
        notifyListeners();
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
        // Notify after increasing speed on all cars.
        notifyListeners();
    }

    public void brakeAll(double amount) {
        for (Car car : cars) {
            car.brake(amount);
        }
        // Notify after braking all cars.
        notifyListeners();
    }

    public void startAll() {
        for (Car car : cars) {
            car.startEngine();
        }
        // Notify after starting all engines.
        notifyListeners();
    }

    public void stopAll() {
        for (Car car : cars) {
            car.stopEngine();
        }
        // Notify after stopping all engines
        notifyListeners();
    }

    public void turnAll(Turn direction) {
        for (Car car : cars) {
            if (direction == Turn.LEFT) {
                car.turnLeft();
            } else {
                car.turnRight();
            }
        }
        // Notify when turning all cars
        notifyListeners();
    }

    public void setTurbo(boolean enabled) {
        for (Car car : cars) {
            if (car instanceof TurboCapable turboCar) {
                turboCar.setTurbo(enabled);
            }
        }
        // Notify after updating turbo state
        notifyListeners();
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


/**
 * The controller: turns button clicks into commands for the model.
 */

public class CarController {
    private final CarModel model;
    private final CarFactory factory;

    public CarController(CarModel model, CarFactory factory) {
        this.model = model;
        this.factory = factory;
    }

    public void addCar() {
        Car car = factory.createRandomCar();
        model.addCarAtStartingPosition(car, factory.specFor(car));
    }

    public void removeCar() {
        model.removeCar();
    }

    public void gas(int pct) {
        model.gasAll(pct / 100.0);
    }

    public void brake(int pct) {
        model.brakeAll(pct / 100.0);
    }

    public void startAll() {
        model.startAll();
    }

    public void stopAll() {
        model.stopAll();
    }

    public void turnLeft() {
        model.turnAll(CarModel.Turn.LEFT);
    }

    public void turnRight() {
        model.turnAll(CarModel.Turn.RIGHT);
    }

    public void setTurbo(boolean enabled) {
        model.setTurbo(enabled);
    }
}

     

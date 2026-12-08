import java.util.Random;

public class CarFactory {
    private final Random random = new Random();

    public Car createVolvo240() {
        return new Volvo240();
    }
    public Car createSaab95() {
        return new Saab95();
    }

    public Car createRandomCar() {
        return random.nextBoolean() ? createVolvo240() : createSaab95();
    }
    public CarSpec specFor(Car car) {
        return new CarSpec(100, 60);
    }
}

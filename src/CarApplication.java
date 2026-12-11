import javax.swing.Timer;

/**
  The application: creates the parts, connects them and starts the timer.
 **/

public class CarApplication {
    public static void main(String[] args) {
        CarModel model = new CarModel(new DrivingBounds(800, 560));

        // Use CarFactory to create cars etc.
        CarFactory factory = new CarFactory();

        Car volvo = factory.createVolvo240();
        model.addCar(volvo, factory.specFor(volvo));

        Car saab = factory.createSaab95();
        saab.setPosition(0, 150);
        model.addCar(saab, factory.specFor(saab));

        // Set up controller, panel, view.
        CarController controller = new CarController(model, factory);
        DrawPanel drawPanel = new DrawPanel(model, 800, 560);
        CarView view = new CarView("CarSim 1.0", controller, drawPanel);

        // Register CarView as listener so model changes repaints directly
        model.addListener(view);

        Timer timer = new Timer(50, e -> {
            model.step();
        });
        timer.start();
    }
}

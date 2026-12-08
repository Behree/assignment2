import javax.swing.Timer;

/**
  The application: creates the parts, connects them and starts the timer.
 **/
void main() {
    CarModel model = new CarModel(new DrivingBounds(800, 560));

    Car volvo = new Volvo240();
    model.addCar(volvo, new CarSpec(100, 60));      // Volvo picture width, height

    Saab95 saab = new Saab95();
    saab.setPosition(0, 150);
    model.addCar(saab, new CarSpec(100, 60));       // Saab picture width, height

    CarController controller = new CarController(model);
    DrawPanel drawPanel = new DrawPanel(model, 800, 560);
    CarView view = new CarView("CarSim 1.0", controller, drawPanel);

    Timer timer = new Timer(50, e -> {
        model.step();
        view.refresh();
    });
    timer.start();
}
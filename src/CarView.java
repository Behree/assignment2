import javax.swing.*;
import java.awt.*;

/**
 * The view: shows the cars (through DrawPanel) and the buttons.
 * Each button calls one controller method. It has no game logic.
 */

public class CarView extends JFrame implements CarModelListener {
    public static final int X = 800;
    public static final int Y = 800;

    private final CarController controller;

    private final DrawPanel drawPanel;

    JPanel controlPanel = new JPanel();

    JPanel gasPanel = new JPanel();
    JSpinner gasSpinner;
    int gasAmount = 50;
    JLabel gasLabel = new JLabel("Amount of gas");

    JButton gasButton = new JButton("Gas");
    JButton brakeButton = new JButton("Brake");
    JButton leftButton = new JButton("← Turn left ←");
    JButton rightButton = new JButton("→ Turn right →");
    JButton addCarButton = new JButton("Add car");
    JButton removeCarButton = new JButton("Remove car");
    JButton turboOnButton = new JButton("Saab Turbo on");
    JButton turboOffButton = new JButton("Saab Turbo off");

    JButton startButton = new JButton("Start all cars");
    JButton stopButton = new JButton("Stop all cars");

    // Constructor
    public CarView(String framename, CarController controller, DrawPanel drawPanel) {
        this.controller = controller;
        this.drawPanel = drawPanel;
        initComponents(framename);
    }
    // Repaints the view when the model changes.
    @Override
    public void onModelChanged() {
        drawPanel.repaint();
    }



    // Sets everything in place and fits everything
    private void initComponents(String title) {
        this.setTitle(title);
        this.setPreferredSize(new Dimension(X, Y));
        this.setLayout(new FlowLayout(FlowLayout.LEFT, 0, 0));

        this.add(drawPanel);

        SpinnerModel spinnerModel =
                new SpinnerNumberModel(gasAmount, //initial value
                        0, //min
                        100, //max
                        1);//step
        gasSpinner = new JSpinner(spinnerModel);
        gasSpinner.addChangeListener(e -> {
            gasAmount = (int) ((JSpinner) e.getSource()).getValue();
        });

        gasPanel.setLayout(new BorderLayout());
        gasPanel.add(gasLabel, BorderLayout.PAGE_START);
        gasPanel.add(gasSpinner, BorderLayout.PAGE_END);

        this.add(gasPanel);

        controlPanel.setLayout(new GridLayout(2, 4));

        controlPanel.add(gasButton, 0);
        controlPanel.add(turboOnButton, 1);
        controlPanel.add(brakeButton, 2);
        controlPanel.add(turboOffButton, 3);
        controlPanel.add(leftButton, 4);
        controlPanel.add(rightButton, 5);
        controlPanel.add(addCarButton, 6);
        controlPanel.add(removeCarButton, 7);
        controlPanel.setPreferredSize(new Dimension((X / 2) + 4, 200));
        this.add(controlPanel);
        controlPanel.setBackground(Color.CYAN);


        startButton.setBackground(Color.blue);
        startButton.setForeground(Color.green);
        startButton.setPreferredSize(new Dimension(X / 5 - 15, 200));
        this.add(startButton);

        stopButton.setBackground(Color.red);
        stopButton.setForeground(Color.black);
        stopButton.setPreferredSize(new Dimension(X / 5 - 15, 200));
        this.add(stopButton);

        wireControls();

        // Make the panel layout more compact

        this.pack();

        // Get the screen resolution
        Dimension dim = Toolkit.getDefaultToolkit().getScreenSize();
        // Center the frame
        this.setLocation(dim.width / 2 - this.getSize().width / 2, dim.height / 2 - this.getSize().height / 2);
        // Make the frame visible
        this.setVisible(true);
        // Make sure the frame exits when "x" is pressed
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    private void wireControls() {
        gasButton.addActionListener(e -> {
            controller.gas(gasAmount);
        });

        brakeButton.addActionListener(e -> {
            controller.brake(gasAmount);
        });

        stopButton.addActionListener(e -> {
            controller.stopAll();
        });

        startButton.addActionListener(e -> {
            controller.startAll();
        });

        leftButton.addActionListener(e -> {
            controller.turnLeft();
        });

        rightButton.addActionListener(e -> {
            controller.turnRight();
        });

        turboOffButton.addActionListener(e -> {
            controller.setTurbo(false);
        });

        turboOnButton.addActionListener(e -> {
            controller.setTurbo(true);
        });

        addCarButton.addActionListener(e -> {
            controller.addCar();
        });

        removeCarButton.addActionListener(e -> {
            controller.removeCar();
        });
    }

}
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import javax.imageio.ImageIO;
import javax.swing.*;

/**
 * Draws the cars. It only reads render states from the model.
 */
public class DrawPanel extends JPanel {
    private final CarModel model;
    private final Map<String, BufferedImage> images = new HashMap<>();

    public DrawPanel(CarModel model, int width, int height) {
        this.model = model;
        this.setDoubleBuffered(true);
        this.setPreferredSize(new Dimension(width, height));
        this.setBackground(Color.green);
    }

    private BufferedImage imageFor(String key) {
        BufferedImage image = images.get(key);
        if (image == null) {
            image = loadImage(key);
            images.put(key, image);
        }
        return image;
    }

    private BufferedImage loadImage(String key) {
        try (InputStream in = DrawPanel.class.getResourceAsStream("pics/" + key + ".jpg")) {
            if (in == null) {
                throw new IllegalStateException("Missing picture: pics/" + key + ".jpg");
            }
            BufferedImage image = ImageIO.read(in);
            if (image == null) {
                throw new IllegalStateException("Not a picture: pics/" + key + ".jpg");
            }
            return image;
        } catch (IOException e) {
            throw new IllegalStateException("Could not read picture: " + key, e);
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (CarRenderState state : model.renderStates()) {
            BufferedImage image = imageFor(state.imageKey());
            g.drawImage(image, (int) state.x(), (int) state.y(), null);
        }
    }
}
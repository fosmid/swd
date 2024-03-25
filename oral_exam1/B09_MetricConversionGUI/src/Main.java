import javax.swing.*;
/**
 * Main driver class for implementing ConversionFrame class, which creates a UI for unit conversion.
 *
 * @author KJ Foster-Middleton
 */
public class Main {
    public static void main(String[] args) {

        ConversionFrame conversionFrame = new ConversionFrame();
        conversionFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        conversionFrame.setSize(1000, 300);
        conversionFrame.setVisible(true);
    }
}
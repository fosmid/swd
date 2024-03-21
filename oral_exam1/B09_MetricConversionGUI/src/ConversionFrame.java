import java.awt.*;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.HashMap;
import javax.swing.*;

public class ConversionFrame extends JFrame{
    private final GridBagLayout layout; // layout of this frame
    private final GridBagConstraints constraints; // layout's constraints

    public ConversionFrame(){

        super("Unit Conversion");
        layout = new GridBagLayout();

        setLayout(layout); // set frame layout
        constraints = new GridBagConstraints(); // instantiate constraints
        constraints.fill = GridBagConstraints.HORIZONTAL;

        constraints.weightx = 1;
        constraints.weighty = 1;


        final JTextField quantField1 = new JTextField("Enter quantity");
        //clear field if clicked
        quantField1.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent e){
                quantField1.setText("");
            }
        });
        addComponent(quantField1, 0,1,1,1);
        //TODO: adjust units
        String[] allUnits = {"Copper", "Aluminum", "Silver"};
        JComboBox<String> fromUnitComboBox = new JComboBox<String>(allUnits);
        constraints.insets = new Insets(0, 1, 1, 30);
        addComponent(fromUnitComboBox, 0, 2, 2, 1);


        JTextField quantField2 = new JTextField(" ");
        quantField2.setEditable(false);
        constraints.insets = new Insets(0, 30, 1, 1);
        addComponent(quantField2, 0, 4, 1, 1);

        JComboBox<String> toUnitComboBox = new JComboBox<String>();
        fromUnitComboBox.addItemListener(
                new ItemListener() {
                    @Override
                    public void itemStateChanged(ItemEvent e) {
                        String unit = fromUnitComboBox.getSelectedItem().toString();
                        JComboBox<String> toUnitComboBox = new JComboBox<String>(unitSelection.get(unit));

                    }
                });
        constraints.insets = new Insets(0, 30, 1, 1);
        addComponent(toUnitComboBox, 0, 4, 1, 1);


    }

    // method to set constraints on
    private void addComponent(Component component,
                              int row, int column, int width, int height)
    {
        constraints.gridx = column;
        constraints.gridy = row;
        constraints.gridwidth = width;
        constraints.gridheight = height;
        layout.setConstraints(component, constraints); // set constraints
        add(component); // add component
    }
    String[] volumeUnits = {"gallon", "liter", "milliliter", "centiliter", "kiloliter"};
    String[] lengthUnits = {"inch", "foot", "meter", "millimeter", "centimeter","kilometer", "mile"};
    String[] weightUnits = {"gram","centigram", "milligram","kilogram","ton","pound"};
    private HashMap<String, String[]> unitSelection = new HashMap<>() {{
        put("meter", lengthUnits);
        put("millimeter", lengthUnits);
        put("centimeter", lengthUnits);
        put("kilometer", lengthUnits);
        put("inch", lengthUnits);
        put("foot", lengthUnits);
        put("mile", lengthUnits);
        put("gram", weightUnits);
        put("centigram", weightUnits);
        put("milligram", weightUnits);
        put("kilogram", weightUnits);
        put("ton", weightUnits);
        put("pound", weightUnits);
        put("liter", volumeUnits);
        put("centiliter", volumeUnits);
        put("milliliter", volumeUnits);
        put("kiloliter", volumeUnits);
        put("gallon", volumeUnits);
    }};
}

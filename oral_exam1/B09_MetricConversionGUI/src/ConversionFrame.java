import java.awt.*;
import java.awt.event.*;
import java.util.Arrays;
import java.util.HashMap;
import javax.swing.*;

public class ConversionFrame extends JFrame{
    private final GridBagLayout layout; // layout of this frame
    private final GridBagConstraints constraints; // layout's constraints

    String[] allUnits = {"","gallon", "liter", "milliliter", "centiliter", "kiloliter",
            "inch", "foot", "meter", "millimeter", "centimeter","kilometer", "mile",
            "gram","centigram", "milligram","kilogram","ton","pound"};

    public ConversionFrame(){

        super("Unit Conversion");
        layout = new GridBagLayout();

        setLayout(layout); // set frame layout
        constraints = new GridBagConstraints(); // instantiate constraints
        constraints.fill = GridBagConstraints.HORIZONTAL;

        constraints.weightx = 2;
        constraints.weighty = 2;

        Arrays.sort(allUnits);

        final JTextField quantField1 = new JTextField("Enter quantity");
        //clear field if clicked
        quantField1.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent e){
                quantField1.setText("");
            }
        });
        constraints.insets = new Insets(0, 30, 1, 1);
        addComponent(quantField1, 0,1,1,2);

        JComboBox<String> fromUnitComboBox = new JComboBox<String>(allUnits);
        constraints.insets = new Insets(0, 1, 1, 30);
        addComponent(fromUnitComboBox, 0, 2, 1, 2);

        JButton swapButton = new JButton("⇄");
        constraints.insets = new Insets(0, 5, 1, 5);
        addComponent(swapButton, 0, 3, 1, 2);

        JTextField quantField2 = new JTextField("-");
        constraints.insets = new Insets(0, 30, 1, 1);
        addComponent(quantField2, 0, 4, 1, 2);

        JComboBox<String> toUnitComboBox = new JComboBox<String>();
        constraints.insets = new Insets(0, 1, 1, 30);
        addComponent(toUnitComboBox, 0, 5, 1, 2);

        //look for selection in the to unit box and wait for it to update
        fromUnitComboBox.addItemListener(new ItemListener() {
            @Override
            public void itemStateChanged(ItemEvent e) {
                if (fromUnitComboBox.getSelectedItem().toString() != null){
                    String unit = fromUnitComboBox.getSelectedItem().toString();
                    String[] selectedUnits = unitSelection.get(unit);

                    toUnitComboBox.setModel(new DefaultComboBoxModel(selectedUnits));
                }
            }
        });

        //see if switch button is pressed
        swapButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (toUnitComboBox.getItemCount() > 0 && fromUnitComboBox.getItemCount() > 0)
                {
                    Object toUnitItem = toUnitComboBox.getSelectedItem();
                    Object fromUnitItem = fromUnitComboBox.getSelectedItem();
                    if (toUnitItem != "" && fromUnitItem != "") {
                        fromUnitComboBox.setSelectedItem(toUnitItem);
                        toUnitComboBox.setSelectedItem(fromUnitItem);
                    }
                }

            }
        });






    }


    // method to set constraints on
    private void addComponent(Component component,
                              int row, int column, int width, int height)
    {
        component.setFont(new Font(component.getFont().toString(), Font.PLAIN,20));
        constraints.gridx = column;
        constraints.gridy = row;
        constraints.gridwidth = width;
        constraints.gridheight = height;
        layout.setConstraints(component, constraints); // set constraints
        add(component); // add component
    }
    String[] volumeUnits = {"","gallon", "liter", "milliliter", "centiliter", "kiloliter"};
    String[] lengthUnits = {"", "inch", "foot", "meter", "millimeter", "centimeter","kilometer", "mile"};
    String[] weightUnits = {"","gram","centigram", "milligram","kilogram","ton","pound"};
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

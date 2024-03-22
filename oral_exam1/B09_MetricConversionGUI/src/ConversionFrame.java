/**
 * TODO finish filling this out
 *
 * @author KJ Foster-Middleton
 */

import java.awt.*;
import java.awt.event.*;
import java.text.ParseException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Objects;
import javax.swing.*;
import javax.swing.text.MaskFormatter;

public class ConversionFrame extends JFrame{
    /**
     * TODO fill out
     */
    private final GridBagLayout layout; // layout of this frame
    /**
     * TODO fill out
     */
    private final GridBagConstraints constraints; // layout's constraints
    /**
     * String array of all possible units for FROM UNIT combobox populating.
     */
    String[] allUnits = {"","gallon", "liter", "milliliter", "centiliter", "kiloliter",
            "inch", "foot", "meter", "millimeter", "centimeter","kilometer", "mile",
            "gram","centigram", "milligram","kilogram","ton","pound"};

    /**
     * TODO fill out
     */
    public ConversionFrame(){

        super("Unit Conversion");
        layout = new GridBagLayout();

        setLayout(layout); // set frame layout
        constraints = new GridBagConstraints(); // instantiate constraints
        constraints.fill = GridBagConstraints.HORIZONTAL;

        constraints.weightx = 10;
        constraints.weighty = 2;

        Arrays.sort(allUnits);

        //Create and set FROM UNIT quantity field
        MaskFormatter mf;
        try {
            mf = new MaskFormatter( "***************" );
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
        mf.setValidCharacters(" .0123456789");
        final JFormattedTextField quantField1 = new JFormattedTextField(mf);
        //clear the text once clicked into
        quantField1.addMouseListener(new MouseAdapter(){

            @Override
            public void mouseClicked(MouseEvent e){
                quantField1.setText("");
            }
        });
        //TODO: entry validation
        constraints.insets = new Insets(0, 30, 1, 1);
        addComponent(quantField1, 1,1,1,2);

        //create and set FROM UNIT combo box selection (full unit list)
        JComboBox<String> fromUnitComboBox = new JComboBox<>(allUnits);
        constraints.insets = new Insets(0, 1, 1, 30);
        addComponent(fromUnitComboBox, 1, 2, 1, 2);

        //create and set button in between from and to units to swap between them
        JButton swapButton = new JButton("⇄");
        constraints.insets = new Insets(0, 5, 1, 5);
        addComponent(swapButton, 1, 3, 1, 2);

        //create and set TO UNIT text field that will auto update
        JTextField quantField2 = new JTextField("-");
        quantField2.setEditable(false);
        constraints.insets = new Insets(0, 30, 1, 1);
        addComponent(quantField2, 1, 4, 1, 2);

        //create and set TO UNIT combobox; will autopopulate based on selection in FROM UNIT combobox
        JComboBox<String> toUnitComboBox = new JComboBox<>();
        constraints.insets = new Insets(1, 1, 1, 30);
        addComponent(toUnitComboBox, 1, 5, 1, 2);

        //create and set convert button in between from and to units to swap between them
        JButton convertButton = new JButton("CONVERT");
        constraints.insets = new Insets(10, 5, 10, 5);
        addComponent(convertButton, 3, 3, 1, 2);

        //look for selection in the to unit box and wait for it to update

        fromUnitComboBox.addItemListener(new ItemListener() {
            /**
             * TODO FILL OUT
             * @param e the event to be processed
             */
            @Override
            public void itemStateChanged(ItemEvent e) {
                if (fromUnitComboBox.getSelectedItem().toString() != null &&
                        !Objects.equals(fromUnitComboBox.getSelectedItem().toString(), "")){
                    String unit = fromUnitComboBox.getSelectedItem().toString();
                    String[] selectedUnits = unitSelection.get(unit);

                    toUnitComboBox.setModel(new DefaultComboBoxModel(selectedUnits));
                }
            }
        });

        //see if switch button is pressed

        swapButton.addActionListener(new ActionListener() {
            /**
             * TODO FILL OUT
             * @param e the event to be processed
             */
            @Override
            public void actionPerformed(ActionEvent e) {
                //if they've both been initialized with a list that is not null
                if (toUnitComboBox.getItemCount() > 0 && fromUnitComboBox.getItemCount() > 0)
                {   //check the selected items
                    Object toUnitItem = toUnitComboBox.getSelectedItem();
                    Object fromUnitItem = fromUnitComboBox.getSelectedItem();
                    //if they're both not empty strings, switch em
                    if (toUnitItem != "" && fromUnitItem != "") {
                        fromUnitComboBox.setSelectedItem(toUnitItem);
                        toUnitComboBox.setSelectedItem(fromUnitItem);
                    }
                }
            }
        });


        convertButton.addActionListener(new ActionListener() {
            /**
             * TODO FILL OUT
             * @param e the event to be processed
             */
            @Override
            public void actionPerformed(ActionEvent e) {
                Object toUnitItem = toUnitComboBox.getSelectedItem();
                Object fromUnitItem = fromUnitComboBox.getSelectedItem();
                //if they're both not empty strings, switch em
                if (toUnitItem != "" && fromUnitItem != "") {
                    if(!Objects.equals(quantField1.getText(), "")&&
                            !Objects.equals(quantField1.getText(), null)){
                        //TODO: CALL CONVERSION CODE
                        quantField2.setText("success");
                    }
                }
            }
        });





    }


    /**
     * addComponent method modified from fig35_21-22. Provides concise way to
     * add any component of a specified size
     * @param component Swing component to be placed in JFrame
     * @param row Integer of grid row to be placed in
     * @param column Integer of grid column to be placed in
     * @param width Integer of component width
     * @param height Integer of component height
     */
    private void addComponent(Component component,
                              int row, int column, int width, int height)
    {
        component.setFont(new Font(component.getFont().toString(), Font.PLAIN,20));
        component.setMinimumSize(new Dimension(30, 20));
        constraints.gridx = column;
        constraints.gridy = row;
        constraints.gridwidth = width;
        constraints.gridheight = height;
        layout.setConstraints(component, constraints); // set constraints
        add(component); // add component
    }

    //possible string arrays for combobox populating, starts out blank
    /**
     * String array of all the volume units for combobox populating.
     */
    String[] volumeUnits = {"","gallon", "liter", "milliliter", "centiliter", "kiloliter"};
    /**
     * String array of all the length units for combobox populating.
     */
    String[] lengthUnits = {"", "inch", "foot", "meter", "millimeter", "centimeter","kilometer", "mile"};
    /**
     * String array of all the weight units for combobox populating.
     */
    String[] weightUnits = {"","gram","centigram", "milligram","kilogram","ton","pound"};
    /**
     * Hashmap for selecting appropriate StringArray to populate TO UNIT combobox
     * based on selection in FROM UNIT combobox
     */
    private final HashMap<String, String[]> unitSelection = new HashMap<>() {{
        put("meter", lengthUnits);put("millimeter", lengthUnits);put("centimeter", lengthUnits);
        put("kilometer", lengthUnits);put("inch", lengthUnits);put("foot", lengthUnits);
        put("mile", lengthUnits);put("gram", weightUnits);put("centigram", weightUnits);
        put("milligram", weightUnits);put("kilogram", weightUnits);put("ton", weightUnits);
        put("pound", weightUnits);put("liter", volumeUnits);put("centiliter", volumeUnits);
        put("milliliter", volumeUnits);put("kiloliter", volumeUnits);put("gallon", volumeUnits);
    }};
}

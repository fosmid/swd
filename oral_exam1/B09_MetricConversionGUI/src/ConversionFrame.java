/**
 * TODO finish filling this out
 *
 * @author KJ Foster-Middleton
 */

import java.awt.*;
import java.awt.event.*;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Objects;
import javax.management.InvalidAttributeValueException;
import javax.swing.*;
import javax.swing.text.*;

public class ConversionFrame extends JFrame{
    /**
     * Layout object of the JFrame
     */
    private final GridBagLayout layout; // layout of this frame
    /**
     * Constraints (minimum sizes, max sizes, location, etc) for the layout and components within the layout.
     */
    private final GridBagConstraints constraints; // layout's constraints
    /**
     * String array of all possible units for FROM UNIT combobox populating.
     */
    String[] allUnits = {"","gallon", "liter", "milliliter", "centiliter", "kiloliter",
            "inch", "foot", "meter", "millimeter", "centimeter","kilometer", "mile",
            "gram","centigram", "milligram","kilogram","ton","pound"};

    /**
     * ConversionFrame constructor. Calling this constructor creates an window for unit conversion,
     * comprised of two textfields (one editable, one not) and their respective comboboxes. The righthand
     * combobox autopopulates the list based on the selection in the lefthand combobox. In between the
     * textfield/combobox pairs is a button to swap units. Underneath that row is a a large "CONVERT"
     * button that initiates the actual conversion calculation.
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
        //only allow numbers of this format, gives it at least two decimal places but up to 10
        final JTextField quantField1 = createDocumentFilterTF();
        quantField1.setColumns(10);


        //TODO: entry validation
        constraints.insets = new Insets(0, 25, 1, 1);
        addComponent(quantField1, 1,1,1,3);

        //create and set FROM UNIT combo box selection (full unit list)
        JComboBox<String> fromUnitComboBox = new JComboBox<>(allUnits);
        constraints.insets = new Insets(0, 1, 1, 25);
        addComponent(fromUnitComboBox, 1, 2, 1, 3);

        //create and set button in between from and to units to swap between them
        JButton swapButton = new JButton("⇄");
        constraints.insets = new Insets(0, 5, 1, 5);
        addComponent(swapButton, 1, 3, 1, 2);

        //create and set TO UNIT text field that will auto update
        JTextField quantField2 = new JTextField("-");
        quantField2.setEditable(false);
        quantField2.setColumns(10);
        constraints.insets = new Insets(0, 25, 1, 1);
        addComponent(quantField2, 1, 4, 1, 3);

        //create and set TO UNIT combobox; will autopopulate based on selection in FROM UNIT combobox
        JComboBox<String> toUnitComboBox = new JComboBox<>();
        constraints.insets = new Insets(1, 1, 1, 30);
        addComponent(toUnitComboBox, 1, 5, 1, 3);

        //create and set convert button in between from and to units to swap between them
        JButton convertButton = new JButton("CONVERT");
        constraints.insets = new Insets(10, 5, 10, 5);
        addComponent(convertButton, 3, 3, 1, 2);

        //look for selection in the to unit box and wait for it to update

        toUnitComboBox.addItemListener(new ItemListener() {
            /**
             * TODO FILL OUT
             * @param e the event to be processed
             */
            @Override
            public void itemStateChanged(ItemEvent e) {
                quantField2.setText("-");
            }
        });
        fromUnitComboBox.addItemListener(new ItemListener() {
            /**
             * TODO FILL OUT
             * @param e the event to be processed
             */
            @Override
            public void itemStateChanged(ItemEvent e) {
                quantField2.setText("-");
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
                if (toUnitComboBox.getSelectedItem() != null && fromUnitComboBox.getSelectedItem() != null)
                {
                    String toUnitItem = toUnitComboBox.getSelectedItem().toString();
                    String fromUnitItem = fromUnitComboBox.getSelectedItem().toString();
                    //if they're both not empty strings, continue
                    if (toUnitItem != "" && fromUnitItem != "") {
                        if(!Objects.equals(quantField1.getText(), "")&&
                                !Objects.equals(quantField1.getText(), null)){
                            //CALL CONVERSION CODE
                            double quant2;
                            try {
                                quant2 = convertUnits(fromUnitItem, toUnitItem, quantField1.getText());
                            } catch (InvalidAttributeValueException ex) {
                                throw new RuntimeException(ex);
                            }

                            quantField2.setText(Double.toString(quant2));
                        }
                    }
                }
            }
        });


    }

    private double convertUnits(String fromUnitStr, String toUnitStr, String quantFromStr) throws InvalidAttributeValueException {
        double quantFrom = Double.parseDouble(quantFromStr);
        Unit toUnit = Unit.createUnit(toUnitStr);
        Unit fromUnit = Unit.createUnit(fromUnitStr);
        fromUnit.setQuantity(quantFrom);
        double quantTo = Conversion.convert(fromUnit, toUnit);
        return quantTo;
    }


        //clear the text once clicked into
        /*quantField1.addMouseListener(new MouseAdapter(){

            @Override
            public void mouseClicked(MouseEvent e){
                quantField1.setValue(null);
            }
        });*/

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
        if (component.getClass().toString() != "JFormattedTextField"){
            component.setFont(new Font(component.getFont().toString(), Font.PLAIN,18));
        }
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

    private JTextField createDocumentFilterTF(){

        JTextField field = new JTextField();
        AbstractDocument document = (AbstractDocument) field.getDocument();
        final int maxLength = 10;
        String regex = "^(([0-9]{0,6})+[.])?+[0-9]{0,6}$";
        document.setDocumentFilter(new DocumentFilter() {

            public void replace(FilterBypass fb, int offset, int length, String str, AttributeSet attributes)
                    throws BadLocationException {
                String text = fb.getDocument().getText(0, fb.getDocument().getLength());
                text += str;
                if ((fb.getDocument().getLength() + str.length() - length) <= maxLength
                        && text.matches(regex)) {
                    super.replace(fb, offset, length, str, attributes);
                }
            }

            public void insertString(FilterBypass fb, int offset, String str, AttributeSet attributes) throws BadLocationException {

                String text = fb.getDocument().getText(0,
                        fb.getDocument().getLength());
                text += str;
                if ((fb.getDocument().getLength() + str.length()) <= maxLength && text.matches(regex)) {
                    super.insertString(fb, offset, str, attributes);
                } else {
                    Toolkit.getDefaultToolkit().beep();
                }
            }
        });
        /*
        field.addMouseListener(new MouseAdapter(){
            @Override
            public void mouseClicked(MouseEvent e){
                field.setText("");
            }
        });*/
        return field;
    }
}

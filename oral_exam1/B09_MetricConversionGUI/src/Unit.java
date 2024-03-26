
import javax.management.InvalidAttributeValueException;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
/**
 * Unit is the main object class: it constructs appropriate subclass objects, validates possible user input for units
 * @author KJ Foster-Middleton
 */
public abstract class Unit {
    //OBJECT DESCRIPTION MEMBER VARS
    /**
     * Full unit name, in singular form. i.e. gram, foot, liter. Can only be set to those contained in private static
     * final objects metricLength, metricWeight, metricVol, impLength, impWeight, and impVol.
     */
    private String unitName;
    /**
     * Quantity of the unit. Allows decimals due to double type. Set to 1 to avoid errors in conversion.
     */
    private double quantity = 1;
    /**
     * Prefix of the unit. Only metric units will have prefixes.
     */
    private String prefix = null;
    /**
     * List stores valid prefixes. May be appended.
     */
    public static List<String> validPrefix = Arrays.asList("milli", "centi", "kilo");

    /**
     * Abstract method for implementation in subclasses; getting the appropriate conversion factor
     * for the units used.
     * @param fromUnitName String with the base unit converting FROM
     * @param toUnitName String with the base unit converting TO
     * @return double with conversion factor. Not implemented in this class.
     */
    abstract public double getFactor(String fromUnitName, String toUnitName);

    //CONSTRUCTORS

    /**
     * One parameter constructor; if userUnit is valid, sets the
     * unit name and sets quantity.
     *
     * @param userUnit String containing user-input unit name
     */
    public Unit(String userUnit) {
        unitName = userUnit;
    }

    /**
     * Two parameter constructor; if userUnit is valid, sets the
     * unit name and sets quantity.
     *
     * @param userUnit String containing user-input unit name
     * @param quant Double of user-input unit quantity.
     */
    public Unit(String userUnit, double quant) {
            unitName = userUnit;
            //pass to setter because it contains validation/manages doubles
            setQuantity(quant);
    }

    /**
     * Two parameter constructor; if userUnit is valid, sets the
     * unit name and sets prefix. Also sets unitAbbrev using
     * the prefix and unitName appended together as the key.
     *
     * @param userUnit String containing user-input unit name
     * @param prefix String of user-input prefix
     */
    public Unit(String userUnit, String prefix) {
        unitName = userUnit;
        setPrefix(prefix);
    }

    /**
     * Factory method for instantiating the correct Unit subclass based on the user-provided unit name.
     * Validates and normalizes/standardizes the unit name through a hashmap. Also extracts and
     * stores the prefix from the user-provided name. Based on the standardized unit name and prefix,
     * instantiates an object of appropriate Unit subclass and returns that object.
     * @param unitName String containing user-defined full unit name, including potential prefix
     * @return Unit object of a subclass type.
     * @throws InvalidAttributeValueException if unit cannot be created due to unparsable or invalid unitName
     */
    public static Unit createUnit(String unitName) throws InvalidAttributeValueException {
        String prefix = null;
        String baseUnit = unitName;
        //must be valid in this implementation;
        // String baseUnit = unitEntryMap.get(unitName);
        //if in the hashmap, see if it contains a prefix from the acceptable prefix hash
        for (String key : validPrefix) {
            //if it does, store the prefix and store the string after the base unit
            if (baseUnit.contains(key)) {
                prefix = key;
                int index = key.length();
                baseUnit = baseUnit.substring(index);
            }
        }
            switch (baseUnit) {
                case "meter", "inch", "foot", "mile" -> {
                    if (baseUnit.equals("meter") && prefix != null) {
                        return new LengthUnit(baseUnit, prefix);
                    } else return new LengthUnit(baseUnit);
                }
                case "gram", "pound", "ton" -> {
                    if (baseUnit.equals("gram") && prefix != null) {
                        return new WeightUnit(baseUnit, prefix);
                    } else return new WeightUnit(baseUnit);
                }
                case "liter", "gallon" -> {
                    if (baseUnit.equals("liter") && prefix != null) {
                        return new VolumeUnit(baseUnit, prefix);
                    } else return new VolumeUnit(baseUnit);
                }
                default -> throw new InvalidAttributeValueException("Object not constructed");
            }
    }


    /**
     * Getter method for private String object unitName.
     * @return String containing the name of the unit (i.e. foot, gram, gallon)
     */
    public String getUnitName()
    {
        return unitName;
    }

    /**
     * Sets the unit quantity to the double passed in.
     * @param quantity Double containing the amount or quantity of the unit.
     */
    public void setQuantity(double quantity)
    {
        Double quant = quantity;
        if (quant.toString().indexOf('E') != -1){
            DecimalFormat dfSci = new DecimalFormat("0.####E0#");
            dfSci.setMaximumFractionDigits(4);
            quantity = Double.parseDouble(dfSci.format(quant));
        }
        else{
            DecimalFormat df = new DecimalFormat("#.####");
            df.setMaximumFractionDigits(4);
            quantity = Double.parseDouble(df.format(quant));
        }
        this.quantity = quantity;
    }

    /**
     * Getter method for private double object quantity, either user provided or calculated.
     * @return Double containing the quantity of the unit.
     */
    public double getQuantity()
    {
        return quantity;
    }
    /**
     * Setter method for prefix options for units. If no prefix, is null.
     * @param prefix String containing a valid prefix for a unit
     */
    protected void setPrefix(String prefix)
    {
        this.prefix = prefix;
    }

    /**
     * Getter method for prefix options for units. If no prefix, is null.
     * @return String containing the value of the stored unit prefix.
     */
    public String getPrefix()
    {
        return prefix;
    }

}

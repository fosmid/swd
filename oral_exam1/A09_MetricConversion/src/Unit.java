/**
 * Unit is the main object class: it constructs appropriate subclass objects, validates possible user input for units
 * @author KJ Foster-Middleton
 */

import javax.management.InvalidAttributeValueException;
import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public abstract class Unit {
    //OBJECT DESCRIPTION MEMBER VARS
    /**
     * Full unit name, in singular form. i.e. gram, foot, liter. Can only be set to those contained in private static
     * final objects metricLength, metricWeight, metricVol, impLength, impWeight, and impVol.
     */
    private String unitName;
    /**
     * Unit abbreviation based on the name, i.e. g, ft, l. Can only be set to those contained in private static final
     * objects metricLenAbbrev, metricWeightAbbrev, metricVolAbbrev, impLenAbbrev, impWeightAbbrev, and impVolAbbrev.
     */
    private String unitAbbrev;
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
     * Hashmap containing all valid entry for units as keys, returning value of the units stores as names.
     */
    public static HashMap<String, String> unitEntryMap = new HashMap<>() {{
        put("inch", "inch");put("in", "inch");put("inches", "inch");
        put("feet", "foot");put("ft", "foot");put("foot", "foot");
        put("mile", "mile");put("miles", "mile");put("mi", "mile");
        put("m", "meter");put("meters", "meter");put("meter", "meter");
        put("km", "kilometer");put("kilometers", "kilometer");put("kilometer", "kilometer");
        put("cm", "centimeter");put("centimeters", "centimeter");put("centimeter", "centimeter");
        put("mm", "millimeter");put("millimeters", "millimeter");put("millimeter", "millimeter");
        put("lb", "pound");put("pounds", "pound");put("pound", "pound");
        put("milligrams", "milligram");put("milligram", "milligram");put("mg", "milligram");
        put("centigrams", "centigram");put("centigram", "centigram");put("cg", "centigram");
        put("gram", "gram");put("grams", "gram");put("g", "gram");
        put("gal", "gallon");put("gallons", "gallon");put("gallon", "gallon");
        put("kilogram", "kilogram");put("kg", "kilogram");put("kilograms", "kilogram");
        put("ton", "ton");put("tonne", "ton");put("t", "ton");
        put("liter", "liter");put("liters", "liter");put("l", "liter");
        put("milliliter", "milliliter");put("ml", "milliliter");put("milliliters", "milliliter");
        put("centiliters", "centiliter");put("cl", "centiliter");put("centiliter", "centiliter");
        put("kiloliter", "kiloliter");put("kiloliters", "kiloliter");put("kl", "kiloliter");
    }};
    /**
     * Hashmap storing all accepted units and their associated abbreviation.
     */
    public static HashMap<String, String> unitAbbrevMap = new HashMap<>() {{
        put("meter", "m");
        put("millimeter", "mm");
        put("centimeter", "cm");
        put("kilometer", "km");
        put("inch", "in");
        put("foot", "ft");
        put("mile", "mi");
        put("gram", "g");
        put("centigram", "cg");
        put("milligram", "mg");
        put("kilogram", "kg");
        put("ton", "t");
        put("pound", "lb");
        put("liter", "l");
        put("centiliter", "cl");
        put("milliliter", "ml");
        put("kiloliter", "kl");
        put("gallon", "gal");
    }};

    /**
     * Abstract method for implementation in subclasses; getting the appropriate conversion factor
     * for the units used.
     * @param fromUnitName
     * @param toUnitName
     * @return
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
        if (isValidUnit(userUnit)) {
            unitName = userUnit;
            //pass to setter because it contains validation/manages doubles
            setQuantity(quant);
        }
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
        if (isValidUnit(userUnit)) {
            unitName = userUnit;
            setPrefix(prefix);
            unitAbbrev = unitAbbrevMap.get(prefix+unitName);
        }
    }

    /**
     * Validates that the unit provided by user entry is a valid unit; unit is converted to lowercase,
     * and must be contained within the unit entry hashmap, which contains all valid entries as keys.
     *
     * @param unitName A string containing the user-provided unit name.
     * @return whether unit is valid and contained in the unitEntryMap.
     */
    public static boolean isValidUnit(String unitName) {
        unitName = unitName.toLowerCase(); //just in case there's funky capitalization
        //see if it exists in all the names and abbreviations
        //if it doesn't exist, say it's not valid
        if (!unitEntryMap.containsKey(unitName)) {
            return false;
        }

        //if it exists in hash, its valid
        else {
            return true;
        }
    }

    /**
     * Factory method for instantiating the correct Unit subclass based on the user-provided unit name.
     * Validates and normalizes/standardizes the unit name through a hashmap. Also xtracts and
     * stores the prefix from the user-provided name. Based on the standardized unit name and prefix,
     * instantiates an object of appropriate Unit subclass and returns that object.
     *
     * @return Unit object of a subclass type.
     */
    public static Unit createUnit(String unitName) throws InvalidAttributeValueException {
        String prefix = null;
        //check if the unit is valid and contained in hashmap
        if (isValidUnit(unitName)) {
            String baseUnit = unitEntryMap.get(unitName);
            //if in the hashmap, see if it contains a prefix from the acceptable prefix hash
            for (String key : validPrefix) {
                //if it does, store the prefix and store the string after the base unit
                if (baseUnit.contains(key)) {
                    prefix = key;
                    int index = key.length();
                    baseUnit = baseUnit.substring(index);
                }
            }
            if (baseUnit.equals("meter") || baseUnit.equals("inch") || baseUnit.equals("foot") || baseUnit.equals("mile")) {
                if (baseUnit.equals("meter") && prefix != null) {
                    return new LengthUnit(baseUnit, prefix);
                }
                else return new LengthUnit(baseUnit);
            }
            else if (baseUnit.equals("gram") || baseUnit.equals("pound") || baseUnit.equals("ton")) {
                if (baseUnit.equals("gram") && prefix != null) {
                    return new WeightUnit(baseUnit, prefix);
                } else return new WeightUnit(baseUnit);
            }
            else if (baseUnit.equals("liter") || baseUnit.equals("gallon")) {
                if (baseUnit.equals("liter") && prefix != null) {
                    return new VolumeUnit(baseUnit, prefix);
                } else return new VolumeUnit(baseUnit);
            }
            else throw new InvalidAttributeValueException("Object not constructed");
        }
     else throw new InvalidAttributeValueException("Object not constructed");
    }



    /**
     * Sets the name of the unit to the String passed in.
     * @param unitName String containing full, singular name of the unit.
     */
    protected void setUnitName(String unitName){
        this.unitName = unitName;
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
     * Getter method for private String object unitAbbrev.
     * @return String containing the unit name abbreviation (i.e. g, ft, cm)
     */
    public String getUnitAbbrev()
    {
        return unitAbbrev;
    }

    /**
     * Sets the unit quantity to the double passed in.
     * @param quantity Double containing the amount or quantity of the unit.
     */
    public void setQuantity(double quantity)
    {
        Double quant = quantity;
        //round quantity to 9 digits of precision
        if (quant.toString().indexOf('E') != -1){
            DecimalFormat dfSci = new DecimalFormat("0.######E0#");
            quantity = Double.parseDouble(dfSci.format(quant));
        }
        else{
            DecimalFormat df = new DecimalFormat("#.######");;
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
     * Getter method for prefix options for units. If no prefix, is null.
     * @return String containing the value of the stored unit prefix.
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

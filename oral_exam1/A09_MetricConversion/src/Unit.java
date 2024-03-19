/**
 * TODO
 * @author KJ Foster-Middleton
 */

import javax.management.InvalidAttributeValueException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class Unit {
    //OBJECT DESCRIPTION MEMBER VARS
    /**
     * Type of measurement unit belongs to. Can be length, weight, or volume. Weight, for simplicity, encompasses mass.
     */
    private String unitType;
    /**
     *  Full unit name, in singular form. i.e. gram, foot, liter. Can only be set to those contained in private static
     *  final objects metricLength, metricWeight, metricVol, impLength, impWeight, and impVol.
     */
    private String unitName;
    /**
     * Unit abbreviation based on the name, i.e. g, ft, l. Can only be set to those contained in private static final
     * objects metricLenAbbrev, metricWeightAbbrev, metricVolAbbrev, impLenAbbrev, impWeightAbbrev, and impVolAbbrev.
     */
    private String unitAbbrev;
    /**
     * Quantity of the unit. Allows decimals due to double type.
     */
    private double quantity = 0;
    /**
     * Prefix of the unit. Only metric units will have prefixes.
     */
    private String prefix = null;
    /**
     * List stores valid prefixes. May be appended.
     */
    public static List<String> validPrefix = Arrays.asList("milli", "centi", "kilo");
    /**
     * Hashmap stories the multiplying factor for prefix conversion to meters, for use in
     * unit conversion to base unit.
     */
    public static HashMap<String, Double> prefixToBase = new HashMap<String,Double>()
    {{ put("milli", 0.001); put("centi", 0.01); put("kilo",1000.0);}};
    /**
     * Hashmap containing all valid entry for units as keys, returning value of the units stores as names.
     */
    public static HashMap<String, String> unitEntryMap = new HashMap<>(){{
        put("inch", "inch"); put("in", "inch"); put("inches", "inch");
        put("feet", "foot"); put("ft", "foot"); put("foot", "foot");
        put("mile", "mile"); put("miles", "mile"); put("mi", "mile");
        put("m", "meter"); put("meters", "meter"); put("meter", "meter");
        put("km", "kilometer"); put("kilometers", "kilometer"); put("kilometer", "kilometer");
        put("cm", "centimeter"); put("centimeters", "centimeter"); put("centimeter", "centimeter");
        put("mm", "millimeter"); put("millimeters", "millimeter"); put("millimeter", "millimeter");
        put("lb", "pound"); put("pounds", "pound"); put("pound", "pound");
        put("milligrams", "milligram"); put("milligram", "milligram"); put("mg", "milligram");
        put("centigrams", "centigram"); put("centigram", "centigram"); put("cg", "centigram");
        put("gram", "gram"); put("grams", "gram"); put("g", "gram");
        put("kilogram", "kilogram"); put("kg", "kilogram"); put("kilograms", "kilogram");
        put("ton", "ton"); put("tonne", "ton"); put("t", "ton");
        put("liter", "liter"); put("liters", "liter"); put("l", "liter");
        put("milliliter", "milliliter"); put("ml", "milliliter"); put("milliliters", "milliliter");
        put("centiliters", "centiliter"); put("cl", "centiliter"); put("centiliter", "centiliter");
        put("kiloliter", "kiloliter"); put("kiloliters", "kiloliter"); put("kl", "kiloliter");
    }};
    /**
     * Hashmap storing all accepted units and their associated abbreviation.
     */
    public static HashMap<String,String> unitAbbrevMap = new HashMap<>() {{
        put("meter", "m");put("millimeter", "mm");put("centimeter", "cm");put("kilometer", "km");
        put("inch", "in");put("foot", "ft");put("mile", "mi");
        put("gram", "g"); put("centigram","cg");put("milligram","mg");put("kilogram","kg");put("ton", "t");
        put("pound", "lb");
        put("liter", "l");put("centiliter", "cl");put("milliliter", "ml");put("kiloliter", "kl");
        put("gallon", "gal");
    }};
    /**
     * TODO
     */
    public static HashMap<String,String> unitTypeMap = new HashMap<>() {{
        put("meter", "length");put("millimeter", "length");put("centimeter", "length");put("kilometer", "length");
        put("inch", "length");put("foot", "length");put("mile", "length");
        put("gram", "weight"); put("centigram","weight");put("milligram","weight");put("kilogram","weight");put("ton", "weight");
        put("pound", "weight");
        put("liter", "volume");put("centiliter", "volume");put("milliliter", "volume");put("kiloliter", "volume");
        put("gallon", "volume");
    }};

    //CONSTRUCTORS
    /**
     * TODO
     * @param userUnit
     */
    public Unit(String userUnit){
        unitName = userUnit;
    }
    /**
     * TODO
     * @param userUnit
     * @param quant
     */
    public Unit(String userUnit, double quant) {
        if (isValidUnit(userUnit)){
            unitName = userUnit;
            quantity = quant;
        }
    }

    /**
     * Validates that the unit provided by user entry is a valid unit; unit is converted to lowercase,
     * and must be contained within the unit entry hashmap, which contains all valid entries as keys.
     * @param unitName A string containing the user-provided unit name.
     * @return whether unit is valid and contained in the unitEntryMap.
     */
    public static boolean isValidUnit(String unitName)
    {
        unitName = unitName.toLowerCase(); //just in case there's funky capitalization
        //see if it exists in all the names and abbreviations
        //if it doesn't exist, say it's not valid
        if (!unitEntryMap.containsKey(unitName)){return false;}

        //if it exists in hash, its valid
        else{return true;}
    }

    /**
     * Factory method for instantiating the correct unit.
     * @return Unit object of a subclass type.
     */
    public static Unit createUnit(String unitName) throws InvalidAttributeValueException {
        String prefix = null;
        //check if the unit is valid and contained in hashmap
        if (isValidUnit(unitName)){
            String baseUnit = unitEntryMap.get(unitName);
            //if in the hashmap, see if it contains a prefix from the acceptable prefix hash
            for (String key : prefixToBase.keySet()){
                //if it does, store the prefix and store the string after the base unit
                if (baseUnit.contains(key)){
                    prefix = key;
                    int index = key.length();
                    baseUnit = unitName.substring(index);
                }
            }

            switch (baseUnit) {
                case "meter" -> {
                    if (prefix != null) {
                        return new LengthUnit(prefix);
                    } else return new LengthUnit();
                }
                case "gram" -> {
                    if (prefix != null) {
                        return new WeightUnit(prefix);
                    } else return new WeightUnit();
                }
                case "liter" -> {
                    if (prefix != null) {
                        return new VolumeUnit(prefix);
                    } else return new VolumeUnit();
                }
                case "inch" -> {
                    return new LengthUnit();
                }
                case "foot" -> {
                    return new LengthUnit();
                }
                case "mile" -> {
                    return new LengthUnit();
                }
                case "pound" -> {
                    return new WeightUnit();
                }
                case "gallon" -> {
                    return new VolumeUnit();
                }
                case "ton" -> {
                    return new WeightUnit();
                }
            }

        }
        throw new InvalidAttributeValueException("Invalid unit. Please provide a valid unit.");

    };
    /**
     * Sets the measurement type of the unit object to either weight, length, or volume.
     * @param unitCat String containing either "weight", "length", or "volume".
     */
    protected void setUnitType(String unitCat)
    {unitType = unitCat;}

    /**
     * Getter method for private String object unitType.
     * @return String containing the unit measurement type.
     */
    public String getUnitType()
    {
        return unitType;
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
     * Sets the abbreviation of the unit to the String passed in. In this implementation, previously validated.
     * @param unitAbbrev String containing the abbreviation of the unit.
     */
    protected void setUnitAbbrev(String unitAbbrev){
        this.unitAbbrev = unitAbbrev;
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
     * TODO
     */
    public void setPrefix(String prefix)
    {
        this.prefix = prefix;
    }

    /**
     * TODO
     * @return String containing the value of the stored unit prefix.
     */
    public String getPrefix()
    {
        return prefix;
    }

}

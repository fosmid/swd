import javax.management.InvalidAttributeValueException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;


public class Unit {
    //OBJECT DESCRIPTION MEMBER VARS
    /**
     * States whether or not unit is a metric unit. If false, it is an imperial unit.
     */
    private boolean isMetric = false;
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
     * Hashmap containing all valid entry for units as keys, returning value of the units stores as names.
     */
    public static HashMap<String, String> unitEntryMap = new HashMap<String, String>(){{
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
        put("milliliter", "milliliter"); put("ml", "milliliter"); put("milliliters", "milliiter");
        put("centiliters", "centiliter"); put("cl", "centiliter"); put("centiliter", "centiliter");
        put("kiloliter", "kiloliter"); put("kiloliters", "kiloliter"); put("kl", "kiloliter");
    }};

    public static HashMap<String,String> unitAbbrevMap = new HashMap<String, String>()
    {{
        put("meter", "m"); put("millimeter", "mm"); put("centimeter", "cm"); put("kilometer", "km");
        put("inch", "in"); put("foot", "ft"); put("mile", "mi");
        put("pound", "lb"); put("gallon","gal");
        put("liter", "l");
    }};
    //CONSTRUCTORS
    /**
     *
     * @param userUnit
     */
    public Unit(String userUnit){
        unitName = userUnit;
    }
    /**
     *
     * @param userUnit
     * @param quant
     */
    public Unit(String userUnit, double quant) {
        if (isvalidUnit(userUnit)){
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
    private boolean isvalidUnit(String unitName)
    {
        unitName = unitName.toLowerCase(); //just in case there's funky capitalization
        //see if it exists in all the names and abbreviations
        //if it doesn't exist, say it's not valid
        if (!unitEntryMap.containsKey(unitName)){return false;}

        //if it is alphabetical and exists in hash, its valid
        else{return true;}
    }

    /**
     * Factory method for instantiating the correct unit.
     * @return
     */
    public static Unit unitSelector(){

        return;
    }
    /**
     * Checks to see if string is composed of alphabetic characters.
     * @param str The string to be checked
     * @return true if character is all alphabetic, false if not
     */
    public static boolean isAlphabet(String str){
        int strLen = str.length();
        if (str == "" || str == null)
        {
            return false;
        }
        for (int i=0; i<strLen; i++) {
            if (Character.isLetter(str.charAt(i)) != true) {
                return false;
            }
        }
        return true;
    }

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
    protected void setQuantity(double quantity)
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
     *
     */
    protected void setMetricTrue(){
        isMetric = true;
    }

}

import javax.management.InvalidAttributeValueException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class unit {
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

    //CONSTRUCTORS
    /**
     *
     * @param userUnit
     */
    public unit(String userUnit) throws InvalidAttributeValueException {
        if (validUnit(userUnit))
        {
            setUnitDetails(userUnit);
        }
        else {
            throw new InvalidAttributeValueException("Invalid unit name");
        }
    }
    /**
     *
     * @param userUnit
     * @param quant
     */
    public unit(String userUnit, double quant) throws InvalidAttributeValueException {
        if (validUnit(userUnit)){
            setUnitDetails(userUnit);
        }
        else {
            throw new InvalidAttributeValueException("Invalid unit name");
        }

    }

    //unit type checking, storing abbreviations and unit types
    //metric units and abbreviations
    /**
     * Array list of strings containing the <strong>full, singular, names</strong> of <strong>metric length</strong> units.
     * Unit names and abbreviations are stored at the same index in the related strings.
     */
    private static final List<String> metricLength = Arrays.asList("millimeter", "centimeter", "meter", "kilometer");
    /**
     * Array list of strings containing the <strong>abbreviation</strong> of <strong>metric length</strong> units.
     * Unit names and abbreviations are stored at the same index in the related strings.
     */
    private static final List<String> metricLenAbbrev = Arrays.asList("mm", "cm", "m", "km");
    /**
     * Array list of strings containing the <strong>full, singular, names</strong> of <strong>metric weight</strong> units.
     * Unit names and abbreviations are stored at the same index in the related strings.
     */
    private static final List<String> metricWeight = Arrays.asList("milligram", "centigram", "gram", "kilogram", "ton");
    /**
     * Array list of strings containing the <strong>abbreviation</strong> of <strong>metric weight</strong> units.
     * Unit names and abbreviations are stored at the same index in the related strings.
     */
    private static final List<String> metricWeightAbbrev = Arrays.asList("mg", "cg", "g", "kg", "t");
    /**
     * Array list of strings containing the <strong>full, singular, names</strong> of <strong>metric volume</strong> units.
     * Unit names and abbreviations are stored at the same index in the related strings.
     */
    private static final List<String> metricVol = Arrays.asList("milliliter", "centiliter", "liter", "kiloliter");
    /**
     * Array list of strings containing the <strong>abbreviation</strong> of <strong>metric volume</strong> units.
     * Unit names and abbreviations are stored at the same index in the related strings.
     */
    private static final List<String> metricVolAbbrev = Arrays.asList("ml", "cl", "l", "kl");

    //imperial units and abbreviations
    /**
     * Array list of strings containing the <strong>full, singular, names</strong> of <strong>Imperial length</strong> units.
     * Unit names and abbreviations are stored at the same index in the related strings.
     */
    private static final List<String> impLength = Arrays.asList("inch", "foot", "mile");
    /**
     * Array list of strings containing the <strong>abbreviation</strong> of <strong>Imperial length</strong> units.
     * Unit names and abbreviations are stored at the same index in the related strings.
     */
    private static final List<String> impLenAbbrev = Arrays.asList("in", "ft", "mi");
    /**
     * Array list of strings containing the <strong>full, singular, names</strong> of <strong>Imperial weight</strong> units.
     * Unit names and abbreviations are stored at the same index in the related strings.
     */
    private static final List<String> impWeight = Arrays.asList("pound", "ounce");
    /**
     * Array list of strings containing the <strong>abbreviation</strong> of <strong>Imperial weight</strong> units.
     * Unit names and abbreviations are stored at the same index in the related strings.
     */
    private static final List<String> impWeightAbbrev = Arrays.asList("lb", "oz");
    /**
     * Array list of strings containing the <strong>full, singular, names</strong> of <strong>Imperial volume</strong> units.
     * Unit names and abbreviations are stored at the same index in the related strings.
     */
    private static final List<String> impVol = Arrays.asList("quart", "gallon");
    /**
     * Array list of strings containing the <strong>abbreviation</strong> of <strong>metric volume</strong> units.
     * Unit names and abbreviations are stored at the same index in the related strings.
     */
    private static final List<String> impVolAbbrev = Arrays.asList("qt", "gal");

    //  list of all allowed units, for validation
    /**
     * Array list of strings containing ALL allowed unit names and abbreviations.
     */
    private static final List<String> allAllowedUnits = Arrays.asList("qt", "gal", "quart", "gallon", "lb", "oz",
            "pound", "ounce", "in", "ft", "mi", "inch", "foot", "mile", "ml", "cl", "l", "kl", "milliliter",
            "centiliter", "liter", "kiloliter", "mg", "cg", "g", "kg", "t", "milligram", "centigram", "gram",
            "kilogram", "ton", "mm", "cm", "m", "km", "millimeter", "centimeter", "meter", "kilometer");

    /**
     * Validates that the unit provided by user entry is a valid unit; unit must be alphabetic (no numbers),
     * is converted to lowercase and singular form, and must be contained within one of the unit name or abbreviation
     * array lists.
     * @param unitName A string containing the user-provided unit name.
     * @return whether unit is valid and contained in final static lists containing unit name or abbrev.
     */
    private boolean validUnit(String unitName)
    {
        //if the unitName is not just alphabetic characters, say it's not a valid unit
        if (!isAlphabet(unitName))
        {return false;}
        //check to see if user pluralized unit
        if (unitName.charAt(unitName.length()-1) == 's'){
            //remove S because all my units are singular
            unitName = unitName.substring(0, unitName.length() - 1);
        }
        unitName = unitName.toLowerCase(); //just in case there's funky capitalization
        //see if it exists in all the names and abbreviations
        //if it doesn't exist, say it's not valid
        if (!allAllowedUnits.contains(unitName)){return false;}

        //if it is alphabetical and exists in list, its valid
        else{return true;}
    }

    /**
     * Sets the related details of the unit, including whether it is metric (boolean), the unit type, name, and abbreviation.
     * Calls setters for the unit type, name, and abbreviation.
     * @param unitName String containing the (validated) user-provided unit, either the name or abbreviation.
     */
    private void setUnitDetails(String unitName){
        if (metricLength.contains(unitName)||metricLenAbbrev.contains(unitName)) {
            isMetric = true;
            setUnitType("length");
            if (metricLength.contains(unitName)){
                int index = metricLength.indexOf(unitName);
                setUnitName(metricLength.get(index));
                setUnitAbbrev(metricLenAbbrev.get(index));
            }
            else if (metricLenAbbrev.contains(unitName)){
                int index = metricLenAbbrev.indexOf(unitName);
                setUnitName(metricLength.get(index));
                setUnitAbbrev(metricLenAbbrev.get(index));
            }
        }
        else if (metricWeight.contains(unitName)||metricWeightAbbrev.contains(unitName)) {
            isMetric = true;
            setUnitType("weight");
            if (metricWeight.contains(unitName)){
                int index = metricWeight.indexOf(unitName);
                setUnitName(metricWeight.get(index));
                setUnitAbbrev(metricWeightAbbrev.get(index));
            }
            else if (metricWeightAbbrev.contains(unitName)) {
                int index = metricWeightAbbrev.indexOf(unitName);
                setUnitName(metricWeight.get(index));
                setUnitAbbrev(metricWeightAbbrev.get(index));
            }
        }
        else if (metricVol.contains(unitName)||metricVolAbbrev.contains(unitName)) {
            isMetric = true;
            setUnitType("volume");
            if (metricVol.contains(unitName)){
                int index = metricVol.indexOf(unitName);
                setUnitName(metricVol.get(index));
                setUnitAbbrev(metricVolAbbrev.get(index));
            }
            else if (metricVolAbbrev.contains(unitName)) {
                int index = metricVolAbbrev.indexOf(unitName);
                setUnitName(metricVol.get(index));
                setUnitAbbrev(metricVolAbbrev.get(index));
            }
        }
        else if (impLength.contains(unitName)||impLenAbbrev.contains(unitName)) {
            setUnitType("length");
            if (impLength.contains(unitName)){
                int index = impLength.indexOf(unitName);
                setUnitName(impLength.get(index));
                setUnitAbbrev(impLenAbbrev.get(index));
            }
            else if (impLenAbbrev.contains(unitName)) {
                int index = impLenAbbrev.indexOf(unitName);
                setUnitName(impLength.get(index));
                setUnitAbbrev(impLenAbbrev.get(index));
            }
        }
        else if (impWeight.contains(unitName)||impWeightAbbrev.contains(unitName)) {
            setUnitType("weight");
            if (impWeight.contains(unitName)){
                int index = impWeight.indexOf(unitName);
                setUnitName(impWeight.get(index));
                setUnitAbbrev(impWeightAbbrev.get(index));
            }
            else if (impWeightAbbrev.contains(unitName)) {
                int index = impWeightAbbrev.indexOf(unitName);
                setUnitName(impWeight.get(index));
                setUnitAbbrev(impWeightAbbrev.get(index));
            }
        }
        else if (impVol.contains(unitName)||impVolAbbrev.contains(unitName)){
            setUnitType("volume");
            if (impVol.contains(unitName)){
                int index = impVol.indexOf(unitName);
                setUnitName(impVol.get(index));
                setUnitAbbrev(impVol.get(index));
            }
            else if (impVolAbbrev.contains(unitName)) {
                int index = impVolAbbrev.indexOf(unitName);
                setUnitName(impVol.get(index));
                setUnitAbbrev(impVolAbbrev.get(index));
            }
        }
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
    private void setUnitType(String unitCat)
    {unitType = unitCat;}

    /**
     * Getter method for private String object unitType.
     * @return String containing the unit measurement type.
     */
    private String getUnitType()
    {
        return unitType;
    }

    /**
     * Sets the name of the unit to the String passed in.
     * @param unitName String containing full, singular name of the unit.
     */
    private void setUnitName(String unitName){
        this.unitName = unitName;
    }

    /**
     * Getter method for private String object unitName.
     * @return String containing the name of the unit (i.e. foot, gram, gallon)
     */
    private String getUnitName()
    {
        return unitName;
    }
    /**
     * Sets the abbreviation of the unit to the String passed in. In this implementation, previously validated.
     * @param unitAbbrev String containing the abbreviation of the unit.
     */
    private void setUnitAbbrev(String unitAbbrev){
        this.unitAbbrev = unitAbbrev;
    }

    /**
     * Getter method for private String object unitAbbrev.
     * @return String containing the unit name abbreviation (i.e. g, ft, cm)
     */
    private String getUnitAbbrev()
    {
        return unitAbbrev;
    }

    /**
     * Sets the unit quantity to the double passed in.
     * @param quantity Double containing the amount or quantity of the unit.
     */
    private void setQuantity(double quantity)
    {
        this.quantity = quantity;
    }

    /**
     * Getter method for private double object quantity, either user provided or calculated.
     * @return Double containing the quantity of the unit.
     */
    private double getQuantity()
    {
        return quantity;
    }

}

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class unit {
   //constructors

    public unit(String userUnit)
    {

    }

   //object description variables
    /**
     *
     */
    private boolean isMetric = false;
    /**
     *
     */
    private String unitType;
    /**
     *
     */
    private String unitName;
    /**
     *
     */
    private String unitAbbrev;

    //unit type checking, storing abbreviations and unit types
    //metric units and abbreviations

    private static final List<String> metricLength = Arrays.asList("millimeter", "centimeter", "meter", "kilometer");
    private static final List<String> metricLenAbbrev = Arrays.asList("mm", "cm", "m", "km");
    private static final List<String> metricWeight = Arrays.asList("milligram", "centigram", "gram", "kilogram", "tonne");
    private static final List<String> metricWeightAbbrev = Arrays.asList("mg", "cg", "g", "kg", "t");
    private static final List<String> metricVol = Arrays.asList("milliliter", "centiliter", "liter", "kiloliter");
    private static final List<String> metricVolAbbrev = Arrays.asList("ml", "cl", "l", "kl");

    //imperial units and abbreviations
    private static final List<String> impLength = Arrays.asList("inch", "foot", "mile");
    private static final List<String> impLenAbbrev = Arrays.asList("in", "ft", "mi");
    private static final List<String> impWeight = Arrays.asList("pound", "ounce");
    private static final List<String> impWeightAbbrev = Arrays.asList("lb", "oz");
    private static final List<String> impVol = Arrays.asList("quart", "gallon");
    private static final List<String> impVolAbbrev = Arrays.asList("qt", "gal");

    //
    private boolean validateUnit(String unitName)
    {
        //if the unitName is not just alphabetic characters, say it's not a valid unit
        if (!isAlphabet(unitName))
        {return false;}

        unitName = unitName.toLowerCase(); //just in case there's funky stuff

        if (metricLength.contains(unitName)||metricLenAbbrev.contains(unitName)) {
            isMetric = true;
            if metricLength.contains(unitName){
                int index = metricLength.indexOf(unitName);

            }
            else if metricLenAbbrev.contains(unitName){
                int index = metricLenAbbrev.indexOf(unitName);

            }

        }
        else if (metricWeight.contains(unitName)||metricWeightAbbrev.contains(unitName))
        {
            isMetric = true;
        }
        else if (metricVol.contains(unitName)||metricVolAbbrev.contains(unitName))
        {
            isMetric = true;
        }
        else if (impLength.contains(unitName)||impLenAbbrev.contains(unitName))
        {

        }
        else if (impWeight.contains(unitName)||impWeightAbbrev.contains(unitName))
        {

        }
        else if (impVol.contains(unitName)||impVolAbbrev.contains(unitName))
        {

        }
    }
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
    private void setUnitType(String unitCat)
    {unitType = unitCat;}
    private void setUnitName(){

    }
    private boolean validateConversion(unit fromUnit, unit toUnit)
    {

    }


}

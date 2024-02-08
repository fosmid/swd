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

    //unit type checking, storing abbreviaitons and unit types
    //metric units and abbreviations

    private List<String> metricLength = {};
    private List<String> metricLenAbbrev = {};
    private List<String> metricWeight = {};
    private List<String> metricWeightAbbrev = {};
    private List<String> metricVol = {};
    private List<String> metricVolAbbrev = {};

    //imperial units and abbreviations
    private List<String> impLength = {};
    private List<String> impLenAbbrev = {};
    private List<String> impWeight = {};
    private List<String> impWeightAbbrev = {};
    private List<String> impVol = {};
    private List<String> impVolAbbrev = {};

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
    private void setUnitName()
    private boolean validateConversion(unit fromUnit, unit toUnit)
    {

    }


}

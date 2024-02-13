import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class Meter extends Unit{
    /**
     * String containing the prefix, cut from validated user entered unit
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
    public HashMap<String, Double> prefixToMeter = new HashMap<String,Double>()
    {{ put("milli", 0.001); put("centi", 0.01); put("kilo",1000.0);}};

    /**
     *Default Meter constructor. Sets unit name to meter, of type length, and confirms it is metric.
     * Sets abbreviation based on the unit name set.
     */
    public Meter(){
        super("meter");
        super.setMetricTrue();
        super.setUnitType("length");
        super.setUnitAbbrev(unitAbbrevMap.get(super.getUnitName()));
    }

    /**
     * Constructor taking parameter prefix. Sets the unit name to meter, of type length, and stores
     * Meter's prefix object. In this implementation, passed in after validation from factory method.
     * Sets abbreviation by concatenating the prefix and unit name together as key
     * and finding the value from the Unit class abbreviation hash map.
     * @param prefix the validated cut prefix from user entered unit
     */
    public Meter(String prefix){
        super("meter");
        super.setMetricTrue();
        super.setUnitType("length");
        this.prefix = prefix;
        super.setUnitAbbrev(unitAbbrevMap.get(prefix+super.getUnitName()));

    }
    /**
     * Constructor taking parameter prefix and quantity.
     * Sets the unit name to meter, of type length, and stores
     * Meter's prefix object. In the super constructor call, passes in the quantity for storing.
     * In this implementation, passed in after validation from factory method.
     * Sets abbreviation by concatenating the prefix and unit name together as key
     * and finding the value from the Unit class abbreviation hash map.
     * @param prefix the validated cut prefix from user entered unit
     */
    public Meter(String prefix, double quantity){
        super("meter", quantity);
        super.setMetricTrue();
        super.setUnitType("length");
        this.prefix = prefix;
        super.setUnitAbbrev(unitAbbrevMap.get(prefix+super.getUnitName()));
    }

    /**
     *
     * @param prefix String containing user passed in prefix from unit
     * @return boolean that is true if the prefix is valid, false if it is not
     */
    public static boolean isValidPrefix(String prefix){
        if (validPrefix.contains(prefix))
        { return true;}
        else return false;
    }
    public String getPrefix(){
        return prefix;
    }
    public void setPrefix(String prefix){
        this.prefix = prefix;
    }
}

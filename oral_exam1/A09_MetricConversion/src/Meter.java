/**
 * The public class Meter, which extends class Unit. Has member object prefix,
 * and a static final unit conversion factor map.
 * It hard codes the unit type (length), unit name (meter), and sets the unit
 * abbreviation based on unit name and prefix, if not null.
 * It has default, one, and two argument constructors, and setters/getters
 * for the prefix.
 *
 * @author KJ Foster-Middleton
 */

public class Meter extends Unit{
    /**
     * String containing the prefix, cut from validated user entered unit
     */
    private String prefix = null;

    /**
     *Default Meter constructor. Sets unit name to meter, of type length, and confirms it is metric.
     * Sets abbreviation based on the unit name set.
     */
    public Meter(){
        super("meter");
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
        super.setUnitType("length");
        this.prefix = prefix;
        super.setUnitAbbrev(unitAbbrevMap.get(prefix+super.getUnitName()));
    }

    /**
     * TODO
     * @return
     */
    public String getPrefix(){
        return prefix;
    }

    /**
     * TODO
     * @param prefix
     */
    public void setPrefix(String prefix){
        this.prefix = prefix;
    }
}

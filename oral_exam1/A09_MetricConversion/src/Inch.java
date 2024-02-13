/**
 * The public class Meter, which extends class Unit. Has member object prefix,
 * and a static final unit conversion factor map.
 * It hard codes the unit type (length), unit name (meter), and sets the unit
 * abbreviation based on unit name.
 * It has default, one, and two argument constructors, and setters/getters
 * for the prefix.
 *
 * @author KJ Foster-Middleton
 */

public class Inch extends Unit{
    public Inch(){
        super("inch");
        super.setUnitType("length");
        super.setUnitAbbrev(Unit.unitAbbrevMap.get("inch"));

    }
    public Inch(double quant){
        super("inch", quant);
        super.setUnitType("length");
        super.setUnitAbbrev(Unit.unitAbbrevMap.get(super.getUnitName()));

    }

    //TODO unit conversion factors
}

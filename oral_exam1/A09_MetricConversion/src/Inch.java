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

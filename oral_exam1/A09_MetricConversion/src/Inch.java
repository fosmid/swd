public class Inch extends Unit{
    public Inch(){
        super("inch");
        super.setUnitType("length");
        super.setUnitAbbrev(Unit.unitNameMap.get("inch"));

    }

    public Inch(double quant){
        super("inch", quant);
        super.setUnitType("length");
        super.setUnitAbbrev(Unit.unitNameMap.get("inch"));

    }
}

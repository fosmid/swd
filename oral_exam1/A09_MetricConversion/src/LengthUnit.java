public class LengthUnit extends Unit{
    LengthUnit(String unitName){
        super(unitName);

    }
    LengthUnit(String unitName, String prefix){
        super(unitName);
        super.setUnitAbbrev(prefix);
    }

    LengthUnit(String unitName, double quant){
        super(unitName,quant);
    }

    LengthUnit(String unitName, String prefix, double quant){
        super(unitName,quant);
        super.setUnitAbbrev(prefix);

    }
}

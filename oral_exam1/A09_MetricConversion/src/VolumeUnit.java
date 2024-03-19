public class VolumeUnit extends Unit{

    VolumeUnit(String unitName){
        super(unitName);

    }
    VolumeUnit(String unitName, String prefix){
        super(unitName);
        super.setUnitAbbrev(prefix);
    }

    VolumeUnit(String unitName, double quant){
        super(unitName,quant);
    }

    VolumeUnit(String unitName, String prefix, double quant){
        super(unitName,quant);
        super.setUnitAbbrev(prefix);

    }


}

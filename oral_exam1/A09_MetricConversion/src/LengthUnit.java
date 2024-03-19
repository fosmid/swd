import java.util.HashMap;
import java.util.Map;

public class LengthUnit extends Unit {
    LengthUnit(String unitName) {
        super(unitName);

    }

    LengthUnit(String unitName, String prefix) {
        super(unitName);
        super.setUnitAbbrev(prefix);
    }

    LengthUnit(String unitName, double quant) {
        super(unitName, quant);
    }

    LengthUnit(String unitName, String prefix, double quant) {
        super(unitName, quant);
        super.setUnitAbbrev(prefix);

    }

    //CONVERSION FACTORS
    public static Map<String, Double> meterTo = new HashMap<>() {{
        meterTo.put("meter", 1.0);
        meterTo.put("inch", 39.37008);
        meterTo.put("foot", 3.28084);
        meterTo.put("mile", 0.0006213712);
    }};
    public static Map<String, Double> inchTo = new HashMap<>() {{
            inchTo.put("meter", 0.0254);
            inchTo.put("inch", 1.0);
            inchTo.put("foot", 0.08333);
            inchTo.put("mile", 0.0000157828);
        }};
        public static Map<String, Double> footTo = new HashMap<>() {{
            footTo.put("meter", 0.3048);
            footTo.put("inch", 12.0);
            footTo.put("foot", 1.0);
            footTo.put("mile", 0.000189394);
        }};
        public static Map<String, Double> mileTo = new HashMap<>() {{
            mileTo.put("meter", 1609.344);
            mileTo.put("inch", 63360.0);
            mileTo.put("foot", 5280.0);
            mileTo.put("mile", 1.0);
        }};

        public static Map<String, Map<String, Double>> conversion = new HashMap<>() {{
            conversion.put("meter", meterTo);
            conversion.put("inch", inchTo);
            conversion.put("foot", footTo);
            conversion.put("mile", mileTo);
        }};
    @Override
    public double getFactor(String fromUnitName, String toUnitName){
        return conversion.get(fromUnitName).get(toUnitName);
    };
}


import java.util.Objects;

public class Conversion {
    private Unit fromUnit;
    private Unit toUnit;
    public Conversion(Unit fromUnit, Unit toUnit) throws ConversionException{
        if (Objects.equals(fromUnit.getUnitType(), toUnit.getUnitType()))
        {
            throw new ConversionException("Unable to convert. Check unit types.");
        }
        else
        {
            this.fromUnit = fromUnit;
            this.toUnit = toUnit;
        }

    }








}

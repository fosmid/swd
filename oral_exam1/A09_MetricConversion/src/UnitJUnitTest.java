import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import javax.management.InvalidAttributeValueException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class UnitJUnitTest {

    //Test factory constructor method
    //invalid unit names
    @ParameterizedTest(name="run #{index} with [{arguments}]")
    @CsvSource({"ounces", "oz", "ksdfkl", "8980", "lightyear"})
    void invalidConstructor(String unitName){
        Assertions.assertThrows(InvalidAttributeValueException.class, () -> Unit.createUnit(unitName));
    }

    // valid unitnames; tests createUnit, and by extension setPrefix (called in superclass constructor),
    // isValidUnit, and validPrefix
    @Test
    void validConstructor() throws InvalidAttributeValueException {
        Unit unit1 = Unit.createUnit("milligrams");
        Unit unit2 = Unit.createUnit("kilometers");
        Unit unit3 = Unit.createUnit("lb");
        Unit unit4 = Unit.createUnit("gallon");

        assertEquals(unit1.getUnitName(), "gram");
        assertEquals(unit1.getPrefix(), "milli");
        assertEquals(unit1.getClass().toString(), "class WeightUnit");

        assertEquals(unit2.getUnitName(), "meter");
        assertEquals(unit2.getPrefix(), "kilo");
        assertEquals(unit2.getClass().toString(), "class LengthUnit");

        assertEquals(unit3.getUnitName(), "pound");
        assertNull(unit3.getPrefix());
        assertEquals(unit3.getClass().toString(), "class WeightUnit");

        assertEquals(unit4.getUnitName(), "gallon");
        assertNull(unit4.getPrefix());
        assertEquals(unit4.getClass().toString(), "class VolumeUnit");
    }
    //test setQuantity
    @ParameterizedTest(name="run #{index} with [{arguments}]")
    @CsvSource({"1, 1.0", "1001, 1001.0", "23.33333333, 23.333333", "1609342.3907987, 1609342.390799", "11.3562, 11.3562",
            "43.1, 43.1", "0.00000001, 1.0E-8", "0.000653000012, 0.000653", "9854.60, 9854.6", "36.10100000001, 36.101",
            "0.1823, 0.1823", "8.9113456E9, 8.911346E9", "890456758832, 8.904568E11", "0,0.0"})
    void setValidQuantity(double quantity, double actual) throws InvalidAttributeValueException {
        Unit unit = Unit.createUnit("meter");
        unit.setQuantity(quantity);
        assertEquals(unit.getQuantity(), actual);
    }
    /*/test setQuantity
    @ParameterizedTest(name="run #{index} with [{arguments}]")
    @CsvSource({"jdfkj"})
    void setInvalidQuantity(String invalidQuantity) throws InvalidAttributeValueException {
        Unit unit = Unit.createUnit("meter");
        unit.setQuantity(invalidQuantity);
        Assertions.assertThrows(InvalidAttributeValueException.class, () -> Unit.createUnit(unitName));
    }*/

    //CONVERSION TESTING
    @ParameterizedTest(name="run #{index} with [{arguments}]")
    @CsvSource({"foot, foot, 1, 1.0", "kilometer, meter, 1, 1000.0", "liters, milliliters, 23.3333, 23333.3",
    "mile, kilometers, 999999, 1609342.3907", "gallon, liters, 3, 11.3562", "liter, gal, 43, 11.3594",
            "foot, millimeter, 823.5, 251002.8", "mile, m, 27, 43452.288", "pound, kg, 9854.6, 4469.9717",
            "kg, pound, 36.101, 79.5891", "centiliter, gallon, 69, 0.1823", "cm, foot, 2000, 65.6168",
            "kilometer, mile, 6.832, 4.2452", "ton, centigram, 98.23, 8.9113E9"})
    void validConversion(String unitFrom, String unitTo, double quantityFrom, double actual) throws InvalidAttributeValueException {
        Unit fromUnit = Unit.createUnit(unitFrom);
        fromUnit.setQuantity(quantityFrom);
        Unit toUnit = Unit.createUnit(unitTo);

        double result = Conversion.convert(fromUnit,toUnit);
        assertEquals(result, actual);
    }

    //when a unit conversion is invalid, conversion returns -1
    @ParameterizedTest(name="run #{index} with [{arguments}]")
    @CsvSource({"foot, kiloliter, -1", "kilometer, gallon, -1", "gram, inch, -1"})
    void invalidConversion(String unitFrom, String unitTo, double actual) throws InvalidAttributeValueException {
        Unit fromUnit = Unit.createUnit(unitFrom);
        Unit toUnit = Unit.createUnit(unitTo);

        double result = Conversion.convert(fromUnit,toUnit);
        assertEquals(result, actual);
    }


}

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class MorseJUnit {
    //Test factory constructor method
    //invalid strings
    @ParameterizedTest(name = "run #{index} with [{arguments}]")
    @CsvSource({"anti?!, Error: please enter a valid phrase", "?!#, Error: please enter a valid phrase", "*/2, Error: please enter a valid phrase"})
    void invalidEnglish(String invalidString, String error) {
        assertEquals(Morse.encode(invalidString), error);
    }

    @ParameterizedTest(name = "run #{index} with [{arguments}]")
    @CsvSource({"------------------, Error: please enter a valid Morse phrase. Separate letters by one space and words by three spaces.",
            ".........., Error: please enter a valid Morse phrase. Separate letters by one space and words by three spaces.",
            "-- .-- ...   ---- ..- -----, Error: please enter a valid Morse phrase. Separate letters by one space and words by three spaces.",
            ".-.-.-.--.-.-.-.-.-.-.-.--., Error: please enter a valid Morse phrase. Separate letters by one space and words by three spaces."})
    void invalidMorse(String invalidString, String error) {
        assertEquals(Morse.encode(invalidString), error);
    }
    //this phrase tests every letter in the alphabet
    @ParameterizedTest(name = "run #{index} with [{arguments}]")
    @CsvSource({"sphinx of black quartz judge my vow, " +
            "... .--. .... .. -. -..-   --- ..-.   -... .-.. .- -.-. -.-   --.- ..- .- .-. - --..   .--- ..- -.. --. .   -- -.--   ...- --- .--"})
    void morseEncoding(String alphaString, String morseString) {
        assertEquals(Morse.encode(alphaString), morseString);
    }

    @ParameterizedTest(name = "run #{index} with [{arguments}]")
    @CsvSource({"... .--. .... .. -. -..-   --- ..-.   -... .-.. .- -.-. -.-   --.- ..- .- .-. - --..   .--- ..- -.. --. .   -- -.--   ...- --- .--, "
            + "sphinx of black quartz judge my vow"})
    void engEncoding(String morseString, String engString) {
        assertEquals(Morse.encode(morseString), engString);
    }

    @ParameterizedTest(name = "run #{index} with [{arguments}]")
    @CsvSource({"012 3456 789"
            + ", ----- .---- ..---   ...-- ....- ..... -....   --... ---.. ----."})
    void numEncoding(String numString, String morseString) {
        assertEquals(Morse.encode(numString), morseString);
    }

    @ParameterizedTest(name = "run #{index} with [{arguments}]")
    @CsvSource({"----- .---- ..---   ...-- ....- ..... -....   --... ---.. ----."
    + ", 012 3456 789"})
    void numDecoding(String morseString, String numString) {
        assertEquals(Morse.encode(morseString), numString);
    }




}


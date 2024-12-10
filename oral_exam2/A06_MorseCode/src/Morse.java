import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Morse is a class of exclusively static methods for Morse-English interconversion and validation
 *
 * @author fostermiddleton
 */
public class Morse{

    static Pattern special = Pattern.compile ("[!@#$%&*()_+=|<>?{}\\[\\]~]");

    public static String encode(String str) {
        StringBuilder encodedString = new StringBuilder("");
        Matcher hasSpecial = special.matcher(str);
        if (str.isEmpty() || hasSpecial.find()) {
            return "Error: please enter a valid phrase";
        } else if (isalphanum(str)) {
            String[] word_array = str.split(" ");
            for (int i = 0; i < word_array.length; i++) {
                for (int j = 0; j < word_array[i].length(); j++) {
                    String charTrans = morseConversion.get(String.valueOf(word_array[i].charAt(j)).toLowerCase());
                    encodedString.append(charTrans);
                    encodedString.append(" ");
                }
                if (i != word_array.length-1){
                    encodedString.append("  ");
                }
            }
            encodedString.deleteCharAt(encodedString.length()-1); //remove trailing space
            return encodedString.toString();
        } else {
            //it's morse
            //Split all morse into words

                String[] words_split = str.split(" {3}");
                for (int i = 0; i < words_split.length; i++) {
                    //split words into characters
                    String[] char_in_word = words_split[i].split(" ");
                    for (int j = 0; j < char_in_word.length; j++) {
                        if (morseConversion.values().contains(char_in_word[j])){

                            for(Map.Entry<String, String> entry : morseConversion.entrySet()) {
                                if (Objects.equals(entry.getValue(), char_in_word[j])){
                                    encodedString.append(entry.getKey());
                                }
                            }
                        }
                        else return "Error: please enter a valid Morse phrase";


                    }
                    encodedString.append(" ");
                }
                encodedString.deleteCharAt(encodedString.length()-1); //remove trailing space
                return encodedString.toString();
        }
    }

    public static HashMap<String, String> morseConversion = new HashMap<>() {{
        put("a", ".-");
        put("b", "-...");
        put("c", "-.-.");
        put("d", "-..");
        put("e", ".");
        put("f", "..-.");
        put("g", "--.");
        put("h", "....");
        put("i", "..");
        put("j", ".---");
        put("k", "-.-");
        put("l", ".-..");
        put("m", "--");
        put("n", "-.");
        put("o", "---");
        put("p", ".--.");
        put("q", "--.-");
        put("r", ".-.");
        put("s", "...");
        put("t", "-");
        put("u", "..-");
        put("v", "...-");
        put("w", ".--");
        put("x", "-..-");
        put("y", "-.--");
        put("z", "--..");
        put("1", ".----");
        put("2", "..---");
        put("3", "...--");
        put("4", "....-");
        put("5", ".....");
        put("6", "-....");
        put("7", "--...");
        put("8", "---..");
        put("9", "----.");
        put("0", "-----");
    }};

    public static <K, V> K getKeyByValue(HashMap<K, V> map, V value) {
        for (HashMap.Entry<K, V> entry : map.entrySet()) {
            if (Objects.equals(value, entry.getValue())) {
                return entry.getKey();
            }
        }
        return null;
    }

    /**
     * Checks to see if string is composed of alphanumeric characters.
     * @param str The string to be checked
     * @return true if character is all alphanumeric, false if not
     */
    public static boolean isalphanum(String str){
        int strLen = str.length();
        if (str == "" || str == null)
        {
            return false;
        }
        for (int i=0; i<strLen; i++) {
            if (!Character.isLetter(str.charAt(i)) && !Character.isDigit(str.charAt(i)) && !Character.isWhitespace(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}

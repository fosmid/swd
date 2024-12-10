import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class Morse{

    public static String encode(String str) {
        StringBuilder encodedString = new StringBuilder("");
        if (str.isEmpty() || !isalphanum(str)) {
            return "Error: please enter a valid phrase";
        } else if (isalphanum(str)) {
            String[] word_array = str.split(" ");
            for (int i = 0; i < word_array.length; i++) {
                for (int j = 0; j < word_array[i].length(); j++) {
                    String charTrans = morseConversion.get(String.valueOf(word_array[i].charAt(j)).toLowerCase());
                    encodedString.append(charTrans);
                    encodedString.append(" ");
                }
                encodedString.append("   ");
            }
            return encodedString.toString();
        } else {
            //it's morse
            //Split all morse into words
                System.out.println("made it to morse");
                String[] words_split = str.split(" {3}");
                for (int i = 0; i < words_split.length; i++) {
                    //split words into characters
                    String[] char_in_word = words_split[i].split(" ");
                    for (int j = 0; j < char_in_word.length; j++) {
                        System.out.println(char_in_word[j]);
                        for(Map.Entry<String, String> entry : morseConversion.entrySet()) {
                            if (Objects.equals(entry.getValue(), char_in_word[j])){
                                encodedString.append(entry.getKey());
                            }
                        }
                    }
                    encodedString.append(" ");
                }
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

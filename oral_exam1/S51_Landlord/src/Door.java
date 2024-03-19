/**
 * The public Door class represents an interior or exterior door,
 * with a color private member. It has default and one argument constructors
 * and three public methods.
 *
 * @author KJ Foster-Middleton
 */
public class Door {
    /**
     * The color of the door. May include transparent for glass.
     */
    private String color;

    /**
     * Default constructor. Calls the setter method to set
     * the color to brown.
     *
     */
    public Door()
    {
        setColor("brown");
    }

    /**
     * One argument constructor. Calls the setter method for
     * the color to passed in color.
     * @param color A string with the color of the door.
     *              May also be transparent.
     */
    public Door(String color)
    {
        setColor(color);
    }

    /**
     * Checks to see if string is composed of
     * alphabetic characters.
     * @param str The string to be checked
     * @return true if character is all alphabetic, false if not
     */
    public static boolean isAlphabet(String str){
        int strLen = str.length();
        if (str == "" || str == null)
        {
            return false;
        }
        for (int i=0; i<strLen; i++) {
            if (Character.isLetter(str.charAt(i)) != true) {
                return false;
            }
        }
        return true;
    }

    /**
     * Sets the door color. Validates that string is all
     * alphabetic characters (no numbers or symbols).
     * If so, converts to lowercase and sets member var.
     * Else, sets to default brown.
     * @param chosenColor A string with the color
     *                    selected by user for the door.
     */
    public void setColor(String chosenColor)
    {
        if (!isAlphabet(chosenColor))
        {
            color = "brown";
        }
        else {
            color = chosenColor.toLowerCase();
        }
    }

    /**
     * Getter method that returns the value of the private
     * member variable 'color'.
     * @return color a string storing the door color name.
     */
    public String getColor()
    {
        return color;
    }
    /**
     * Overrides toString method to produce statement from the door
     * about its color.
     * @return a string stating door color in first person.
     */
    public String toString()
    {
        return ("This door is " + getColor() + ".");
    }
}

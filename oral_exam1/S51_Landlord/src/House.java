/**
 * The public House class represents a basic house,
 * with private members for the total area and a front door.
 * It has default, one, and two argument constructors, and
 * three public methods.
 *
 * @author KJ Foster-Middleton
 */
public class House {
    /**
     * Door object representing the front door. Has a color.
     */
    protected Door houseDoor;
    /**
     * The total area of the house in square feet.
     */
    protected int area;
    /**
     * Person who lives in the house.
     */
    protected Person resident;
    /**
     * Default constructor, calls default constructor for
     * houseDoor (brown color), and sets house area to a default
     * value of 1500 sq ft.
     */
    public House()
    {   this.resident = new Person();
        this.houseDoor = new Door();

        setArea(1500);
    }
    /**
     * One argument constructor, calls default constructor
     * for houseDoor (color brown), and calls setter for
     * houseArea with passed in value.
     * @param houseArea An integer with the total square footage
     *                  of the house.
     */
    public House(int houseArea){
        this.resident = new Person();
        this.houseDoor = new Door();
        setArea(houseArea);
    }
    /**
     * Two argument constructor. Validates that door is NOT
     * a glass door, and if so, calls constructor with door color.
     * If door is glass ("transparent", constructs with default
     * constructor (brown color). Calls setter for area with
     * passed in integer.
     * @param houseArea An integer with the total square footage
     *                  of the house.
     * @param doorColor A string with the color of the front door.
     */
    public House(int houseArea, String doorColor){
        this.resident = new Person();

        setArea(houseArea);

        if (doorColor.toLowerCase() == "transparent")
        {
            this.houseDoor = new Door();
        }
        else
        {
            this.houseDoor = new Door(doorColor);
        }

    }
    /**
     * Three argument constructor. Validates that door is NOT
     * a glass door, and if so, calls constructor with door color.
     * If door is glass ("transparent", constructs with default
     * constructor (brown color). Calls setter for area with
     * passed in integer, and creates Person object with passed in name
     * @param houseArea An integer with the total square footage
     *                  of the house.
     * @param doorColor A string with the color of the front door.
     * @param name A Person-class resident with a name.
     */
    public House(int houseArea, String doorColor, String name){
        setArea(houseArea);

        if (doorColor.toLowerCase() == "transparent")
        {
            this.houseDoor = new Door();
        }
        else
        {
            this.houseDoor = new Door(doorColor);
        }

        this.resident = new Person(name);

    }

    /**
     * toString override method to make a first-person statement
     * about the area of the house.
     * @return a string statement about the area of the house.
     */
    public String toString(){
        return ("I am a house, and my area is " + area + " sq ft and a " + houseDoor.getColor() + "door. "
                + resident.getName() + " lives here.");

    }

    /**
     * Getter for the private member var area.
     * @return the integer value of the house area.
     */
    public int getArea(){
        return this.area;
    }

    /**
     * Sets the private member var area to the passed in integer.
     * @param area An integer representing house area in sq ft.
     */
    public void setArea(int area)
    {
        this.area = area;
    }



}


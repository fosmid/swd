/**
 * The public SmallApartment class extends the House class. As such,
 * it has private members for the total area, a front door, and resident Person
 * , and also includes a floor number.
 * In the SmallApartment, unlike House, it has an immmutable area of 500 sq ft.
 * It has default, one, and two argument constructors, and
 * three public methods.
 *
 * @author KJ Foster-Middleton
 */
public class SmallApartment extends House {
    /**
     * Floor that the apartment is on.
     */
    private int floorNumber;
    /**
     * Default square footage of the apartments.
     */
    private static int size = 500;

    /**
     * Default constructor. If no floor number is provided, sets it to a random number
     * between 10 and 1. All smallapartments are of square footage defined by static integer size.
     */
    public SmallApartment(){
        super(size);
        int floor = 1 + (int)(Math.random()*((10-1) + 1));
        setFloor(floor);
    }

    /**
     * One argument constructor. Calls the super to set square footage to default size,
     * and sets floor number to passes in value.
     * @param floorNum Integer representing the floor number of the building the apartment is in
     */
    public SmallApartment(int floorNum){
        super(size);
        setFloor(floorNum);

    }

    /**
     * Two argument constructor. Takes the floorNum and resident name and
     * passes the default size, default door color ("brown"), and the resident name
     * to the super. Assigns the floor number to the member object floornumber.
     * @param floorNum Integer representing floor of building apartment is on.
     * @param residentName String of the resident of the apartment.
     */
    public SmallApartment(int floorNum, String residentName){
        super(size,"brown",residentName);
        setFloor(floorNum);
    }

    /**
     * Three argument constructor. Takes the floorNum, door color, and resident name and
     * passes the default size, door color, and the resident name o the super class constructor
     * Assigns the floor number to the member object floorNumber.
     * @param floorNum Integer representing floor of building apartment is on.
     * @param residentName String of the resident of the apartment.
     * @param doorColor String of the door color of the apartment.
     */
    public SmallApartment(int floorNum, String residentName, String doorColor){
        super(size,doorColor,residentName);
        setFloor(floorNum);
    }

    /**
     * Public setter for the floor number of the apartment.
     * @param floorNum Integer of the floor of the building apartment is on.
     */
    public void setFloor(int floorNum){
        this.floorNumber = floorNum;
    }

    /**
     * Getter for private object floorNumber.
     * @return integer number of floor apartment is on.
     */
    public int getFloor(){
        return floorNumber;
    }

    /**
     * Overrides toString method to produce statement about the apartment
     *
     * @return a string stating door color in first person.
     */
    public String toString()
    {
        return ("This apartment is " + size + " sq ft, on floor " +
                floorNumber + ", and has a " + super.houseDoor.getColor() + " door. The resident is named "+ super.resident.getName() +
                ".");

    }
}

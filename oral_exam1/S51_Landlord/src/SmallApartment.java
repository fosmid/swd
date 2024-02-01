/**
 *
 * @author KJ Foster-Middleton
 */
public class SmallApartment extends House {
    /**
     * Floor that the apartment is on.
     */
    private int floorNumber;
    public SmallApartment(){
        super(500);
        int floor = 1 + (int)(Math.random()*((10-1) + 1));
        setFloor(floor);
    }

    public SmallApartment(int floorNum){
        super(500);
        setFloor(floorNum);

    }
    public SmallApartment(int floorNum, String residentName){
        super(500,"brown",residentName);
        setFloor(floorNum);
    }
    public SmallApartment(int floorNum, String residentName, String doorColor){
        super(500,doorColor,residentName);
        setFloor(floorNum);
    }
    public void setFloor(int floorNum){
        this.floorNumber = floorNum;
    }

    public int getFloor(){
        return floorNumber;
    }

    public String toString()
    {
        return ("I am an apartment on floor " +
                floorNumber + ", and my area is 500 sq ft.");

    }
}

/**
 *
 * @author KJ Foster-Middleton
 */
public class SmallApartment extends House {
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
    public void setFloor(int floorNum){
        this.floorNumber = floorNum;
    }

    public int getFloor(){
        return floorNumber;
    }
}

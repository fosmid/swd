
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
/**
 * Truck class that finishes the fish processing and prints out the contents of the truck
 * @author fostermiddleton
 */
public class Truck implements Runnable{
    /**
     * Integer containing the number of the truck, 1-4
     */
    private int truckNum;
    /**
     * Buffer for the truck, shared by the FishPlant above it.
     */
    private ArrayBlockingQueue<Fish> truckBuffer;
    /**
     * Arraylist of all the fish passes to the truck for storage.
     */
    private final ArrayList<Fish> truckload = new ArrayList<>();
    /**
     * List of booleans that is updated when each truck receives the "DONE" fish flag.
     */
    private static final List<Boolean> finished = new ArrayList<>(List.of(false, false, false, false));
    /**
     * Object for synchronizing the printFish method.
     */
    private static volatile Object lock = new Object();

    /**
     * Truck constructor; takes the buffer that connects it to the plant and the number of the truck
     * @param input ArrayBlockingQueue between the truck and preceding plant
     * @param num integer containing the truck number
     */
    Truck(ArrayBlockingQueue<Fish> input, int num){
        truckBuffer = input;
        truckNum = num;
    }

    /**
     * Run method for the Truck class. Takes the fish from the buffer between it and the plant and stores it in
     * the truckload array. When it receives the DONE flagged fish, it prints the contents of the truck then
     * ends the thread.
     */
    @Override
    public void run(){
        try {
            while (!finished.get(truckNum - 1)) {
                Fish newFish = truckBuffer.take();
                newFish.setTruck(truckNum);

                //if it says done, store it
                if (newFish.getType().equals("DONE")) {
                    synchronized (finished){
                        finished.set(truckNum - 1, true);
                    }
                    //System.out.println(finished);
                } else {
                    truckload.add(newFish);
                }
            }
           printFish();
            //System.out.println("TRUCK THREAD INTERRUPTED");

            Thread.currentThread().interrupt();

        } catch(InterruptedException e){
            //System.out.println("TRUCK THREAD INTERRUPTED");

            Thread.currentThread().interrupt();
        }
    }

    /**
     * Method that synchronizes on the lock object to make sure each truck can print out their fish
     * uninterrupted.
     * @throws InterruptedException if the thread is interrupted
     */
    public void printFish() throws InterruptedException
    {
        synchronized (lock)
        {
            System.out.println("TRUCK " + truckNum + "\n" + "fish" + "\t" + "type" + "\t" + "weight" + "\t" + "length"
                    + "\t" + "dock" + "\t" + "plant" + "\t" + "truck");
            for (Fish fish : truckload) {
                System.out.println(fish.info());
            }
        }
    }
}




import java.security.SecureRandom;
import java.util.concurrent.ArrayBlockingQueue;
/**
 * FishPlant class that processes the fish from the Docks and passes them to the appropriate truck.
 * Contains references to the plant buffer between the plant and the docks, and the buffers for each truck
 * it connects to.
 * @author fostermiddleton
 */
public class FishPlant implements Runnable{
    /**
     * Buffer between the plant and the docks
     */
    private ArrayBlockingQueue<Fish> plantBuffer;
    /**
     * Buffer between the plant and truck 1.
     */
    private ArrayBlockingQueue<Fish> truck1Buffer;
    /**
     * Buffer between the plant and truck 2.
     */
    private ArrayBlockingQueue<Fish> truck2Buffer;
    /**
     * Integer containing the number of the plant (1 or 2)
     */
    private int plantNum;
    /**
     * Random number generator for sleep timing.
     */
    private SecureRandom generator = new SecureRandom();
    /**
     * Boolean for whether or not "DONE" has been previously received.
     * The plant shares a buffer with two docks, so will receive two separate "DONE" flags.
     * This boolean ensures that the plant waits until the second dock has also finished.
     */
    private boolean doneReceived = false;

    /**
     * FishPLant constructor. Takes in references to the preceding dock-plant buffer and the two truck buffers, as well
     * as the plant number assignment.
     * @param input ArrayBlockingQueue between the docks and this plant.
     * @param truck1 ArrayBlockingQueue between the plant and the first truck
     * @param truck2 ArrayBlockingQueue between the plant and the second truck
     * @param num Integer for the plant number
     */
    FishPlant(ArrayBlockingQueue<Fish> input, ArrayBlockingQueue<Fish> truck1, ArrayBlockingQueue<Fish> truck2, int num){
        plantBuffer = input;
        truck1Buffer = truck1;
        truck2Buffer = truck2;
        plantNum = num;
    }

    /**
     * Run method for the FishPlant class. Receive the fish and check if there is a defect.
     * f there is a defect, the fish should not move to the truck Append the Plant number to the fish data for tracking purposes
     *  Pause for 0-3 seconds to process the fish.  This period must be decided randomly
     *  Place the fish into two trucks: the fish that are over 5 lbs and 19 inches to the first truck and the rest to the second truck.
     */

    @Override
    public void run(){
            while (true) {
                try {
                    Fish newFish = plantBuffer.take();
                    //set plantnumber
                    newFish.setPlant(plantNum);
                    //sleep while processing
                    //System.out.println("PLANT SLEEPING WHILE PROCESSING");
                    Thread.sleep(generator.nextInt(3000));
                    if (newFish.getDefect()){}
                    else if (newFish.getType().equals("DONE") && !doneReceived){
                        Thread.sleep(generator.nextInt(500));
                        doneReceived = true;
                    }
                    else if (newFish.getType().equals("DONE") && doneReceived){
                        truck1Buffer.put(newFish);
                        truck2Buffer.put(newFish);
                        Thread.currentThread().interrupt();
                        break;
                    }else if (newFish.getWeight() > 5.00 && newFish.getLength() > 19.00) {
                        //System.out.println("FISH TO TRUCK 1");
                        truck1Buffer.put(newFish);
                    } else {
                        //System.out.println("FISH TO TRUCK 2");
                        truck2Buffer.put(newFish);
                    }

                } catch (InterruptedException e) {
                    System.out.println("PLANT THREAD INTERRUPTED");
                }
            }
    }
}

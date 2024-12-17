import java.io.File;
import java.io.FileNotFoundException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Scanner;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.TimeUnit;
/**
 * This class is the starting class for the fish processing program. It manages reading in the file and sending
 * all fish into the docks. It has a single four argument constructor that uses the Dock buffers, and a single Run method.
 *
 * @author fostermiddleton
 */
public class Fisherman implements Runnable {
    /**
        Reference to the shared Array Blocking Queue between the fisherman and Dock 1.
     */
    private final ArrayBlockingQueue<Fish> dock1Buffer;// reference to shared object
    /**
     Reference to the shared Array Blocking Queue between the fisherman and Dock 2.
     */
    private final ArrayBlockingQueue<Fish> dock2Buffer;
    /**
     Reference to the shared Array Blocking Queue between the fisherman and Dock 3.
     */
    private final ArrayBlockingQueue<Fish> dock3Buffer;
    /**
     Reference to the shared Array Blocking Queue between the fisherman and Dock 4.
     */
    private final ArrayBlockingQueue<Fish> dock4Buffer;
    /**
     * Scanner object for reading in the fish entry file
     */
    private Scanner sc;
    /**
     * Size limit of the boat; how many fish can be carried in each round.
     */
    private final int BOAT_SIZE = 10;
    /**
     * Random number generator for the time the boat must wait to journey between catching fish and putting them
     * on the docks.
     */
    private static final SecureRandom generator = new SecureRandom();

    /**
     * ArrayList of the current fish on the boat.
     */
    private final ArrayList<Fish> boatStock = new ArrayList<>();

    /**
     * Constructor for the Fisherman class. Uses references to queues shared by the four docks,
     * and sets up the scanner for reading in the file.
     * @param dock1Buffer ArrayBlockingQueue of fish shared with Dock 1.
     * @param dock2Buffer ArrayBlockingQueue of fish shared with Dock 2.
     * @param dock3Buffer ArrayBlockingQueue of fish shared with Dock 3.
     * @param dock4Buffer ArrayBlockingQueue of fish shared with Dock 4.
     */
    Fisherman(ArrayBlockingQueue<Fish> dock1Buffer,
              ArrayBlockingQueue<Fish> dock2Buffer,
              ArrayBlockingQueue<Fish> dock3Buffer,
              ArrayBlockingQueue<Fish> dock4Buffer){
        this.dock1Buffer = dock1Buffer;
        this.dock2Buffer = dock2Buffer;
        this.dock3Buffer = dock3Buffer;
        this.dock4Buffer = dock4Buffer;

        //read in file
        try{
            sc = new Scanner(new File("/iahome/f/fo/fostermiddleton/IdeaProjects/fostermiddleton_sp24/oral_exam2/B54_Fishing_Processing/src/fish_stock_60_entries.csv"));
        }
        catch (FileNotFoundException e)
        {
            System.out.println(e);
        }
    }

    /**
     * Runnable class for the fisherman. While there are fish left in the file, it stores up to 10 fish at a time,
     * then waits between 1 and 4 seconds (random) while traveling to the docks, then unloads at the dock
     * specified by the type of fish. Then the boat is emptied and the fisherman fishes again.
     */
    @Override
    public void run() {
            try {
                //while the file has fish left
                while (sc.hasNextLine()) {
                    String line;
                    Fish nextFish;
                    while (boatStock.size() < BOAT_SIZE) {
                        try {
                            line = sc.nextLine();
                        } catch (NoSuchElementException e) {
                            break;
                        }
                        //System.out.println("FISH CAUGHT");
                        if (line.startsWith("Fish Type")) {
                            //System.out.println("skipping header");
                            //skip the first line
                            line = sc.nextLine();
                        }
                        nextFish = new Fish(line);
                        boatStock.add(nextFish);
                    }
                    //System.out.println("SLEEPING");
                    Thread.sleep(generator.nextInt(4000 - 1000 + 1) + 1000);

                    for (Fish newFish : boatStock) {
                        if (newFish.getType().equals("Salmonidae")) {
                            newFish.setDock(1);
                            dock1Buffer.offer(newFish, 15, TimeUnit.SECONDS);
                            //System.out.println(newFish.getType() + " went to Dock 1");
                        } else if (newFish.getType().equals("Scombridae")) {
                            newFish.setDock(2);
                            dock2Buffer.offer(newFish, 15, TimeUnit.SECONDS);
                            //System.out.println(newFish.getType() + " went to Dock 2");
                        } else if (newFish.getType().equals("Cod")) {
                            newFish.setDock(3);
                            dock3Buffer.offer(newFish, 15, TimeUnit.SECONDS);
                            //System.out.println(newFish.getType() + " went to Dock 3");
                        } else if (newFish.getType().equals("Perch")) {
                            newFish.setDock(4);
                            dock4Buffer.offer(newFish, 15, TimeUnit.SECONDS);
                            //System.out.println(newFish.getType() + " went to Dock 4");
                        }
                    }
                    boatStock.clear();
                }
                //]System.out.println("FINISHED WITH FISH");
                Fish newFish = new Fish("DONE");
                dock1Buffer.offer(newFish);
                dock2Buffer.offer(newFish);
                dock3Buffer.offer(newFish);
                dock4Buffer.offer(newFish);
                //System.out.println("TRUCK THREAD INTERRUPTED");

                Thread.currentThread().interrupt();
            } catch (InterruptedException e) {
                System.out.println("FISHERMAN THREAD INTERRUPTED");

                Thread.currentThread().interrupt();
            }
    }
}

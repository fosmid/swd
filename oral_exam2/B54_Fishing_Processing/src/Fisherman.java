import java.io.File;
import java.io.FileNotFoundException;
import java.security.SecureRandom;
import java.util.Scanner;
import java.util.concurrent.ArrayBlockingQueue;

public class Fisherman implements Runnable {

    private Scanner sc;

    private final ArrayBlockingQueue<Fish> boat;
    //the boat buffer here has size 10
    private final int BOAT_SIZE = 10;
    private static final SecureRandom generator = new SecureRandom();

    Fisherman(ArrayBlockingQueue<Fish> buffer){
        this.boat = buffer;
        try{
            sc = new Scanner(new File("/iahome/f/fo/fostermiddleton/IdeaProjects/fostermiddleton_sp24/oral_exam2/B54_Fishing_Processing/src/fish_stock_60_entries.csv"));
        }
        catch (FileNotFoundException e)
        {
            System.out.println(e);
        }
    }

    @Override
    public void run() {
        try {
            System.out.println("reading file");
            //load the fish file
            //as long as there's more fish
            if (sc.hasNextLine()) {
                String line = sc.nextLine();
                System.out.println(line);
                System.out.println("FISH CAUGHT");
                if (line.startsWith("Fish Type")){
                    System.out.println("skipping header");
                    //skip the first line
                    line = sc.nextLine();
                    System.out.println(line);
                }
                if (boat.size() == 10) {
                    System.out.println("Queue full...fisherman headed to docks");
                    //boat.wait();
                }
                else {
                    Fish nextFish = new Fish(line);
                    for (int i = 0; i < BOAT_SIZE; i++) {
                        System.out.println("FISHERMAN ADD FISH");
                        boat.put(nextFish); // set fish in buffer
                    }
                    //when the buffer is full, wait 1-4 seconds of a random amount of time
                    System.out.println("SLEEPING");
                    Thread.sleep(generator.nextInt(4000-1000+1)+1000);
                    //tell all the docks it's time for fish
                    System.out.println("NOTIFYING");
                    //boat.notifyAll();
                }
            }
            Dock.done = true;
            boat.notifyAll();
        }
        catch (InterruptedException e) {
            System.out.println("FISHERMAN THREAD INTERRUPTED");

            Thread.currentThread().interrupt();
        }

    }
}

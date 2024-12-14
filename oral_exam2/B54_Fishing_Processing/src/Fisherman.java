import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Fisherman implements Runnable {

    private Scanner sc;

    private final Buffer boat;
    //the boat buffer here has size 10
    private final int BOAT_SIZE = 10;

    Fisherman(Buffer buffer){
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
                    while (sc.hasNextLine()) {
                        String line = sc.nextLine();
                        System.out.println("FISH CAUGHT");
                        if (line.startsWith("Fish Type")) {
                            System.out.println("skipping header");
                            //skip the first line
                            line = sc.nextLine();
                        }
                        Fish nextFish = new Fish(line);
                        System.out.println(line);
                        boat.blockingPut(nextFish); // set fish in buffer
                    }
                    System.out.println("FINISHED WITH FISH");
                    Fish nextFish = new Fish("DONE");
                    boat.blockingPut(nextFish);
                    System.out.println("FISHERMAN THREAD INTERRUPTED ON PURPOSE");
                    Thread.currentThread().interrupt();
                } catch (InterruptedException e) {
                    System.out.println("FISHERMAN THREAD INTERRUPTED");

                    Thread.currentThread().interrupt();
                }
    }
}

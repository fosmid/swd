import java.io.File;
import java.io.FileNotFoundException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Scanner;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.TimeUnit;

public class Fisherman implements Runnable {
    private final ArrayBlockingQueue<Fish> dock1Buffer;// reference to shared object
    private final ArrayBlockingQueue<Fish> dock2Buffer;
    private final ArrayBlockingQueue<Fish> dock3Buffer;
    private final ArrayBlockingQueue<Fish> dock4Buffer;
    private Scanner sc;
    private boolean finished = false;
    //the boat buffer here has size 10
    private final int BOAT_SIZE = 10;
    private boolean exit = false;
    private static final SecureRandom generator = new SecureRandom();

    private final ArrayList<Fish> boatStock = new ArrayList<>();

    Fisherman(ArrayBlockingQueue<Fish> dock1Buffer,
              ArrayBlockingQueue<Fish> dock2Buffer,
              ArrayBlockingQueue<Fish> dock3Buffer,
              ArrayBlockingQueue<Fish> dock4Buffer){
        this.dock1Buffer = dock1Buffer;
        this.dock2Buffer = dock2Buffer;
        this.dock3Buffer = dock3Buffer;
        this.dock4Buffer = dock4Buffer;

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
        while (!exit){
            try {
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
                exit = true;
                //System.out.println("TRUCK THREAD INTERRUPTED");

                Thread.currentThread().interrupt();
            } catch (InterruptedException e) {
                System.out.println("FISHERMAN THREAD INTERRUPTED");

                Thread.currentThread().interrupt();
            }
            break;
        }
    }
}

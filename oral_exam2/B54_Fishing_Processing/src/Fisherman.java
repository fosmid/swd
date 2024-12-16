import java.io.File;
import java.io.FileNotFoundException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Scanner;

public class Fisherman implements Runnable {
    private final Buffer dock1Buffer;// reference to shared object
    private final Buffer dock2Buffer;
    private final Buffer dock3Buffer;
    private final Buffer dock4Buffer;
    private Scanner sc;
    //the boat buffer here has size 10
    private final int BOAT_SIZE = 10;
    private static final SecureRandom generator = new SecureRandom();

    private final ArrayList<Fish> boatStock = new ArrayList<>();

    Fisherman(Buffer dock1Buffer,
              Buffer dock2Buffer,
              Buffer dock3Buffer,
              Buffer dock4Buffer){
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
                try {
                    while (sc.hasNextLine()) {
                        String line;
                        Fish nextFish;
                        while (boatStock.size()<10 && sc.hasNextLine()){
                            line = sc.nextLine();
                            System.out.println("FISH CAUGHT");
                            if (line.startsWith("Fish Type")) {
                                //System.out.println("skipping header");
                                //skip the first line
                                line = sc.nextLine();
                            }
                            nextFish = new Fish(line);
                            boatStock.add(nextFish);
                        }

                        System.out.println("SLEEPING");
                        Thread.sleep(generator.nextInt(4000-1000+1)+1000);

                        for (Fish newFish : boatStock){
                            if (newFish.getType().equals("Salmonidae")) {
                                newFish.setDock(1);
                                dock1Buffer.blockingPut(newFish);
                                System.out.println(newFish.getType() + " went to Dock 1");
                            } else if (newFish.getType().equals("Scombridae")) {
                                newFish.setDock(2);
                                dock2Buffer.blockingPut(newFish);
                                System.out.println(newFish.getType() + " went to Dock 2");

                            } else if (newFish.getType().equals("Cod")) {
                                newFish.setDock(3);
                                dock3Buffer.blockingPut(newFish);
                                System.out.println(newFish.getType() + " went to Dock 3");
                            } else if (newFish.getType().equals("Perch")) {
                                newFish.setDock(4);
                                dock4Buffer.blockingPut(newFish);
                                System.out.println(newFish.getType() + " went to Dock 4");
                            }
                        }
                        boatStock.clear();
                    }
                    System.out.println("FINISHED WITH FISH");
                    Fish newFish = new Fish("DONE");
                    dock1Buffer.blockingPut(newFish);
                    dock2Buffer.blockingPut(newFish);
                    dock3Buffer.blockingPut(newFish);
                    dock4Buffer.blockingPut(newFish);

                    System.out.println("FISHERMAN THREAD INTERRUPTED ON PURPOSE");
                    Thread.currentThread().interrupt();

                } catch (InterruptedException e) {
                    System.out.println("FISHERMAN THREAD INTERRUPTED");

                    Thread.currentThread().interrupt();
                }
    }
}

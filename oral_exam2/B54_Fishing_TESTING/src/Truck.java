
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;

public class Truck implements Runnable{
    private int truckNum;
    private ArrayBlockingQueue<Fish> truckBuffer;
    private final ArrayList<Fish> truckload = new ArrayList<>();
    public static List<Boolean> finished = new ArrayList<>(List.of(false, false, false, false));
    boolean exit = false;

    Truck(ArrayBlockingQueue<Fish> input, int num){
        truckBuffer = input;
        truckNum = num;
    }

    @Override
    public void run(){
            while (finished.contains(false)){
                try
                {
                    Fish newFish = truckBuffer.take();
                    newFish.setTruck(truckNum);

                    //if it says done, store it
                    if (newFish.getType().equals("DONE")){
                        finished.set(truckNum-1,true);
                    }
                    else{
                        truckload.add(newFish);
                        //safePrintln("FISH ADDED TO TRUCKLOAD " + truckNum);
                        //safePrintln(finished.toString());
                    }

                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
            while (!exit) {
                //display the fish we have
                //then terminate

                safePrintln("TRUCK " + truckNum + "\n" + "fish" + "\t\t" + "type" + "\t\t" + "weight" + "\t" + "length"
                    + "\t" + "dock" + "\t" + "plant" + "\t" + "truck" + "\n");
                for (Fish fish : truckload) {
                safePrintln(fish.info());
                }
                exit = true;
            }
            Thread.currentThread().interrupt();
    }
    public void safePrintln(String s) {
        synchronized (System.out) {
            System.out.printf(s + "\n");
        }
    }
}

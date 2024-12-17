
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

public class Truck implements Runnable{
    private int truckNum;
    private ArrayBlockingQueue<Fish> truckBuffer;
    private final ArrayList<Fish> truckload = new ArrayList<>();
    public volatile static List<Boolean> finished = new ArrayList<>(List.of(false, false, false, false));
    //private volatile boolean printed;
    private static final Object lock = new Object();

    Truck(ArrayBlockingQueue<Fish> input, int num){
        truckBuffer = input;
        truckNum = num;
    }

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

        } catch(InterruptedException e){
            throw new RuntimeException(e);

        }
    }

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
        Thread.currentThread().interrupt();
    }
}



import java.security.SecureRandom;
import java.util.concurrent.ArrayBlockingQueue;

public class TruckBuffer implements Buffer{
    private static final SecureRandom generator = new SecureRandom();
    private final ArrayBlockingQueue<Fish> truckStaging; //shared by dock manager and dock
    private boolean unloading = false;

    TruckBuffer(){
        truckStaging = new ArrayBlockingQueue<Fish>(10);
    }

    // place value into buffer
    public synchronized void blockingPut(Fish fish)
            throws InterruptedException {
        // while there are no empty locations, place thread in waiting state
        while (unloading) {
            System.out.println("Going from plant to truck");
            wait();
        }
        System.out.println("SLEEPING FOR PROCESSING");
        Thread.sleep(generator.nextInt(3000));
        truckStaging.put(fish);// add fish to the buffer
        System.out.print("FISH PUT IN TRUCK");
        // indicate truck cannot store more fish
        // until the docks retrieve the fish
        if (!truckStaging.isEmpty()){
            //when the buffer has stuff in it
            //hand off to the trucks
            unloading = true;
            System.out.println("NOTIFYING TRUCK TO GET");
            notifyAll(); // tell waiting thread(s) to enter runnable state
            wait();
        }

    } // end method blockingPut; releases lock on SynchronizedBuffer

    // return value from buffer
    @Override
    public synchronized Fish blockingGet() throws InterruptedException {
        // while no data to read, place thread in waiting state
        while (!unloading) {
            // output thread information and buffer information, then wait
            System.out.println("waiting to get from truckbuffer");
            wait();
        }

        // indicate that the truck can get more fish because the docks have emptied the boat
        if (truckStaging.isEmpty()) {
            unloading = false;
            // tell waiting thread(s) to enter runnable state
            notifyAll();
            wait();
        }
        return truckStaging.take();
    }
}

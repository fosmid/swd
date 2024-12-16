import java.security.SecureRandom;
import java.util.concurrent.ArrayBlockingQueue;

public class TruckBuffer implements Buffer{
    private static final SecureRandom generator = new SecureRandom();
    private final ArrayBlockingQueue<Fish> truckStaging; //shared by dock manager and dock
    private boolean truckFull = false;
    private int TRUCK_SIZE = 50;

    TruckBuffer(){
        truckStaging = new ArrayBlockingQueue<Fish>(TRUCK_SIZE);
    }

    @Override
    public void blockingPut(Fish fish) throws InterruptedException {

        truckStaging.put(fish);// add fish to the buffer
        System.out.println("FISH PUT IN TRUCK");

    } // end method blockingPut; releases lock on SynchronizedBuffer

    // return value from buffer
    @Override
    public Fish blockingGet() throws InterruptedException {
        System.out.println("GETTING FROM TRUCK");
        return truckStaging.take();

    }

    /*@Override
    public synchronized void blockingPut(Fish fish)
            throws InterruptedException {
        // while there are no empty locations, place thread in waiting state
        while (truckFull) {
            // output thread information and buffer information, then wait
            System.out.println("WAITING FOR TRUCK STAGING TO EMPTY."); // for demo only
            wait();
        }

        truckStaging.put(fish);// add fish to the buffer
        System.out.println("FISH PUT IN PLANT");

        if (truckStaging.size() == TRUCK_SIZE){
            truckFull = true;
            System.out.println("TRUCK STAGING FULL");
            notifyAll();
        }

    } // end method blockingPut; releases lock on SynchronizedBuffer

    // return value from buffer
    @Override
    public synchronized Fish blockingGet() throws InterruptedException {
        // while no data to read, place thread in waiting state
        while (truckStaging.isEmpty()) {
            // output thread information and buffer information, then wait
            truckFull = false;
            wait();
        }

        System.out.println("TAKING FROM TRUCK STAGING");
        return truckStaging.take();
    } // end method blockingGet; releases lock on SynchronizedBuffer
    // place value into buffer
    /*public synchronized void blockingPut(Fish fish)
            throws InterruptedException {
        // while there are no empty locations, place thread in waiting state
        while (truckFull) {
            System.out.println("Going from plant to truck");
            wait();
        }
        System.out.println("SLEEPING FOR PROCESSING");
        Thread.sleep(generator.nextInt(3000));
        truckStaging.put(fish);// add fish to the buffer
        System.out.println("FISH PUT IN TRUCK BUFFER");
        // indicate truck cannot store more fish
        // until the docks retrieve the fish
        if (truckStaging.size() == TRUCK_SIZE){
            //when the buffer has stuff in it
            //hand off to the trucks
            truckFull = true;
            System.out.println("NOTIFYING TRUCK TO GET");
            notifyAll(); // tell waiting thread(s) to enter runnable state
        }

    } // end method blockingPut; releases lock on SynchronizedBuffer

    // return value from buffer
    @Override
    public synchronized Fish blockingGet() throws InterruptedException {
        // while no data to read, place thread in waiting state
        while (!truckFull) {
            // output thread information and buffer information, then wait
            System.out.println("waiting to get from truckbuffer");
            wait();
        }

        // indicate that the truck can get more fish
        if (truckStaging.isEmpty()) {
            truckFull = false;
            // tell waiting thread(s) to enter runnable state
            notifyAll();
            wait();
        }
        System.out.println("TAKING FROM TRUCK BUFFER");
        return truckStaging.take();
    }*/
}

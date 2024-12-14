import java.util.concurrent.ArrayBlockingQueue;

public class DockLoader implements Buffer {
    private final ArrayBlockingQueue<Fish> loader; //shared by dock manager and dock
    private int LOADER_SIZE = 100;
    private boolean unloading = false;

    public DockLoader() {
        loader = new ArrayBlockingQueue(LOADER_SIZE);
    }

    // place value into buffer
    public synchronized void blockingPut(Fish fish)
            throws InterruptedException {
        // while there are no empty locations, place thread in waiting state
        while (unloading) {
            System.out.println("waiting to load docks from manager");
            wait();
        }
        loader.put(fish);// add fish to the buffer
        System.out.println("FISH PUT IN DOCK");
        // indicate fisherman cannot store more fish
        // until the docks retrieve the fish
        if (loader.size() == LOADER_SIZE){
            //when the buffer is full, wait 1-4 seconds of a random amount of time
            //tell all the docks it's time for fish
            unloading = true;
            System.out.println("NOTIFYING DOCKS TO GET");
            notifyAll(); // tell waiting thread(s) to enter runnable state
        }

    } // end method blockingPut; releases lock on SynchronizedBuffer

    // return value from buffer
    @Override
    public synchronized Fish blockingGet() throws InterruptedException {
        // while no data to read, place thread in waiting state
        while (!unloading) {
            // output thread information and buffer information, then wait
            System.out.println("waiting to load the docks");
            wait();
        }

        // indicate that fisherman can get more fish because the docks have emptied the boat
        if (loader.isEmpty()){
            unloading = false;
            // tell waiting thread(s) to enter runnable state
            notifyAll();
            wait();
        }
        return loader.take();
    } // end method blockingGet; releases lock on SynchronizedBuffer
}

import java.util.concurrent.ArrayBlockingQueue;

public class DockLoader implements Buffer {
    private final ArrayBlockingQueue<Fish> loader; //shared by fisherman and dock
    private int LOADER_SIZE = 3;
    private boolean unloadingDock = false;

    public DockLoader() {
        loader = new ArrayBlockingQueue(LOADER_SIZE);
    }

    // place value into buffer
    @Override
    public void blockingPut(Fish fish)
            throws InterruptedException {

        loader.put(fish);// add fish to the buffer
        System.out.println("FISH PUT IN DOCK");

    } // end method blockingPut; releases lock on SynchronizedBuffer

    // return value from buffer
    @Override
    public Fish blockingGet() throws InterruptedException {
        System.out.println("GETTING FROM DOCK");
        return loader.take();

    } // end method blockingGet; releases lock on SynchronizedBuffer
/*
    @Override
    public synchronized Fish blockingGet() throws InterruptedException {
         Fish fishie = loader.take();
        // while no data to read, place thread in waiting state
        while (!loadingDock) {
            // output thread information and buffer information, then wait
            System.out.println("Consumer tries to read."); // for demo only
            wait();
        }

        if (loader.isEmpty()) {
            loadingDock = false;
            // tell waiting thread(s) to enter runnable state
            notifyAll();
        }

        return fishie;
    } // end method blockingGet; releases lock on SynchronizedBuffer
*/
}

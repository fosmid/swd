import java.util.concurrent.ArrayBlockingQueue;

public class PlantBuffer implements Buffer{
    private final ArrayBlockingQueue<Fish> plantStorage;
    private boolean unloading = false;

    PlantBuffer(){
        plantStorage = new ArrayBlockingQueue<Fish>(20);
    }

    // place value into buffer
    public synchronized void blockingPut(Fish fish)
            throws InterruptedException {
        // while there are no empty locations, place thread in waiting state
        while (unloading) {
            System.out.println("Going from plant to truck");
            wait();
        }
        plantStorage.put(fish);// add fish to the buffer
        System.out.println("FISH PUT IN PLANT");
        // indicate fisherman cannot store more fish
        // until the docks retrieve the fish
        if (!plantStorage.isEmpty()){
            //when the buffer is full, wait 1-4 seconds of a random amount of time
            //tell all the trucks to come get
            unloading = true;
            System.out.println("NOTIFYING TRUCK TO GET FROM PLANT");
            notifyAll();
            wait();// tell waiting thread(s) to enter runnable state
        }

    } // end method blockingPut; releases lock on SynchronizedBuffer

    // return value from buffer
    @Override
    public synchronized Fish blockingGet() throws InterruptedException {
        // while no data to read, place thread in waiting state
        while (!unloading) {
            // output thread information and buffer information, then wait
            System.out.println("waiting to get from plantbuffer");
            wait();
        }

        // indicate that fisherman can get more fish because the docks have emptied the boat
        if (plantStorage.isEmpty()) {
            unloading = false;
            // tell waiting thread(s) to enter runnable state
            System.out.println("notifying that plant buffer is empty");
            notifyAll();
            wait();
        }
        return plantStorage.take();
    }
}

import java.util.concurrent.ArrayBlockingQueue;

public class PlantBuffer implements Buffer{
    private final ArrayBlockingQueue<Fish> plantStorage;
    private boolean unloading = false;
    private int PLANT_SIZE = 5;

    PlantBuffer(){
        plantStorage = new ArrayBlockingQueue<Fish>(PLANT_SIZE);
    }

    @Override
    public void blockingPut(Fish fish)
            throws InterruptedException {

        plantStorage.put(fish);// add fish to the buffer
        System.out.println("FISH PUT IN PLANT");

    } // end method blockingPut; releases lock on SynchronizedBuffer

    // return value from buffer
    @Override
    public Fish blockingGet() throws InterruptedException {
        System.out.println("GETTING FROM PLANT");
        return plantStorage.take();

    } // end method blockingGet; releases lock on SynchronizedBuffer
    /*@Override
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

        if (!plantStorage.isEmpty()){
            //tell all the trucks to come get
            unloading = true;
            System.out.println("NOTIFYING TRUCK TO GET FROM PLANT");
            notifyAll();// tell waiting thread(s) to enter runnable state
        }

    } // end method blockingPut; releases lock on SynchronizedBuffer

    // return value from buffer
    @Override
    public synchronized Fish blockingGet() throws InterruptedException {
        // while no data to read, place thread in waiting state
        while (!unloading) {
            // output thread information and buffer information, then wait
            System.out.println("WAITING TO TAKE FROM PLANT");
            wait();
        }

        // indicate that fisherman can get more fish because the docks have emptied the boat
        if (plantStorage.isEmpty()) {
            unloading = false;
            // tell waiting thread(s) to enter runnable state
            System.out.println("PLANT EMPTY");
            notifyAll();
        }

        System.out.println("TAKEN FROM PLANT");
        return plantStorage.take();
    }*/
}

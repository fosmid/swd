
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.TimeUnit;
/**
 *  Dock class that takes the fish from the Fisherman and passes them to the FishPlants
 *  for processing. Completes when it receives the "DONE" flagged fish.
 *
 * @author fostermiddleton
 */
public class Dock implements Runnable {
    /**
     * Buffer between the Fisherman and the Dock.
     */
    private final ArrayBlockingQueue<Fish> dockLoader;
    /**
     * Buffer between the Dock and the FishPlant.
     */
    private final ArrayBlockingQueue<Fish> plantBuffer;
    /**
     * Integer of the dock number, 1-4.
     */
    private final int dockNumber;

    /**
     * Dock constructor. Takes referecnes to the buffer between it and the Fisherman and it and the plant
     * it is associated with. Also is assigned a dock number.
     * @param dockBuffer ArrayBlockingQueue between the dock and the Fisherman.
     * @param plantBuffer ArrayBlockingQueue between the dock and the following plant.
     * @param dockNum integer of the dock, 1-4.
     */
    Dock(ArrayBlockingQueue<Fish> dockBuffer, ArrayBlockingQueue<Fish> plantBuffer, int dockNum) {
        this.dockLoader = dockBuffer;
        this.plantBuffer = plantBuffer;
        this.dockNumber = dockNum;
    }

    /**
     * Run method that takes in the fish from the buffer between the fisherman and the dock
     * then offers it to in the plantBuffer, waiting until it has space. Interrupts the thread
     * when it receives the DONE flag.
     */
    @Override
    public void run() {
        while (true) {
            try {
                Fish newFish = dockLoader.take();
                newFish.setDock(dockNumber);
                //System.out.println("FISH TAKEN FROM DOCK");
                plantBuffer.offer(newFish, 15, TimeUnit.SECONDS);
                //System.out.println("FISH PUT IN PLANT");
                if (newFish.getType().equals("DONE")){
                    //System.out.println("DOCK THREAD INTERRUPTED");
                    Thread.sleep(5000);
                    Thread.currentThread().interrupt();
                    break;
                }
            } catch (InterruptedException e) {
                System.out.println("DOCK THREAD INTERRUPTED");
            }
        }
    }

    }
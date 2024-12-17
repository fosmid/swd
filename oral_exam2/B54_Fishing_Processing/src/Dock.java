import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.TimeUnit;

public class Dock implements Runnable {
    private final ArrayBlockingQueue<Fish> dockLoader;
    private final int dockSize = 3;
    private final ArrayBlockingQueue<Fish> plantBuffer;
    private final int dockNumber;
    private boolean exit = false;

    Dock(ArrayBlockingQueue<Fish> dockBuffer, ArrayBlockingQueue<Fish> plantBuffer, int dockNum) {
        this.dockLoader = dockBuffer;
        this.plantBuffer = plantBuffer;
        this.dockNumber = dockNum;
    }

    @Override
    public void run() {
        while (!exit){
            while (Truck.finished.contains(false)) {
                try {
                    Fish newFish = dockLoader.take();
                    newFish.setDock(dockNumber);
                    //System.out.println("FISH TAKEN FROM DOCK");
                    plantBuffer.offer(newFish, 20, TimeUnit.SECONDS);
                    //System.out.println("FISH PUT IN PLANT");

                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
            exit = true;
            break;
        }
        Thread.currentThread().interrupt();
    }
}
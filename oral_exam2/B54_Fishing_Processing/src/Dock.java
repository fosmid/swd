import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.TimeUnit;

public class Dock implements Runnable {
    private final ArrayBlockingQueue<Fish> dockLoader;
    private final ArrayBlockingQueue<Fish> plantBuffer;
    private final int dockNumber;

    Dock(ArrayBlockingQueue<Fish> dockBuffer, ArrayBlockingQueue<Fish> plantBuffer, int dockNum) {
        this.dockLoader = dockBuffer;
        this.plantBuffer = plantBuffer;
        this.dockNumber = dockNum;
    }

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
                Thread.currentThread().interrupt();
            }
        }
    }

    }
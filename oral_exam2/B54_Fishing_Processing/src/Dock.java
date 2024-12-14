import java.security.SecureRandom;
import java.util.concurrent.ArrayBlockingQueue;

public class Dock implements Runnable{
    private final ArrayBlockingQueue<Fish> boat;
    private final ArrayBlockingQueue<Fish> dockBuffer;// reference to shared object
    private final int dockNumber;
    static boolean done = false;
    public Dock(ArrayBlockingQueue<Fish> inputBuffer, ArrayBlockingQueue<Fish> outputBuffer, int number) {
        this.boat = inputBuffer;
        this.dockBuffer = outputBuffer;
        this.dockNumber = number;
    }

    @Override
    public void run() {
            try {
                //if (boat.size() == 0 && !done) {
                    ///System.out.println("Queue empty...Docks waiting");
                    //boat.wait();
                //}
                //else {
                    Fish newFish = boat.peek();
                    if (newFish.getType().equals("Salmonidae") && dockNumber == 1){
                        newFish = boat.take();
                        newFish.setDock(dockNumber);
                        dockBuffer.put(newFish);
                        System.out.println("Salmonidae went to dock 1");
                    }
                    if (newFish.getType().equals("Scombridae") && dockNumber == 2){
                        newFish = boat.take();
                        newFish.setDock(dockNumber);
                        dockBuffer.put(newFish);
                        System.out.println("Scombridae went to dock 2");
                    }
                    if (newFish.getType().equals("Cod") && dockNumber == 3){
                        newFish = boat.take();
                        newFish.setDock(dockNumber);
                        dockBuffer.put(newFish);
                        System.out.println("Cod went to dock 3");
                    }
                    if (newFish.getType().equals("Perch") && dockNumber == 4){
                        newFish = boat.take();
                        newFish.setDock(dockNumber);
                        dockBuffer.put(newFish);
                        System.out.println("Perch went to dock 4");
                    }
                    //tell the fisherman to get more fish
                    System.out.println("NOTIFYING FISHERMAN");
                    boat.notify();
                //}
            }
            catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
            }
        }
}

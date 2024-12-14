import java.util.concurrent.ArrayBlockingQueue;

public class DockManager implements Runnable{
    private final BoatBuffer boat;
    private final Buffer dock1Buffer;// reference to shared object
    private final Buffer dock2Buffer;
    private final Buffer dock3Buffer;
    private final Buffer dock4Buffer;

    public DockManager(BoatBuffer inputBuffer,
                Buffer dock1Buffer,
                Buffer dock2Buffer,
                Buffer dock3Buffer,
                Buffer dock4Buffer) {
        this.boat = inputBuffer;
        this.dock1Buffer = dock1Buffer;
        this.dock2Buffer = dock2Buffer;
        this.dock3Buffer = dock3Buffer;
        this.dock4Buffer = dock4Buffer;
    }

    @Override
    public void run() {
        while(true) {
            try {
                Fish newFish = boat.blockingGet();
                System.out.println(newFish.getType());
                if (newFish.getType().equals("DONE")){
                    dock1Buffer.blockingPut(newFish);
                    dock2Buffer.blockingPut(newFish);
                    dock3Buffer.blockingPut(newFish);
                    dock4Buffer.blockingPut(newFish);
                    break;
                }
                else if (newFish.getType().equals("Salmonidae")) {
                    newFish.setDock(1);
                    dock1Buffer.blockingPut(newFish);
                    System.out.println(newFish.getType() + " went to Dock 1");
                } else if (newFish.getType().equals("Scombridae")) {
                    newFish.setDock(2);
                    dock2Buffer.blockingPut(newFish);
                    System.out.println(newFish.getType() + " went to Dock 2");

                } else if (newFish.getType().equals("Cod")) {
                    newFish.setDock(3);
                    dock3Buffer.blockingPut(newFish);
                    System.out.println(newFish.getType() + " went to Dock 3");
                } else if (newFish.getType().equals("Perch")) {
                    newFish.setDock(4);
                    dock4Buffer.blockingPut(newFish);
                    System.out.println(newFish.getType() + " went to Dock 4");
                }
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.println("DOCK MANAGER THREAD INTERRUPTED ON PURPOSE");
        Thread.currentThread().interrupt();
    }
}

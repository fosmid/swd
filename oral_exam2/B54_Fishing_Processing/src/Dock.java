import java.util.concurrent.ArrayBlockingQueue;

public class Dock implements Runnable{
    private final Buffer dockLoader;
    private final int dockSize = 3;
    private final Buffer plantBuffer;
    private final int dockNumber;

    Dock(Buffer dockBuffer, Buffer plantBuffer, int dockNum){
        this.dockLoader = dockBuffer;
        this.plantBuffer = plantBuffer;
        this.dockNumber = dockNum;
    }
    @Override
    public void run(){
        try{
            Fish newFish = dockLoader.blockingGet();
            plantBuffer.blockingPut(newFish);
            if (newFish.getType().equals("DONE")){
                System.out.println("DOCK THREAD INTERRUPTED ON PURPOSE");
                Thread.currentThread().interrupt();
            }
        }
        catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }

    }
}

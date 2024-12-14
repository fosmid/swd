import java.util.ArrayList;
import java.util.concurrent.ArrayBlockingQueue;

public class Truck implements Runnable{
    private int truckNum;
    private Buffer truckBuffer;
    private final ArrayBlockingQueue<Fish> truckload;

    Truck(Buffer input, int num){
        truckload = new ArrayBlockingQueue<>(4);
        truckBuffer = input;
        truckNum = num;
    }

    @Override
    public void run(){
        try{
            Fish newFish = truckBuffer.blockingGet();
            while ((!truckload.isEmpty() || truckload.size() != 4) && newFish.getType().equals("DONE")){
                newFish.setTruck(truckNum);
                truckload.put(newFish);
                newFish = truckBuffer.blockingGet();
            }
            //display the fish we have
            //then terminate
        }
        catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }

    }
}

import java.util.ArrayList;
import java.util.concurrent.ArrayBlockingQueue;

public class Truck implements Runnable{
    private int truckNum;
    private Buffer truckBuffer;
    private final ArrayList<Fish> truckload = new ArrayList<>();

    Truck(Buffer input, int num){
        truckBuffer = input;
        truckNum = num;
    }

    @Override
    public void run(){
        try{
            Fish newFish = truckBuffer.blockingGet();
            while (!newFish.getType().equals("DONE")){
                newFish.setTruck(truckNum);
                truckload.add(newFish);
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

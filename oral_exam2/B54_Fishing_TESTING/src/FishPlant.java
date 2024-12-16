import java.security.SecureRandom;
import java.sql.Time;
import java.util.Objects;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.TimeUnit;

public class FishPlant implements Runnable{
    private ArrayBlockingQueue<Fish> plantBuffer;
    private ArrayBlockingQueue<Fish> truck1Buffer;
    private ArrayBlockingQueue<Fish> truck2Buffer;
    private int plantNum;
    private SecureRandom generator = new SecureRandom();
    private boolean exit = false;

    FishPlant(ArrayBlockingQueue<Fish> input, ArrayBlockingQueue<Fish> truck1, ArrayBlockingQueue<Fish> truck2, int num){
        plantBuffer = input;
        truck1Buffer = truck1;
        truck2Buffer = truck2;
        plantNum = num;
    }
    private boolean doneReceived = false;

    //Receive the fish and check if there is a defect. If there is a defect, the fish should not move to the truck
    //Append the Plant number to the fish data for tracking purposes
    //Pause for 0-3 seconds to process the fish.  This period must be decided randomly
    //Place the fish into two trucks: the fish that are over 5 lbs and 19 inches to the first truck and the rest to the second truck.

    @Override
    public void run(){
        while (!exit){
            while (Truck.finished.contains(false)) {
                try {
                    Fish newFish = plantBuffer.take();
                    while (Objects.isNull(newFish) || newFish.getDefect()) {
                        //just keep tossing the defective fish
                        //System.out.println("FISH TOSSED");
                        newFish = plantBuffer.take();
                        System.out.println("FISH TAKEN FROM PLANT BUFFER");
                    }
                    //set plantnumber
                    newFish.setPlant(plantNum);
                    //sleep while processing
                    //System.out.println("PLANT SLEEPING WHILE PROCESSING");
                    Thread.sleep(generator.nextInt(3000));

                    if (newFish.getType().equals("DONE")){
                        doneReceived = true;
                        Thread.sleep(7000);
                    } else if (newFish.getWeight() > 5.00 && newFish.getLength() > 19.00) {
                        System.out.println("FISH TO TRUCK 1");
                        truck1Buffer.offer(newFish);
                    } else {
                        System.out.println("FISH TO TRUCK 2");
                        truck2Buffer.offer(newFish);
                    }

                    if (doneReceived && truck1Buffer.isEmpty() && truck2Buffer.isEmpty()){
                        newFish = new Fish("DONE");
                        truck1Buffer.offer(newFish);
                        truck2Buffer.offer(newFish);
                        exit = true;
                    }

                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }
}

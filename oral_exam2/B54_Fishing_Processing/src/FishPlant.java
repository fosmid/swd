import java.security.SecureRandom;

public class FishPlant implements Runnable{
    private Buffer plantBuffer;
    private Buffer truck1Buffer;
    private Buffer truck2Buffer;
    private int plantNum;
    private SecureRandom generator = new SecureRandom();

    FishPlant(Buffer input, Buffer truck1, Buffer truck2, int num){
        plantBuffer = input;
        truck1Buffer = truck1;
        truck2Buffer = truck2;
        plantNum = num;
    }

    //Receive the fish and check if there is a defect. If there is a defect, the fish should not move to the truck
    //Append the Plant number to the fish data for tracking purposes
    //Pause for 0-3 seconds to process the fish.  This period must be decided randomly
    //Place the fish into two trucks: the fish that are over 5 lbs and 19 inches to the first truck and the rest to the second truck.

    @Override
    public void run(){
        try{
            Fish newFish = plantBuffer.blockingGet();
            while (newFish.getDefect() == false){
                //just keep tossing the defective fish
                newFish = plantBuffer.blockingGet();
            }
            //set plantnumber
            newFish.setPlant(plantNum);
            //sleep while processing
            System.out.println("PLANT SLEEPING WHILE PROCESSING");
            Thread.sleep(generator.nextInt(3000));

            if (newFish.getType().equals("DONE")){
                System.out.println("PLANT THREAD INTERRUPTED ON PURPOSE");
                Thread.currentThread().interrupt();
            }
            if (newFish.getWeight() > 5.00 && newFish.getLength() > 19.00){
                System.out.println("FISH TO TRUCK 1");
                truck1Buffer.blockingPut(newFish);
            }
            else{System.out.println("FISH TO TRUCK 2"); truck2Buffer.blockingPut(newFish);}

        }
        catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }

    }
}

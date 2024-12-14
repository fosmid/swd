import java.security.SecureRandom;

public class FishPlant implements Runnable{
    private Buffer inputBuffer;
    private Buffer truck1Buffer;
    private Buffer truck2Buffer;
    private int plantNum;

    FishPlant(Buffer input, Buffer truck1, Buffer truck2, int num){
        inputBuffer = input;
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
            Fish newFish = inputBuffer.blockingGet();
            while (newFish.getDefect() == true){
                //just keep tossing the defective fish
                newFish = inputBuffer.blockingGet();
            }
            newFish.setPlant(plantNum);
            if (newFish.getWeight() > 5 && newFish.getLength() > 19){
                truck1Buffer.blockingPut(newFish);
            }
            else{truck2Buffer.blockingPut(newFish);}
        }
        catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }

    }
}

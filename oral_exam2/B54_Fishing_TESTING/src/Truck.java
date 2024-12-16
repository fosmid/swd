
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;

public class Truck implements Runnable{
    private int truckNum;
    private ArrayBlockingQueue<Fish> truckBuffer;
    private final ArrayList<Fish> truckload = new ArrayList<>();
    public static List<Boolean> finished = new ArrayList<>(List.of(false, false, false, false));
    private boolean exit = false;

    Truck(ArrayBlockingQueue<Fish> input, int num){
        truckBuffer = input;
        truckNum = num;
    }

    @Override
    public void run(){
            while (finished.contains(false)){
                try
                {
                    Fish newFish = truckBuffer.take();
                    newFish.setTruck(truckNum);
                    boolean tempFinished = false;

                    //if it says done, store it
                    if (newFish.getType().equals("DONE")){
                        tempFinished = true;
                    }
                    else{
                        truckload.add(newFish);
                        System.out.println("FISH ADDED TO TRUCKLOAD " + truckNum);
                    }
                    if (newFish.getType().equals("DONE") && tempFinished && truckBuffer.isEmpty()){
                        finished.set(truckNum-1,true);
                        Thread.sleep(800);
                    }

                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
            //display the fish we have
            //then terminate
            safePrintln(" o\t\t\t\t\t\n" + "   o      ______/~/~/~/__           /((\t\n" +
                    "  o  \\/\\/ __            ====__    /_((\n" + " o  \\/\\/  @))       ))))      ===/__((\t\n" +
                    "    ))           )))))))        __((\t\n" + "    \\\\     \\)     ))))    __===\\ _((\n" +
                    "     \\\\_______________====      \\_((\t\n" + "                                 \\((\t\n");

            safePrintln("TRUCK " + truckNum + "\n" + "fish" + "\t\t" + "type" + "\t\t" + "weight" + "\t" + "length"
                    + "\t" + "dock" + "\t" + "plant" + "\t" + "truck" + "\n");
            for (Fish fish: this.truckload){
                safePrintln(fish.info());
            }
    }

    public void safePrintln(String s) {
        synchronized (System.out) {
            System.out.println(s);
        }
    }
}

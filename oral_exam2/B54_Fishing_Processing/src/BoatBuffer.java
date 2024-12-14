import java.security.SecureRandom;
import java.util.concurrent.ArrayBlockingQueue;

public class BoatBuffer implements Buffer {
        private final ArrayBlockingQueue<Fish> boat; // shared by producer and consumer threads
        private boolean docking = false;
        private static final SecureRandom generator = new SecureRandom();
        private boolean moreFish = true;

        public BoatBuffer() {
            boat = new ArrayBlockingQueue<Fish>(10);
        }

        // place value into buffer
        public synchronized void blockingPut(Fish fish)
                throws InterruptedException {
            // while there are no empty locations, place thread in waiting state
            while (docking) {
                    System.out.println("Queue full...fisherman headed to docks");
                    wait();
            }
            if (fish.getType().equals("DONE")){
                moreFish = false;
                System.out.println("SLEEPING");
                Thread.sleep(generator.nextInt(4000-1000+1)+1000);
                docking = true;
                notifyAll();
            }
            boat.put(fish);// add fish to the buffer
            System.out.println("FISH PUT");
            // indicate fisherman cannot store more fish
            // until the docks retrieve the fish
            if (boat.size() == 10){
                //when the buffer is full, wait 1-4 seconds of a random amount of time
                System.out.println("SLEEPING");
                Thread.sleep(generator.nextInt(4000-1000+1)+1000);
                //tell all the docks it's time for fish
                docking = true;
                System.out.println("NOTIFYING");
                notifyAll(); // tell waiting thread(s) to enter runnable state
                wait();
            }

        } // end method blockingPut; releases lock on SynchronizedBuffer

        // return value from buffer
        @Override
        public synchronized Fish blockingGet() throws InterruptedException {
            // while no data to read, place thread in waiting state
            while (!docking) {
                // output thread information and buffer information, then wait
                System.out.println("Docks crave fish.");
                wait();
            }

            // indicate that fisherman can get more fish because the docks have emptied the boat
            if (boat.isEmpty()){
                docking = false;
                // tell waiting thread(s) to enter runnable state
                notifyAll();
                wait();
            }

            return boat.take();
        } // end method blockingGet; releases lock on SynchronizedBuffer

}

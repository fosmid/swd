
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;


/**
 * Main class for running fish processing. Creates all objects, executor service, and defines the size
 * of the buffers.
 * @author fostermiddleton
 */
public class Main {
    public static void main(String[] args) throws InterruptedException {

        int DOCK_SIZE = 3;
        int TRUCK_SIZE = 50;
        int PLANT_SIZE = 5;

        ExecutorService service = Executors.newCachedThreadPool();

        //docks have 3 fish
        ArrayBlockingQueue<Fish> dock1Buffer = new ArrayBlockingQueue<>(DOCK_SIZE);
        ArrayBlockingQueue<Fish> dock2Buffer = new ArrayBlockingQueue<>(DOCK_SIZE);
        ArrayBlockingQueue<Fish> dock3Buffer = new ArrayBlockingQueue<>(DOCK_SIZE);
        ArrayBlockingQueue<Fish> dock4Buffer = new ArrayBlockingQueue<>(DOCK_SIZE);

        service.execute(new Fisherman(dock1Buffer, dock2Buffer, dock3Buffer, dock4Buffer));

        ArrayBlockingQueue<Fish> plantBuffer1 = new ArrayBlockingQueue<>(PLANT_SIZE);
        ArrayBlockingQueue<Fish> plantBuffer2 = new ArrayBlockingQueue<>(PLANT_SIZE);

        ArrayBlockingQueue<Fish> truckBuffer1 = new ArrayBlockingQueue<>(TRUCK_SIZE);
        ArrayBlockingQueue<Fish> truckBuffer2 = new ArrayBlockingQueue<>(TRUCK_SIZE);
        ArrayBlockingQueue<Fish> truckBuffer3 = new ArrayBlockingQueue<>(TRUCK_SIZE);
        ArrayBlockingQueue<Fish> truckBuffer4 = new ArrayBlockingQueue<>(TRUCK_SIZE);

        service.execute(new Dock(dock1Buffer, plantBuffer1, 1));
        service.execute(new Dock(dock2Buffer, plantBuffer1, 2));
        service.execute(new Dock(dock3Buffer, plantBuffer2, 3));
        service.execute(new Dock(dock4Buffer, plantBuffer2, 4));

        service.execute(new FishPlant(plantBuffer1, truckBuffer1, truckBuffer2, 1));
        service.execute(new FishPlant(plantBuffer2, truckBuffer3, truckBuffer4, 2));

        service.execute(new Truck(truckBuffer1, 1));
        service.execute(new Truck(truckBuffer2, 2));
        service.execute(new Truck(truckBuffer3, 3));
        service.execute(new Truck(truckBuffer4, 4));

        service.shutdown();
        service.awaitTermination(10, TimeUnit.SECONDS);
    }
}
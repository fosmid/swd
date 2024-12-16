import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        ExecutorService service = Executors.newCachedThreadPool();

        //docks have 3 fish,
        DockLoader dock1Buffer = new DockLoader();
        DockLoader dock2Buffer = new DockLoader();
        DockLoader dock3Buffer = new DockLoader();
        DockLoader dock4Buffer = new DockLoader();

        service.execute(new Fisherman(dock1Buffer, dock2Buffer, dock3Buffer, dock4Buffer));

        PlantBuffer plantBuffer1 = new PlantBuffer();
        PlantBuffer plantBuffer2 = new PlantBuffer();

        TruckBuffer truckBuffer1 = new TruckBuffer();
        TruckBuffer truckBuffer2 = new TruckBuffer();

        service.execute(new Dock(dock1Buffer, plantBuffer1, 1));
        service.execute(new Dock(dock2Buffer, plantBuffer1, 2));
        service.execute(new Dock(dock3Buffer, plantBuffer2, 3));
        service.execute(new Dock(dock4Buffer, plantBuffer2, 4));

        service.execute(new FishPlant(plantBuffer1, truckBuffer1, truckBuffer2, 1));
        service.execute(new FishPlant(plantBuffer2, truckBuffer1, truckBuffer2, 2));

        service.execute(new Truck(truckBuffer1, 1));
        service.execute(new Truck(truckBuffer1, 2));
        service.execute(new Truck(truckBuffer2, 3));
        service.execute(new Truck(truckBuffer2, 4));

        service.shutdown();
        service.awaitTermination(1, TimeUnit.MINUTES);

    }
}
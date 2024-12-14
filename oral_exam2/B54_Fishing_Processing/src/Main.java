import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        ExecutorService executorService = Executors.newCachedThreadPool();

        // create BlockingBuffer boat to store 10 fish, goes between fisherman and the docks
        ArrayBlockingQueue<Fish> boatBuffer = new ArrayBlockingQueue<Fish>(10);
        //docks have 3 fish,
        ArrayBlockingQueue<Fish> dock1Buffer = new ArrayBlockingQueue<Fish>(3);
        ArrayBlockingQueue<Fish> dock2Buffer = new ArrayBlockingQueue<Fish>(3);
        ArrayBlockingQueue<Fish> dock3Buffer = new ArrayBlockingQueue<Fish>(3);
        ArrayBlockingQueue<Fish> dock4Buffer = new ArrayBlockingQueue<Fish>(3);

        executorService.execute(new Fisherman(boatBuffer));
        executorService.execute(new Dock(boatBuffer, dock1Buffer, 1));
        executorService.execute(new Dock(boatBuffer, dock2Buffer, 2));
        executorService.execute(new Dock(boatBuffer, dock3Buffer, 3));
        executorService.execute(new Dock(boatBuffer, dock4Buffer, 4));


        executorService.shutdown();
        executorService.awaitTermination(1, TimeUnit.MINUTES);
    }
}
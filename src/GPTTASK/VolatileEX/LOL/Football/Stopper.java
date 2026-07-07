package GPTTASK.VolatileEX.LOL.Football;

import java.util.Scanner;
import java.util.concurrent.atomic.AtomicBoolean;

public class Stopper implements Runnable {
    public AtomicBoolean isRunning;
    public Scanner sc = new Scanner(System.in);

    public Stopper(AtomicBoolean isRunning) {
        this.isRunning = isRunning;
    }

    @Override
    public void run() {
        while (true) {
            String text = sc.nextLine();
            if (text.equalsIgnoreCase("stop")) {
                isRunning.set(false);
                System.out.println("Тренировка закончена!");
                break;
            }
        }
        sc.close();
    }
}

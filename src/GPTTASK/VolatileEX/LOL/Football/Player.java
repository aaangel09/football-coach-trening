package GPTTASK.VolatileEX.LOL.Football;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public class Player implements Runnable {

    public String name;
    public Integer number ;
    public AtomicBoolean isRunning;
    public AtomicReference<Command> currentCommand ;
    public static AtomicInteger countNumber = new AtomicInteger(1);
    public AtomicInteger counterExercise = new AtomicInteger(0);

    public Player(String name,AtomicBoolean isRunning, AtomicReference<Command> currentCommand) {
        this.name = name;
        this.number =countNumber.get();
        this.isRunning = isRunning;
        this.currentCommand =currentCommand;
        countNumber.incrementAndGet();
    }

    @Override
    public void run() {

        while (isRunning.get()) {

            if (currentCommand.get() == Command.RUN) {
                System.out.println("Игрок " + number + " бежит! ");
            }

            if (currentCommand.get() == Command.STOP) {
                System.out.println("Игрок " + number + " ждёт дальнейших указаний тренера! ");
            }

            if (currentCommand.get() == Command.EXERCISE) {
                System.out.println("Игрок " + number + " выполняет упражнения! ");
                    counterExercise.set(counterExercise.get()+1);
            }

            try {
                Thread.sleep(500);
            }
            catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        }

//        System.out.println("Игрок "+ number +" выполнил "+ counterExercise +" упражнений!");
    }

}

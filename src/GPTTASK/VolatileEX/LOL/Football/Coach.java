package GPTTASK.VolatileEX.LOL.Football;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public class Coach implements Runnable {
    public List<Command> commands = new ArrayList<>(List.of(Command.RUN, Command.RUN, Command.RUN, Command.RUN, Command.EXERCISE, Command.EXERCISE, Command.STOP, Command.STOP, Command.STOP, Command.STOP));
    public AtomicBoolean isRunning;
    public AtomicReference<Command> command;


    public Coach(AtomicBoolean isRunning, AtomicReference<Command> command) {
        this.isRunning = isRunning;
        this.command = command;
    }

    @Override
    public void run() {

        while (isRunning.get()) {
            try {
                Thread.sleep(ThreadLocalRandom.current().nextInt(3000, 7000));
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            Command currentCommand = commands.get(ThreadLocalRandom.current().nextInt(0, commands.size() - 1));

            while (currentCommand == command.get()) {
                currentCommand = commands.get(ThreadLocalRandom.current().nextInt(0, commands.size() - 1));
            }

            System.out.println("\uD83D\uDCE2Тренер: команда " + currentCommand.name());
            command.set(currentCommand);
        }
    }

}

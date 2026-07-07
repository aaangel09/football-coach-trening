package GPTTASK.VolatileEX.LOL.Football;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public class TimerNew implements Runnable {
public AtomicBoolean second ;
public AtomicBoolean isRunning ;
public AtomicInteger integer = new AtomicInteger(0);


    public TimerNew(AtomicBoolean second,AtomicBoolean isRunning) {
        this.second = second;
        this.isRunning=isRunning;
    }

    @Override
    public void run() {
        while (isRunning.get()) {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            if (integer.get()>10){
                integer.set(0);
                second.set(false);
            }

            integer.incrementAndGet();

            if (integer.get()==10){
                second.set(true);
            }


        }

    }
}

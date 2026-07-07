package GPTTASK.VolatileEX.LOL.Football;

import GPTTASK.DateandTime.EMP.Employee;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public class Statistic implements Runnable {
    public ConcurrentHashMap <String,Integer> statisticsPlayer = new ConcurrentHashMap();
    public List <Player> players ;
    public AtomicBoolean isRunning;
    public AtomicBoolean second;

    public Statistic(List<Player> players,AtomicBoolean isRunning,AtomicBoolean second) {
        this.players = players;
        this.isRunning = isRunning;
        this.second= second;
    }

    @Override
    public void run() {
        while (isRunning.get()) {

            for (Player player : players) {
                if (player.currentCommand.get() == Command.EXERCISE) {
                    statisticsPlayer.put(player.name, player.counterExercise.get());
                }
            }

            if (second.get()){
                if (statisticsPlayer.isEmpty()){
                    System.out.println("А тут пустота ,ххехех");
                }
                for (Map.Entry <String ,Integer> entry : statisticsPlayer.entrySet()){
                    System.out.println(entry.getKey()+" выполнил "+ entry.getValue()+" упражнений!");
                }
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

}

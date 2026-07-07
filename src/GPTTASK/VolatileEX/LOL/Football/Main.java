package GPTTASK.VolatileEX.LOL.Football;

import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public class Main {
    static void main() throws InterruptedException {
        AtomicBoolean isRunning = new AtomicBoolean(true);
        AtomicReference<Command> currentCommand = new AtomicReference<>(Command.RUN);
        AtomicBoolean second = new AtomicBoolean(false);


        Player player1 = new Player("Dima",isRunning,currentCommand);
        Player player2 = new Player("Fedor",isRunning,currentCommand);
        Player player3 = new Player("Nikolay",isRunning,currentCommand);
        Player player4 = new Player("Eduard",isRunning,currentCommand);
        Player player5 = new Player("Denis",isRunning,currentCommand);


Thread threadPlayer1 = new Thread(player1);
Thread threadPlayer2 =new Thread(player2);
Thread threadPlayer3 = new Thread(player3);
Thread threadPlayer4 = new Thread(player4);
Thread threadPlayer5 = new Thread(player5);

List <Player> players = new ArrayList<>();
 players.add(player1);
 players.add(player2);
 players.add(player3);
 players.add(player4);
 players.add(player5);


Thread coach = new Thread(new Coach(isRunning,currentCommand));

Thread statistic = new Thread(new Statistic(players,isRunning,second));

Thread timer = new Thread(new TimerNew( second,isRunning));

Thread stopper = new Thread( new Stopper(isRunning));

        threadPlayer1.start();
        threadPlayer2.start();
        threadPlayer3.start();
        threadPlayer4.start();
        threadPlayer5.start();

        coach.start();
        statistic.start();
        timer.start();
        stopper.start();


        threadPlayer1.join();
        threadPlayer2.join();
        threadPlayer3.join();
        threadPlayer4.join();
        threadPlayer5.join();

        coach.join();
        statistic.join();
        timer.join();
        stopper.join();



    }

}

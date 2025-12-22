package application.ViewPackage;
import java.util.Timer;
import java.util.TimerTask;

public class PaymentScheduler {
    public static void startScheduler() {
        Timer timer = new Timer(true); // Run as a background daemon thread

        TimerTask task = new TimerTask() {
            @Override
            public void run() {

                
            }
        };

        // Run the task every 24 hours (86400000 milliseconds)
        long delay = 0; // Start immediately
        long period = 86400000; // Run once per day
        timer.scheduleAtFixedRate(task, delay, period);
    }
}
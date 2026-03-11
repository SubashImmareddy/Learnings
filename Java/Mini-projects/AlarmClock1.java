import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
import java.awt.Toolkit;

class AlarmClock implements Runnable {

    private final LocalDateTime alarmDateTime;
    private volatile boolean running = true;

    AlarmClock(LocalTime alarmTime) {

        LocalDateTime now = LocalDateTime.now();
        LocalDateTime temp = now.with(alarmTime);

        if (temp.isBefore(now)) {
            temp = temp.plusDays(1);
        }

        alarmDateTime = temp;
    }

    @Override
    public void run() {

        DateTimeFormatter display =
                DateTimeFormatter.ofPattern("hh:mm:ss a");

        while (LocalDateTime.now().isBefore(alarmDateTime)) {

            try {
                Thread.sleep(1000);
                System.out.print("\r" + LocalTime.now().format(display));
            }
            catch (InterruptedException ignored) {}
        }

        System.out.println("\nALARM! Press ENTER to stop.");

        Thread beepThread = new Thread(() -> {

            while (running) {

                Toolkit.getDefaultToolkit().beep();

                try {
                    Thread.sleep(800);
                }
                catch (InterruptedException ignored) {}
            }

        });

        beepThread.start();

        Scanner scanner = new Scanner(System.in);
        scanner.nextLine();

        running = false;

        System.out.println("Alarm stopped.");
    }
}

public class AlarmClock1 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("HH:mm:ss");

        System.out.print("Enter alarm time (HH:mm:ss): ");

        LocalTime alarmTime =
                LocalTime.parse(scanner.nextLine(), formatter);

        System.out.println("Alarm set for " + alarmTime);

        Thread alarmThread =
                new Thread(new AlarmClock(alarmTime));

        alarmThread.start();
    }
}
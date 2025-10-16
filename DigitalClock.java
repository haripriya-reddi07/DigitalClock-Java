import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DigitalClock extends JFrame {
    JLabel timeLabel;

    DigitalClock() {
        timeLabel = new JLabel();
        timeLabel.setFont(new Font("Verdana", Font.BOLD, 36));
        timeLabel.setHorizontalAlignment(SwingConstants.CENTER);
        add(timeLabel);
        setTitle("Digital Clock");
        setSize(400, 200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
        updateTime();
    }

    void updateTime() {
        Thread t = new Thread(() -> {
            while (true) {
                Date date = new Date();
                SimpleDateFormat sdf = new SimpleDateFormat("hh:mm:ss a");
                timeLabel.setText(sdf.format(date));
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });
        t.start();
    }

    public static void main(String[] args) {
        new DigitalClock();
    }
}
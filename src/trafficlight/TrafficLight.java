
package trafficlight;

import javax.swing.*;
import java.awt.*;

class Signal extends JPanel {

    int ticker = 0;  

    JLabel etiket = new JLabel("Red (10) sn");

    Timer timer = new Timer(1000, e -> {
        ticker += 1;
        if (ticker >= 20) {     
            ticker = 0;
        }
        guncelle();
    });

    Signal() {
        timer.start();           
    }

   
    void guncelle() {
        if (ticker < 10) {
            etiket.setText("Red (" + (10 - ticker) + ") sn");
        } else if (ticker < 13) {
            etiket.setText("YELLOW (" + (13 - ticker) + ") sn");
        } else {
            etiket.setText("GREEN (" + (20 - ticker) + ") sn");
        }
        repaint();
    }

    void restart() {
        ticker = 0;
        guncelle();
        timer.restart();        
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.DARK_GRAY);
        g.fillRect(30, 30, 100, 250);          

        if (ticker < 10) {                    
            g.setColor(Color.RED);
            g.fillOval(50, 40, 60, 60);
            g.setColor(Color.YELLOW.darker().darker());
            g.fillOval(50, 120, 60, 60);
            g.setColor(Color.GREEN.darker().darker());
            g.fillOval(50, 200, 60, 60);
        } else if (ticker < 13) {              // SARI
            g.setColor(Color.RED.darker().darker());
            g.fillOval(50, 40, 60, 60);
            g.setColor(Color.YELLOW);
            g.fillOval(50, 120, 60, 60);
            g.setColor(Color.GREEN.darker().darker());
            g.fillOval(50, 200, 60, 60);
        } else {                               // YEŞİL
            g.setColor(Color.RED.darker().darker());
            g.fillOval(50, 40, 60, 60);
            g.setColor(Color.YELLOW.darker().darker());
            g.fillOval(50, 120, 60, 60);
            g.setColor(Color.GREEN);
            g.fillOval(50, 200, 60, 60);
        }
    }
}

public class TrafficLight {

    public static void main(String[] args) {
        Signal signal = new Signal();
        JFrame f = new JFrame("Traffic Light Controller");

        JButton btn = new JButton("Restart");
        btn.addActionListener(e -> signal.restart());

        JPanel panel = new JPanel();
        panel.add(signal.etiket);
        panel.add(btn);

        f.add(signal, BorderLayout.CENTER);
        f.add(panel, BorderLayout.SOUTH);

        f.setSize(220, 420);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}
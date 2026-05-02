package timer;

import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.Timer;

/**
*
* @author fabiofalci
*/
public class TimerTest extends JPanel {

    JLabel label;

    static int number = 0;

    public TimerTest() {
        this.initialize();
    }

    protected void initialize() {
        this.setLayout(null);
        this.add(this.getButton());
        this.go();
    }

    public JLabel getButton() {
        if (this.label == null) {
            this.label = new JLabel("");
            this.label.setBounds(10, 10, 100, 22);
        }
        return this.label;
    }

    public void go() {
        ActionListener action = new ActionListener() {
            public void actionPerformed(@SuppressWarnings("unused") java.awt.event.ActionEvent e) {
                TimerTest.this.label.setText((number++) + "");
            }
        };
        Timer t = new Timer(1000, action);
        t.start();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setContentPane(new TimerTest());
        frame.setSize(300, 200);
        frame.setVisible(true);
    }
} 
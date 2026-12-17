package DataCollection;

import javax.swing.*;
import java.awt.*;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class ButtonControl {

    private final JFrame frame = new JFrame("Piece Selection");
    private final BlockingQueue<Integer> selections =
        new LinkedBlockingQueue<>();

    public void open() {
        frame.setLayout(new GridLayout(4, 3, 5, 5));

        int[] order = {
            4, 0, 5,
            3, 8, 1,
            7, 2, 6
        };

        String[] labels = {
            "⇖", "⇑", "⇗",
            "⇐", "○", "⇒",
            "⇙", "⇓", "⇘"
        };

        for (int i = 0; i < order.length; i++) {
            final int selection = order[i];

            JButton button = new JButton(labels[i]);
            button.setFont(new Font("Dialog", Font.PLAIN, 28));
            button.addActionListener(e -> selections.offer(selection));

            frame.add(button);
        }

        frame.add(new JLabel());

        JButton stopButton = new JButton("Stop");
        stopButton.addActionListener(e -> selections.offer(-1));
        frame.add(stopButton);

        frame.add(new JLabel());

        frame.setSize(300, 250);
        frame.setAlwaysOnTop(true);
        frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        frame.setVisible(true);
    }

    public int waitForSelection() throws InterruptedException {
        return selections.take();
    }

    public void close() {
        frame.dispose();
    }
}
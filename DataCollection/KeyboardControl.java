package DataCollection;

import javax.swing.*;
import java.awt.event.*;
import java.util.concurrent.ArrayBlockingQueue;

public class KeyboardControl {

    private final JFrame frame = new JFrame("Keyboard Control");
    private final ArrayBlockingQueue<Integer> keys = new ArrayBlockingQueue<>(20);

    public void open() throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            frame.setSize(220, 80);
            frame.setAlwaysOnTop(true);
            frame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

            frame.addKeyListener(new KeyAdapter() {
                @Override
                public void keyPressed(KeyEvent e) {
                    int selection = switch (e.getKeyCode()) {
                        case KeyEvent.VK_UP -> 0;
                        case KeyEvent.VK_RIGHT -> 1;
                        case KeyEvent.VK_DOWN -> 2;
                        case KeyEvent.VK_LEFT -> 3;
                        case KeyEvent.VK_1 -> 4;
                        case KeyEvent.VK_2 -> 5;
                        case KeyEvent.VK_3 -> 6;
                        case KeyEvent.VK_4 -> 7;
                        case KeyEvent.VK_SPACE -> 8;
                        case KeyEvent.VK_ENTER -> 9;
                        case KeyEvent.VK_Z -> -1;
                        default -> -2;
                    };

                    if (selection != -2) {
                        keys.offer(selection);
                    }
                }
            });

            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            frame.requestFocusInWindow();
        });
    }

    public int waitForKey() throws InterruptedException {
        return keys.take();
    }

    public void focus() {
        SwingUtilities.invokeLater(() -> {
            frame.toFront();
            frame.requestFocus();
        });
    }

    public void close() {
        SwingUtilities.invokeLater(frame::dispose);
    }
}
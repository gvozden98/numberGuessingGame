/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package thread;

import javax.swing.JLabel;

/**
 *
 * @author Ognjen
 */
public class RNGThreadKlijent extends Thread {

    private JLabel label;
    private boolean running;

    public RNGThreadKlijent(JLabel label) {
        this.label = label;
        this.running = true;
    }

    @Override
    public void run() {
        while (running) {
            int number = (int) (Math.random() * 6) + 1;
            label.setText(String.valueOf(number));
            try {
                Thread.sleep(100);
            } catch (Exception e) {
            }
        }

    }

    public void stopRNG() {
        running = false;
    }

    public boolean isRunning() {
        return running;
    }

}

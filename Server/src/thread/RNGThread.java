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
public class RNGThread extends Thread {

    private JLabel number1;
    private JLabel number2;
    private JLabel number3;
    private JLabel number4;
    private boolean running;

    public RNGThread(JLabel number1, JLabel number2, JLabel number3, JLabel number4) {
        this.number1 = number1;
        this.number2 = number2;
        this.number3 = number3;
        this.number4 = number4;
        this.running = true;
    }

    @Override
    public void run() {
        while (running) {
            int number11 = (int) (Math.random() * 6) + 1;
            int number22 = (int) (Math.random() * 6) + 1;
            int number33 = (int) (Math.random() * 6) + 1;
            int number44 = (int) (Math.random() * 6) + 1;
            number1.setText(String.valueOf(number11));
            number2.setText(String.valueOf(number22));
            number3.setText(String.valueOf(number33));
            number4.setText(String.valueOf(number44));

            try {
                Thread.sleep(100);
            } catch (Exception e) {
            }
        }
    }

    public void stopGeneration() {
        running = false;
    }
}

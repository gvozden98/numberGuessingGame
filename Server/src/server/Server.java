/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package server;

import domen.Igra;
import java.net.ServerSocket;
import java.net.Socket;
import thread.ClientThread;
import ui.MainForm;

/**
 *
 * @author Ognjen
 */
public class Server extends Thread {

    private Igra igra;

    public Server(Igra igra) {
        this.igra = igra;
    }

    @Override
    public void run() {
        startSrver();
    }

    public void startSrver() {
        try {
            ServerSocket ss = new ServerSocket(9000);
            while (true) {
                System.out.println("Waiting for connection!");
                Socket clientSocket = ss.accept();
                System.out.println("Connected!");
                ClientThread client = new ClientThread(clientSocket, this);
                client.start();
            }
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Greska pri startovanju servera!");
        }
    }

    public Igra getIgra() {
        return igra;
    }

    public void setIgra(Igra igra) {
        this.igra = igra;
    }

}

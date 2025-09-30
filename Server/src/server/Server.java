/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package server;

import java.net.ServerSocket;
import java.net.Socket;
import thread.ClientThread;
import ui.MainForm;

/**
 *
 * @author Ognjen
 */
public class Server extends Thread {

    int broj1;
    int broj2;
    int broj3;
    int broj4;

    public Server(int broj1, int broj2, int broj3, int broj4) {
        this.broj1 = broj1;
        this.broj2 = broj2;
        this.broj3 = broj3;
        this.broj4 = broj4;
    }

    @Override
    public void run() {
        startSrver();
    }

    public void startSrver() {
        try {
            while (true) {
                ServerSocket ss = new ServerSocket(9000);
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

}

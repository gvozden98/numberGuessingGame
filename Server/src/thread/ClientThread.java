/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package thread;

import controller.Controller;
import domen.Kombinacija;
import domen.Korisnik;
import java.net.Socket;
import komunikacija.Receiver;
import komunikacija.Request;
import komunikacija.Response;
import komunikacija.Sender;
import server.Server;

/**
 *
 * @author Ognjen
 */
public class ClientThread extends Thread {

    private Socket client;
    private Server server;
    private Receiver receiver;
    private Sender sender;
    private Request request;
    private Response response;
    private Controller controller;
    private int broj1;
    private int broj2;
    private int broj3;
    private int broj4;

    public ClientThread(Socket client, Server server) {
        this.client = client;
        this.server = server;
        sender = new Sender(client);
        receiver = new Receiver(client);
        controller = new Controller();
    }

    @Override
    public void run() {
        while (true) {
            int tacni = 0;
            try {
                Request request = (Request) receiver.receive();
                Response response = new Response();
                try {
                    switch (request.getOperation()) {
                        case LOGIN:
                            response.setResult(controller.login((Korisnik) request.getArgument()));
                            break;
                        case PROVERI_KOMBINACIJU:
                            Kombinacija k = (Kombinacija) request.getArgument();
                            if (k.getBroj1() == broj1) {
                                tacni++;
                            }
                            if (k.getBroj2() == broj2) {
                                tacni++;
                            }
                            if (k.getBroj3() == broj3) {
                                tacni++;
                            }
                            if (k.getBroj3() == broj3) {
                                tacni++;
                            }
                            response.setResult(tacni);
                        default:
                            throw new AssertionError();
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    response.setException(e);
                }
                sender.send(response);
            } catch (Exception e) {
                System.out.println("Client disconnected: " + e.getMessage());
                break;
            }

        }
    }

}

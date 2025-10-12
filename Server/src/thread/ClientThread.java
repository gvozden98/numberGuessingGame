/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package thread;

import controller.Controller;
import domen.Kombinacija;
import domen.Korisnik;
import java.net.Socket;
import static komunikacija.Operacija.PROVERI_KOMBINACIJU;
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
    private Korisnik korisnik;

    public ClientThread(Socket client, Server server) {
        this.client = client;
        this.server = server;
        sender = new Sender(client);
        receiver = new Receiver(client);
        controller = new Controller();
    }

    @Override
    public void run() {
        int brojPokusaja = 0;
        while (true) {
            try {
                Request request = (Request) receiver.receive();
                Response response = new Response();

                try {
                    switch (request.getOperation()) {
                        case LOGIN:
                            korisnik = controller.login((Korisnik) request.getArgument());
                            server.getIgra().setKorisnik(korisnik);
                            response.setResult(korisnik);
                            break;
                        case PROVERI_KOMBINACIJU:
                            brojPokusaja++;

                            Kombinacija k = (Kombinacija) request.getArgument();
                            int tacni = 0;
                            int tacniNeNaMestu = 0;
                            boolean[] usedSecret = new boolean[4];
                            boolean[] usedGuess = new boolean[4];

                            for (int i = 0; i < k.getCelaKombinacija().length; i++) {
                                if (k.getCelaKombinacija()[i] == server.getIgra().getKombinacija()[i]) {
                                    tacni++;
                                    usedSecret[i] = true;
                                    usedGuess[i] = true;
                                }
                            }
                            for (int i = 0; i < 4; i++) {
                                if (usedGuess[i]) {
                                    continue; // already matched
                                }
                                for (int j = 0; j < 4; j++) {
                                    if (!usedSecret[j] && k.getCelaKombinacija()[i] == server.getIgra().getKombinacija()[j]) {
                                        tacniNeNaMestu++;
                                        usedSecret[j] = true;
                                        break;
                                    }
                                }
                            }
                            k.setPogodjeni(tacni);
                            k.setNisuPogodjeni(tacniNeNaMestu);
                            server.getIgra().getPokusaji().add(k);
                            response.setResult(k);
                            break;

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

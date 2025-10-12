/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uiController;

import domen.Kombinacija;
import domen.Korisnik;
import java.net.Socket;
import komunikacija.Operacija;
import komunikacija.Receiver;
import komunikacija.Request;
import komunikacija.Response;
import komunikacija.Sender;

/**
 *
 * @author Ognjen
 */
public class UIController {

    private static UIController instance;
    private Socket socket;
    private Sender sender;
    private Receiver receiver;

    private UIController() throws Exception {
        this.socket = new Socket("127.0.0.1", 9000);
        this.sender = new Sender(socket);
        this.receiver = new Receiver(socket);
    }

    public static UIController getInstance() throws Exception {
        if (instance == null) {
            instance = new UIController();
        }
        return instance;
    }

    public Korisnik login(Korisnik korisnik) throws Exception {
        Request request = new Request(korisnik, Operacija.LOGIN);
        sender.send(request);
        Response response = (Response) receiver.receive();

        if (response.getException() != null) {
            throw response.getException();
        } else {
            return (Korisnik) response.getResult();
        }

    }

    public Kombinacija proveriKombinaciju(Kombinacija k) throws Exception {
        Request request = new Request(k, Operacija.PROVERI_KOMBINACIJU);
        sender.send(request);
        Response response = (Response) receiver.receive();

        if (response.getException() != null) {
            throw response.getException();
        } else {
            return (Kombinacija) response.getResult();
        }

    }

}

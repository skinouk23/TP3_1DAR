package Process;

import java.io.*;
import java.net.Socket;

public class ClientProcess extends Thread {
    private Socket socket;
    private int numClient;

    public ClientProcess(Socket s, int num) {
        this.socket = s;
        this.numClient = num;
    }

    @Override
    public void run() {
        try {
            PrintWriter pw = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            // ✅ Envoyer numéro du client au client
            pw.println("Vous êtes le client n°" + numClient);

            String operation = br.readLine();
            System.out.println("Client " + numClient + " a envoyé : " + operation);

            pw.println("Opération reçue ✔");

            socket.close();
            System.out.println("Client " + numClient + " déconnecté.");
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
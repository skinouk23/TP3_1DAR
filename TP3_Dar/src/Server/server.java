package Server;

import java.io.*;
import java.net.*;
import java.util.concurrent.atomic.AtomicInteger;
import Process.ClientProcess;

public class server {
    private static AtomicInteger clientCounter = new AtomicInteger(0);
    
    public static void main(String[] args) {
        int port = 8888;
        
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            // Afficher l'IP de la machine
            String localIP = InetAddress.getLocalHost().getHostAddress();
            System.out.println("🚀 Serveur démarré!");
            System.out.println("📍 IP locale: " + localIP);
            System.out.println("🔌 Port: " + port);
            System.out.println("👂 En attente de connexions clients...");
            System.out.println("➡ Les clients doivent se connecter à: " + localIP + ":" + port);
            
            while (true) {
                Socket clientSocket = serverSocket.accept();
                int numClient = clientCounter.incrementAndGet();
                
                InetAddress clientAddress = clientSocket.getInetAddress();
                
                System.out.println("\n=== Nouveau client connecté ===");
                System.out.println("👤 Client n°" + numClient);
                System.out.println("🌐 Adresse IP: " + clientAddress.getHostAddress());
                System.out.println("🏠 Nom d'hôte: " + clientAddress.getHostName());
                System.out.println("🔗 Socket: " + clientSocket.getRemoteSocketAddress());
                System.out.println("===============================");
                
                ClientProcess clientProcess = new ClientProcess(clientSocket, numClient);
                clientProcess.start();
            }
            
        } catch (IOException e) {
            System.err.println("❌ Erreur du serveur: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
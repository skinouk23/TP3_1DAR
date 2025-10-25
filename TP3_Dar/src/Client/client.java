package Client;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class client {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Entrez l'adresse IP du serveur: ");
        String hostname = scanner.nextLine().trim();
        if (hostname.isEmpty()) hostname = "localhost";
        
        int port = 8888;
        
        try {
            System.out.println("🔍 Résolution de l'adresse...");
            
            // Utilisation de InetAddress et InetSocketAddress
            InetAddress serverAddress = InetAddress.getByName(hostname);
            InetSocketAddress socketAddress = new InetSocketAddress(serverAddress, port);
            
            System.out.println("📍 Tentative de connexion à: " + socketAddress);
            
            Socket socket = new Socket();
            
            // Timeout de connexion de 5 secondes
            socket.connect(socketAddress, 5000);
            
            System.out.println("✅ Connecté à " + socket.getRemoteSocketAddress());
            
            // Communication avec le serveur
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            
            // Recevoir les infos du serveur
            String welcome = in.readLine();
            System.out.println("🔹 " + welcome);
            
            // Échange de messages
            System.out.print("💬 Votre message: ");
            String message = scanner.nextLine();
            out.println(message);
            
            String response = in.readLine();
            System.out.println("📨 Serveur: " + response);
            
            socket.close();
            System.out.println("🔴 Déconnexion");
            
        } catch (Exception e) {
            System.err.println("❌ Erreur: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
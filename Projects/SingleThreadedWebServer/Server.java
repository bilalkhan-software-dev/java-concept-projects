package Projects.SingleThreadedWebServer;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;


public class Server  {

    public void run() {
        int port = 3920;
        try {
            ServerSocket socket = new ServerSocket(port);
            socket.setSoTimeout(10000);
            while (true) {
                System.out.println("Server is listening to the port " + port);
                Socket acceptedConnections = socket.accept();
                System.out.println("Connection accepted from Client " + acceptedConnections.getRemoteSocketAddress());
                PrintWriter toClient = new PrintWriter(acceptedConnections.getOutputStream());
                BufferedReader fromClient  = new BufferedReader(new InputStreamReader(acceptedConnections.getInputStream()));
                toClient.println("Hello from the server");

                toClient.close();
                fromClient.close();
                acceptedConnections.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public static void main(String[] args) {
        Server server = new Server();
        try {
            server.run();
        }catch (Exception e){
            e.printStackTrace();
        }

    }
}

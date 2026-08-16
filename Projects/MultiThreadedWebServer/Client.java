package Projects.MultiThreadedWebServer;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;

public class Client {
    public Runnable getRunnable (){
        return new Runnable() {
            @Override
            public void run() {
                int port = 3090 ;
                try {
                    InetAddress address = InetAddress.getByName("localhost");
                    Socket socket = new Socket(address, port) ;

                    PrintWriter toSocket = new PrintWriter(socket.getOutputStream());
                    BufferedReader fromSocket = new BufferedReader(new InputStreamReader(socket.getInputStream()));

                    toSocket.println("Hello from Client " );
                    String line = fromSocket.readLine();
                    System.out.println("Response from the server is : " + line );
                } catch (Exception e) {
                    Thread.currentThread().interrupt();
                }
            }
        };
    }


    public static void main(String[] args) {
        Client client = new Client();
        for (int i=0;i<100;i++){
            try {
                Thread thread = new Thread(client.getRunnable());
                thread.start();
            } catch (Exception _) {
                return;
            }
        }



    }
}

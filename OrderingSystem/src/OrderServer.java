import java.net.*;
import java.io.*;

public class OrderServer {

    public static void main(String[] args) {

        try {

            ServerSocket serverSocket = new ServerSocket(5000);

            System.out.println("Server started... Waiting for orders");

            while(true) {

                Socket socket = serverSocket.accept();

                BufferedReader in = new BufferedReader(
                        new InputStreamReader(socket.getInputStream())
                );

                String line;

                System.out.println("\n=== NEW ORDER ===");

                while((line = in.readLine()) != null) {
                    System.out.println(line);
                }

                socket.close();
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}
import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.function.Consumer;

public class ServerX {
    public Consumer<Socket> getConsumer() {
        return new Consumer<Socket>() {
            @Override
            public void accept(Socket clientSocket) {
                try (PrintWriter toSocket = new PrintWriter(clientSocket.getOutputStream(), true)) {
                    toSocket.println("Hello from server " + clientSocket.getInetAddress());
                } catch (IOException ex) {
                    ex.printStackTrace();
                }
            }
        };

//        return (clientSocket) -> {
//            try (PrintWriter toSocket = new PrintWriter(clientSocket.getOutputStream(), true)) {
//                toSocket.println("Hello from server " + clientSocket.getInetAddress());
//            } catch (IOException ex) {
//                ex.printStackTrace();
//            }
//        };
    }

    public static void main(String[] args) {
        int port = 8010;
        ServerX serverX = new ServerX();
        try {
            ServerSocket serverSocket = new ServerSocket(port);
            serverSocket.setSoTimeout(100000);
            System.out.println("Server is listening on port " + port);
            while (true) {
                Socket acceptedSocket = serverSocket.accept();
                // Create and start a new thread for each client
                Thread thread = new Thread(() -> serverX.getConsumer().accept(acceptedSocket));
                thread.start();
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

}
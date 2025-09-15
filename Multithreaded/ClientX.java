import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;

public class ClientX {

    // Method that returns a Runnable
    public Runnable getRunnable() {
        return new Runnable() {
            @Override
            public void run() {
                int port = 8010;
                try {
                    InetAddress address = InetAddress.getByName("localhost");
                    Socket socket = new Socket(address, port);
                    try (
                            PrintWriter toServer = new PrintWriter(socket.getOutputStream(), true);
                            BufferedReader fromServer = new BufferedReader(new InputStreamReader(socket.getInputStream()))
                    ) {
                        toServer.println("Hello from Client " + socket.getLocalSocketAddress());
                        String line = fromServer.readLine();
                        System.out.println("Response from Server: " + line);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        };
    }

    public static void main(String[] args) {
        ClientX clientX = new ClientX();
        for (int i = 0; i < 100; i++) {
            try {
                Thread thread = new Thread(clientX.getRunnable());
                thread.start();
            } catch (Exception e) {
                return;
            }
        }
    }
}

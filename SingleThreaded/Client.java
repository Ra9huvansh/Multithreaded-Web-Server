import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;

public class Client {
    public void run() throws UnknownHostException, IOException {
        int port = 8010;
        InetAddress address = InetAddress.getByName("localhost");
        Socket socket = new Socket(address, port);

        // Auto-flush enabled
        PrintWriter toServer = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader fromServer = new BufferedReader(new InputStreamReader(socket.getInputStream()));

        toServer.println("Hello from the client");  // now actually sent
        String line = fromServer.readLine();
        System.out.println("Response from the server is: " + line);

        toServer.close();
        fromServer.close();
        socket.close();
    }

    public static void main(String[] args){
        try {
            ClientX clientX = new ClientX();
            clientX.run();
        } catch(Exception ex){
            ex.printStackTrace();
        }
    }
}

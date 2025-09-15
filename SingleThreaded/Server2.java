import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.UnknownHostException;

public class Server2 {

    public void run() throws IOException, UnknownHostException{
        int port = 8010;
        ServerSocket socket = new ServerSocket(port);
        socket.setSoTimeout(20000);
        System.out.println("Server is listening on port " + port);
        while(true){
            Socket acceptedConnection = socket.accept();
            System.out.println("Connection accepted from client " + acceptedConnection.getRemoteSocketAddress());

            try(PrintWriter toClient = new PrintWriter(acceptedConnection.getOutputStream(), true)) {
                toClient.println("Hello from the server"); // send immediately
            } catch(IOException ex){
                ex.printStackTrace();
            } finally {
                acceptedConnection.close();
            }
        }

    }

    public static void main(String[] args){
        Server2 server = new Server2();
        try{
            server.run();
        }catch(Exception ex){
            ex.printStackTrace();
        }
    }

}
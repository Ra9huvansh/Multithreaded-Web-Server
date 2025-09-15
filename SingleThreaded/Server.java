import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Server{

    public void run() throws IOException{
        int port = 8010;
        ServerSocket socket = new ServerSocket(port);
        socket.setSoTimeout(70000);
        System.out.println("Server is listening on port " + port);
        while(true){
            try {
                Socket acceptedConnection = socket.accept();
                System.out.println("Connection accepted from client "+acceptedConnection.getRemoteSocketAddress());
                PrintWriter toClient = new PrintWriter(acceptedConnection.getOutputStream(), true);
                BufferedReader fromClient = new BufferedReader(new InputStreamReader(acceptedConnection.getInputStream()));
                String clientMessage = fromClient.readLine();  // read one line
                System.out.println("Received from client: " + clientMessage);
                toClient.println("Hello from the server");
                toClient.close();
                fromClient.close();
                acceptedConnection.close();
            }catch(IOException ex){
                ex.printStackTrace();
            }
        }
    }

    public static void main(String[] args){
        ServerX serverX = new ServerX();
        try{
            serverX.run();
        }catch(IOException ex){
            ex.printStackTrace();
        }
    }
}

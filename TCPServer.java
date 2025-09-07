import java.io.*;
import java.net.*;

public class TCPServer {
    public static ServerSocket serverSocket;
    private static final int PORT = 9042;

    public static void main(String []args) {
        System.out.println("\n[INFO] Opening Server port.....");

        try {
            serverSocket = new ServerSocket(PORT);
        } catch (IOException e) {
            System.out.println("\n[ERROR] Unable to open port " + PORT);
            System.exit(1);
        }

        do {
            runServer();
        } while (true);
    }

    private static void runServer() {
        Socket link = null;

        try {
            link = serverSocket.accept();
            System.out.println("[INFO] Client connected: " + PORT);

            BufferedReader input = new BufferedReader( new InputStreamReader(link.getInputStream()));
            PrintWriter output = new PrintWriter(link.getOutputStream(), true);

            String in = input.readLine();
            int numMes = 0;

            while(!in.equals("Exit")) {
                numMes ++;
                System.out.println(numMes + " Messages received from Client");
                System.out.println("Message from client: " + in);
                output.println("Message no " + numMes + " has been received");
                in = input.readLine();
            }
        } catch (IOException e)
        { e.printStackTrace();}
        finally {
            try {
                System.out.println("\nClosing the server...");
                link.close();
                return;
            } catch(IOException e) {
                e.printStackTrace();
                System.exit(1);
            }
        }
    }
}
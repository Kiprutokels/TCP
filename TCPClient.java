import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;

public class TCPClient {
    private static InetAddress host;
    private static final int PORT = 9042;

    public static void main(String[] args) {
        try {
            host=InetAddress.getLocalHost();
        }
        catch (UnknownHostException e) {
            System.out.println("...could not get the host with such Address");
        }
        runClient();
    }
    private static void runClient() {
        Socket link = null;
        try {
            link = new Socket(host, PORT);

            BufferedReader input = new BufferedReader(new InputStreamReader(link.getInputStream()));
            PrintWriter output = new PrintWriter(link.getOutputStream(), true);
            BufferedReader Stdin = new BufferedReader(new InputStreamReader(System.in));

            String message, response;
            do {
                System.out.println("\nEnter a message to send:");
                message = Stdin.readLine();
                output.println(message);
                response = input.readLine();
                System.out.println("\nMessage received:" + response);
            }
            while (!message.equals("EXIT"));
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                link.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
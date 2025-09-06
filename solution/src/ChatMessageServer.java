import java.io.*;
import java.net.*;
import java.util.Scanner;

public class ChatMessageServer {

    public static void main(String[] args) {
        // Su dung try-with-resources de dam bao ServerSocket duoc dong tu dong
        try (ServerSocket serverSocket = new ServerSocket(9999)) {
            System.out.println("Server dang chay, cho client ket noi...");

            // Chap nhan ket noi tu client
            Socket socket = serverSocket.accept();
            System.out.println("Client da ket noi: " + socket);

            // Khai bao cac luong vao va ra
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            Scanner serverInput = new Scanner(System.in);

            // Thread de nhan tin nhan tu client mot cach doc lap
            Thread readerThread = new Thread(() -> {
                try {
                    String msg;
                    // Doc tin nhan tu client cho den khi ket noi bi dong
                    while ((msg = in.readLine()) != null) {
                        System.out.println(msg);
                    }
                } catch (IOException e) {
                    System.err.println("Loi khi doc du lieu tu client: " + e.getMessage());
                }
            });
            readerThread.start();

            // Vong lap de server co the gui tin nhan cho client
            String input;
            while (serverInput.hasNextLine()) {
                input = serverInput.nextLine();
                out.println("Server: " + input);
            }

        } catch (IOException e) {
            System.err.println("Loi ket noi server: " + e.getMessage());
        }
    }
}

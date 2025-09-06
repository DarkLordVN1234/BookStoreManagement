import java.io.*;
import java.net.*;
import java.util.Scanner;

public class ChatMessageClient {

    public static void main(String[] args) {
        // Su dung try-with-resources de dam bao Socket duoc dong tu dong
        try (Socket socket = new Socket("localhost", 9999)) {
            System.out.println("Ket noi thanh cong den server!");

            // Khai bao cac luong vao va ra
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            Scanner userInput = new Scanner(System.in);

            // Thread de nhan tin nhan tu server mot cach doc lap
            Thread readerThread = new Thread(() -> {
                try {
                    String msg;
                    // Doc tin nhan tu server cho den khi ket noi bi dong
                    while ((msg = in.readLine()) != null) {
                        System.out.println(msg);
                    }
                } catch (IOException e) {
                    System.err.println("Loi khi doc du lieu tu server: " + e.getMessage());
                }
            });
            readerThread.start();

            // Vong lap de client co the gui tin nhan cho server
            String input;
            while (userInput.hasNextLine()) {
                input = userInput.nextLine();
                out.println("Client: " + input);
            }

        } catch (IOException e) {
            System.err.println("Loi ket noi client: " + e.getMessage());
        }
    }
}

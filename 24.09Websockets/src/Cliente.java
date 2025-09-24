import java.net.*;
import java.io.*;
//import com.google.gson.*;


public class Cliente {
    public static void main(String[] args) throws Exception {



        Socket socket = new Socket("10.106.208.10", 12302);
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in));

        String msg;
        while (true) {
            System.out.print("Digite o JSON com os valores ou digite sair: ");
            msg = teclado.readLine();
            out.println(msg);

            String resposta = in.readLine();
            System.out.println("Servidor: " + resposta);

            if (msg.equalsIgnoreCase("sair")) break;
        }

        socket.close();
    }
}

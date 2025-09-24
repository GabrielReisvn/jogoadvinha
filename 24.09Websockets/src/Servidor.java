import java.net.*;
import java.io.*;

public class Servidor {
    public static void main(String[] args) throws Exception {
        ServerSocket servidor = new ServerSocket(12302);
        System.out.println("Servidor esperando...");

        Socket socket = servidor.accept();
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);

        String msg;
        while ((msg = in.readLine()) != null) {
            System.out.println("Cliente: " + msg);

            //{"acao":"divisao","a":10,"b":2}
            if (msg.contains("\"acao\":\"divisao\"")) {

                String numeros;
                numeros = msg.replaceAll("[^0-9]", " ").trim();
                String[] partes;
                partes = numeros.split("\\s+");

                int a, b;
                a = Integer.parseInt(partes[0]);
                b = Integer.parseInt(partes[1]);

                double total = a / b;
                out.println("Resultado : " + total);

            }

            //2___________________________________________________________________
            if (msg.contains("\"acao\":\"quadrado\"")) {

                String numeros;
                numeros = msg.replaceAll("[^0-9]", " ").trim();
                String[] partes;
                partes = numeros.split("\\s+");

                int a;
                a = Integer.parseInt(partes[0]);


                double total = a * a;
                out.println("Resultado : " + total);
            }
            //3___________________________________________________________________
            if (msg.contains("\"acao\":\"ola\"")) {

                String nome = msg.replaceAll("[^a-zA-Z]", " ").trim();
                String[] partes;
                partes = nome.split("\\s+");

                out.println("olá, " + partes[3] + " Seja Bem Vindo(a)");

            }
            //4___________________________________________________________________
            if (msg.contains("\"acao\":\"dobro\"")) {

                String numeros;
                numeros = msg.replaceAll("[^0-9]", " ").trim();
                String[] partes;
                partes = numeros.split("\\s+");

                int a;
                a = Integer.parseInt(partes[0]);


                double total = a * 2;
                out.println("Resultado : " + total);
            }

            //5___________________________________________________________________

            if (msg.contains("\"acao\":\"subtracao\"")) {

                String numeros;
                numeros = msg.replaceAll("[^0-9]", " ").trim();
                String[] partes;
                partes = numeros.split("\\s+");

                int a, b;
                a = Integer.parseInt(partes[0]);
                b = Integer.parseInt(partes[1]);

                double total = a - b;
                out.println("Resultado : " + total);

            }

            //6___________________________________________________________________

            if (msg.contains("\"acao\":\"resto\"")) {

                String numeros;
                numeros = msg.replaceAll("[^0-9]", " ").trim();
                String[] partes;
                partes = numeros.split("\\s+");

                int a, b;
                a = Integer.parseInt(partes[0]);
                b = Integer.parseInt(partes[1]);

                double total = a % b;
                out.println("Resultado : " + total);

            }

            //7___________________________________________________________________

            if (msg.contains("\"acao\":\"maiuscula\"")) {

                String nome = msg.replaceAll("[^a-zA-Z]", " ").trim();
                String nomeMaiusculo= nome.toUpperCase();
                String[] partes;
                partes = nomeMaiusculo.split("\\s+");

                out.println("Palavra convertido em Maiusculo " + partes[3]);

            }

            //8___________________________________________________________________
            if (msg.contains("\"acao\":\"minuscula\"")) {

                String nome = msg.replaceAll("[^a-zA-Z]", " ").trim();
                String nomeLowwer= nome.toLowerCase();
                String[] partes;
                partes = nomeLowwer.split("\\s+");


                out.println("Texto convertido em Minusculo " + partes[3]+partes[4]+partes[5]);

            }


            //9___________________________________________________________________
            if (msg.contains("\"acao\":\"inverter\"")) {

                String nomein= msg.replaceAll("[^a-zA-Z]", " ").trim();
                StringBuilder sb =new StringBuilder(nomein);
                sb.reverse();
                nomein= sb.toString();


                String[] partes;
                partes = nomein.split("\\s+");


                out.println("Palavra invertida " + partes[0]);

            }

            //10___________________________________________________________________

            if (msg.contains("\"acao\":\"boasvindas\"")) {

                String nome = msg.replaceAll("[^a-zA-Z0-9]", " ").trim();
                String[] partes;
                partes = nome.split("\\s+");

                out.println("olá, " + partes[3] + " Seja Bem Vindo(a)"+" Você tem " + partes[5]+ " Anos");
            }


            if (msg.equalsIgnoreCase("sair")) break;



        }
        socket.close();
        servidor.close();
    }
}

package tcp;

import java.net.*;
import java.io.*;

public class TCPTempClient {

    public static void main(String[] args) {
        Socket socket = null;

        try {
            int serverPort = 7896;
            socket = new Socket("localhost", serverPort);

            DataInputStream in =
                    new DataInputStream(socket.getInputStream());
            DataOutputStream out =
                    new DataOutputStream(socket.getOutputStream());

            BufferedReader userInput =
                    new BufferedReader(new InputStreamReader(System.in));

            // Leer mensaje del servidor
            System.out.println(in.readUTF());

            // Enviar opción
            int option = Integer.parseInt(userInput.readLine());
            out.writeInt(option);

            // Leer solicitud de valor
            System.out.println(in.readUTF());

            // Enviar temperatura
            double value = Double.parseDouble(userInput.readLine());
            out.writeDouble(value);

            // Recibir resultado
            String response = in.readUTF();
            System.out.println("Resultado: " + response);

            socket.close();

        } catch (Exception e) {
            System.out.println("Error en el cliente: " + e.getMessage());
        }
    }
}

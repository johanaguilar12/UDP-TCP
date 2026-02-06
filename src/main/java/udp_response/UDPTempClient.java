package udp_response;

import java.net.*;
import java.io.*;

public class UDPTempClient {

    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Uso: java UDPTempClient <celsius> <servidor>");
            return;
        }

        DatagramSocket socket = null;

        try {
            double celsius = Double.parseDouble(args[0]);

            if (celsius < -200 || celsius > 200) {
                System.out.println("Valor fuera de rango [-200, 200]");
                return;
            }

            socket = new DatagramSocket();
            InetAddress serverAddress = InetAddress.getByName(args[1]);

            byte[] data = args[0].getBytes();

            // Enviar solicitud
            DatagramPacket request = new DatagramPacket(
                    data, data.length, serverAddress, 6789);
            socket.send(request);

            // Recibir respuesta
            byte[] buffer = new byte[1024];
            DatagramPacket response =
                    new DatagramPacket(buffer, buffer.length);
            socket.receive(response);

            String result = new String(
                    response.getData(), 0, response.getLength());

            System.out.println("Respuesta del servidor: " + result);

        } catch (Exception e) {
            System.out.println("Error en el cliente: " + e.getMessage());
        } finally {
            if (socket != null) socket.close();
        }
    }
}

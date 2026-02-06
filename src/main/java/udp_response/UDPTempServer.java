package udp_response;

import java.net.*;
import java.io.*;

public class UDPTempServer {

    public static void main(String[] args) {
        DatagramSocket socket = null;

        try {
            socket = new DatagramSocket(6789);
            byte[] buffer = new byte[1024];

            System.out.println("Servidor UDP activo");
            while (true) {
                // Recibir solicitud
                DatagramPacket request =
                        new DatagramPacket(buffer, buffer.length);
                socket.receive(request);

                String data = new String(
                        request.getData(), 0, request.getLength());

                String responseMessage;

                try {
                    double celsius = Double.parseDouble(data);

                    if (celsius < -200 || celsius > 200) {
                        responseMessage = "Valor fuera de rango [-200, 200]";
                    } else {
                        double fahrenheit = (celsius*9/5)+32;
                        responseMessage = String.format(
                                "%.2f °C = %.2f °F",
                                celsius, fahrenheit);
                    }

                } catch (NumberFormatException e) {
                    responseMessage = "Entrada no válida";
                }

                // Enviar respuesta
                byte[] responseData = responseMessage.getBytes();
                DatagramPacket response = new DatagramPacket(
                        responseData,
                        responseData.length,
                        request.getAddress(),
                        request.getPort()
                );

                socket.send(response);
            }

        } catch (IOException e) {
            System.out.println("Error en el servidor: " + e.getMessage());
        } finally {
            if (socket != null) socket.close();
        }
    }
}

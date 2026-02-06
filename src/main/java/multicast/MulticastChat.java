package multicast;

import java.net.*;
import java.io.*;

public class MulticastChat{

    public static void main(String[] args) {

        String groupAddress = "228.5.6.7";
        int port = 6789;
        MulticastSocket socket = null;

        try {
            InetAddress group = InetAddress.getByName(groupAddress);
            socket = new MulticastSocket(port);

            // Unirse al grupo
            socket.joinGroup(group);
            System.out.println("Unido al grupo multicast " + groupAddress);

            // Hilo para recibir mensajes
            MulticastSocket finalSocket = socket;
            Thread receiver = new Thread(() -> {
                try {
                    byte[] buffer = new byte[1024];
                    while (true) {
                        DatagramPacket packet =
                                new DatagramPacket(buffer, buffer.length);
                        finalSocket.receive(packet);
                        String msg = new String(
                                packet.getData(), 0, packet.getLength());
                        System.out.println("Mensaje recibido: " + msg);
                    }
                } catch (IOException e) {
                    System.out.println("Recepción finalizada");
                }
            });

            receiver.start();

            // Enviar mensajes escritos por el usuario
            BufferedReader userInput =
                    new BufferedReader(new InputStreamReader(System.in));

            while (true) {
                String message = userInput.readLine();
                if (message.equalsIgnoreCase("exit")) break;

                byte[] data = message.getBytes();
                DatagramPacket packet =
                        new DatagramPacket(data, data.length, group, port);
                socket.send(packet);
            }

            // Salir del grupo
            socket.leaveGroup(group);
            socket.close();

        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}


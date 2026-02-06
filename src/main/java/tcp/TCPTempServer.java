package tcp;

import java.net.*;
import java.io.*;

public class TCPTempServer {

    public static void main(String[] args) {
        try {
            int serverPort = 7896;
            ServerSocket listenSocket = new ServerSocket(serverPort);
            System.out.println("Servidor TCP activo en el puerto " + serverPort);

            while (true) {
                Socket clientSocket = listenSocket.accept();
                new Connection(clientSocket);
            }

        } catch (IOException e) {
            System.out.println("Listen: " + e.getMessage());
        }
    }
}

class Connection extends Thread {

    DataInputStream in;
    DataOutputStream out;
    Socket clientSocket;

    public Connection(Socket aClientSocket) {
        try {
            clientSocket = aClientSocket;
            in = new DataInputStream(clientSocket.getInputStream());
            out = new DataOutputStream(clientSocket.getOutputStream());
            this.start();
        } catch (IOException e) {
            System.out.println("Connection: " + e.getMessage());
        }
    }

    public void run() {
        try {
            // Preguntar tipo de conversión
            out.writeUTF("Seleccione conversion:\n1) Celsius a Fahrenheit\n2) Fahrenheit a Celsius");
            int option = in.readInt();

            // Solicitar valor
            out.writeUTF("Ingrese el valor de temperatura:");
            double value = in.readDouble();

            double result;
            String response;

            if (option == 1) {
                result = (value * 9 / 5) + 32;
                response = value + " °C = " + result + " °F";
            } else if (option == 2) {
                result = (value - 32) * 5 / 9;
                response = value + " °F = " + result + " °C";
            } else {
                response = "Opcion invalida";
            }

            // Enviar resultado
            out.writeUTF(response);

            clientSocket.close();

        } catch (EOFException e) {
            System.out.println("EOF: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("IO: " + e.getMessage());
        }
    }
}

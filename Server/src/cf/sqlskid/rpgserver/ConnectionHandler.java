package cf.sqlskid.rpgserver;

import cf.sqlskid.rpgserver.client.Client;
import cf.sqlskid.rpgserver.client.ClientHandler;

import javax.net.ssl.SSLServerSocket;
import javax.net.ssl.SSLServerSocketFactory;
import javax.net.ssl.SSLSocket;
import java.net.ServerSocket;
import java.net.Socket;

public class ConnectionHandler extends Thread{

    private ServerSocket serverSocket;

    public void run(){
        try{
            serverSocket = new ServerSocket(Server.instance.port);
            System.out.println("Connection handler started at port " + Server.instance.port);
            while (true)
            {
                Socket socket = serverSocket.accept();
                System.out.println("Socket connected");
                Client client = new Client(socket);
                Server.instance.clientList.add(client);
                new ClientHandler(client).start();
            }
        }
        catch (Exception e){
            e.printStackTrace();
        }


    }

}

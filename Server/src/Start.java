import cf.sqlskid.rpgserver.Server;

import java.io.IOException;
import java.util.Scanner;

public class Start {



    public static void main(String[] args)
    {

        Server server = null;
        try {
            server = new Server(7900);
            server.start();
        } catch (Exception e) {
            e.printStackTrace();
        }

        Scanner sc = new Scanner(System.in);
        while(sc.hasNextLine()) {
            String text = sc.nextLine();
            if(text.equals("stop")){
                server.stopServer();
            }
            if(text.equals("save")){
                try {
                    server.clientDataManager.saveJsonData();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

        }
    }

}

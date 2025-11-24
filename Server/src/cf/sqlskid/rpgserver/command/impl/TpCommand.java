package cf.sqlskid.rpgserver.command.impl;

import cf.sqlskid.rpgserver.Server;
import cf.sqlskid.rpgserver.client.Client;
import cf.sqlskid.rpgserver.command.Command;

public class TpCommand extends Command {
    public TpCommand() {
        super("teleport", true);
    }

    @Override
    public void execute(Client client, String[] args) {
        if(args.length == 3){
            int x = Integer.parseInt(args[1]);
            int y = Integer.parseInt(args[2]);

            client.player.setPos(x,y);
        }
        if(args.length == 2){
            String name = args[1];
            if(name != null){
                Client c = Server.instance.getClientByName(name);
                if(c != null){
                  client.player.setPos(c.player.x, c.player.y);
                }
            }
        }
    }
}

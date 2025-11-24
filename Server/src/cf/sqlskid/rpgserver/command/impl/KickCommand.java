package cf.sqlskid.rpgserver.command.impl;

import cf.sqlskid.rpgserver.Server;
import cf.sqlskid.rpgserver.client.Client;
import cf.sqlskid.rpgserver.command.Command;

public class KickCommand extends Command {

    public KickCommand() {
        super("kick", true);
    }

    @Override
    public void execute(Client client, String[] args) {
        if(args.length == 2){
            String name = args[1];
            if(name != null){
                Client c = Server.instance.getClientByName(name);
                if(c != null){
                    c.disconnect();
                }
            }
        }
    }
}

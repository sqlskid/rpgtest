package cf.sqlskid.rpgserver.command.impl;

import cf.sqlskid.rpgserver.Server;
import cf.sqlskid.rpgserver.client.Client;
import cf.sqlskid.rpgserver.command.Command;
import cf.sqlskid.rpgserver.command.CommandManager;
import cf.sqlskid.rpgserver.util.HashUtil;
import me.hideri.ext.server.packet.HeaderStorage;
import me.hideri.ext.server.packet.Packet;
import me.hideri.ext.server.packet.impl.ChatPacket;

public class RegisterCommand extends Command {

    public RegisterCommand() {
        super("register", true);
    }

    @Override
    public void execute(Client client, String[] args) {
        if(args.length > 2){
            String user = args[1];
            String pass = HashUtil.MD5(args[2]);

            if(Server.instance.clientDataManager.register(user, pass)){
                respond(client, "Successfully registered " + user + "!");
            }
            else
            {
                respond(client, "Failed to register " + user + "!");
            }
        }
    }
}

package cf.sqlskid.rpgserver.command.impl;

import cf.sqlskid.rpgserver.Server;
import cf.sqlskid.rpgserver.client.Client;
import cf.sqlskid.rpgserver.command.Command;
import me.hideri.ext.server.packet.HeaderStorage;
import me.hideri.ext.server.packet.Packet;
import me.hideri.ext.server.packet.impl.ChatPacket;

public class GiveCommand extends Command {

    public GiveCommand() {
        super("give", true);
    }

    @Override
    public void execute(Client client, String[] args)
    {
        if (args.length > 2)
        {
            int id = Integer.parseInt(args[1]);
            int amount = Integer.parseInt(args[2]);

            if(args.length > 3){
                String who = String.valueOf(args[3]);

                if(Server.instance.getClientByName(who) != null) {
                    Server.instance.getClientByName(who).inventory.addItem(id, amount);
                    respond(client, "Giving " + who + " " + id + " with amount of " + amount);
                }
                return;
            }

            client.inventory.addItem(id, amount);
            respond(client, "Giving yourself " + id + " with amount of " + amount);
        }
    }
}

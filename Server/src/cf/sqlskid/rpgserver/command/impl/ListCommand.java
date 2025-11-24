package cf.sqlskid.rpgserver.command.impl;

import cf.sqlskid.rpgserver.Server;
import cf.sqlskid.rpgserver.client.Client;
import cf.sqlskid.rpgserver.command.Command;

import java.util.StringJoiner;

public class ListCommand extends Command {

    public ListCommand() {
        super("list", false);
    }

    @Override
    public void execute(Client client, String[] args) {
        StringJoiner fullString = new StringJoiner(" , ");

        for(Client c: Server.instance.clientList) {
            fullString.add(c.getName());
        }
        respond(client,"Online clients: " + fullString);
    }
}

package cf.sqlskid.rpgserver.command.impl;

import cf.sqlskid.rpgserver.Server;
import cf.sqlskid.rpgserver.client.Client;
import cf.sqlskid.rpgserver.command.Command;

public class SaveCommand extends Command {

    public SaveCommand() {
        super("save", true);
    }

    @Override
    public void execute(Client client, String[] args) {
        try {
            Server.instance.clientDataManager.saveJsonData();
            respond(client,"Successfully saved!");
        } catch (Exception e) {
            respond(client, "Error! Check console!");
            e.printStackTrace();
        }
    }
}

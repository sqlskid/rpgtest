package cf.sqlskid.rpgserver.command;

import cf.sqlskid.rpgserver.client.Client;
import cf.sqlskid.rpgserver.command.impl.*;

import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class CommandManager {

    public List<Command> commandList = new ArrayList<>();

    public CommandManager(){
        commandList.add(new GiveCommand());
        commandList.add(new RegisterCommand());
        commandList.add(new SaveCommand());
        commandList.add(new TpCommand());
        commandList.add(new KickCommand());
        commandList.add(new ListCommand());
        commandList.add(new ShopCommand());
    }

    public void execute(Client client, String text)
    {
        text = text.substring(1);
        String commandName = text.split(" ")[0];
        text = text.substring(commandName.length());
        String[] args = text.split(" ");
        for(Command command: commandList){
            if(command.name.equalsIgnoreCase(commandName)){
                if(!command.isAdminOnly() || (client.player.getName().equals("sqlskid") || client.player.getName().equals("Hideri"))){
                    command.execute(client,args);
                }
            }
        }
    }

}

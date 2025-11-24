package main;

import cf.sqlskid.game.Game;

public class Start {

    public static void main(String[] args)
    {

        Game game = new Game();

        if(args.length > 0){
            if(args[0].contains("-localhost")){
                game.localGame = true;
            }
        }

        game.start();
    }

}

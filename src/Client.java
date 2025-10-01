import Games_ConcreteImplementor.*;
import Games_RefinedAbstraction.*;

public class Client {

    public void run() {

        Game rpg = new RPGGame("Elden Ring", "Open-world action RPG", 60, "Warrior");
        Game platformer = new PlatformerGame("Celeste", "Precision platformer", 20, 8);
        Game gacha = new GachaGame("Genshin", "Action RPG with gacha", 0, 10);


        AbstractGame singleRpg = new SinglePlayer(rpg);
        AbstractGame coopPlatformer = new MultiPlayer(platformer, 2);
        AbstractGame multiplayerGacha = new MultiPlayer(gacha, 4);


        singleRpg.startGame();
        singleRpg.endGame();

        coopPlatformer.startGame();
        coopPlatformer.endGame();

        multiplayerGacha.startGame();
        multiplayerGacha.endGame();
    }
}



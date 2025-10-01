package Games_RefinedAbstraction;

import Games_ConcreteImplementor.Game;

public class MultiPlayer extends AbstractGame{
    int players;

    public MultiPlayer(Game game, int players) {
        super(game);
        this.players = players;
    }
    public int getPlayers() {
        return players;
    }
    @Override
    public void startGame(){
        System.out.println("Multiplayer starting game");
        super.startGame();
    }
    @Override
    public void endGame(){
        System.out.println("Multiplayer ending game");
        super.endGame();
    }
}

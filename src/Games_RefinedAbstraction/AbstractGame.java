package Games_RefinedAbstraction;
import Games_ConcreteImplementor.Game;


public abstract class AbstractGame {
    Game game;
    public AbstractGame(Game game) {
        this.game = game;
    }
    public Game getGame() {
        return game;
    }
    public String getName(){
        return game.getName();
    }
    public String getDescription(){
        return game.getDescription();
    }
    public int getPrice(){
        return game.getPrice();
    }
    public void startGame(){
        game.startGame();
    }
    public void endGame(){
        game.endGame();
    }

}

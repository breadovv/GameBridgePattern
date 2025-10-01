package Games_RefinedAbstraction;

import Games_ConcreteImplementor.Game;

public class SinglePlayer extends AbstractGame{
    public SinglePlayer(Game game) {
        super(game);
    }
    @Override
    public void startGame(){
        System.out.println("Single player starting game");
        super.startGame();
    }
    @Override
    public void endGame(){
        System.out.println("Single player ending game");
        super.endGame();
    }
}

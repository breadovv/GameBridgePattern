package Games_ConcreteImplementor;

public interface Game {
    String getName();
    String getDescription();
    int getPrice();

    void startGame();
    void endGame();

}

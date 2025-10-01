package Games_ConcreteImplementor;

public class GachaGame implements Game {
    String name;
    String description;
    int pulls;
    int Price;


    public GachaGame(String name,String description,int price,int pulls){
        this.name=name;
        this.description=description;
        this.Price=price;
        this.pulls=pulls;
    }
    @Override
    public String getName(){
        return name;
    }
    @Override
    public String getDescription(){
        return description;
    }
    public int getPulls(){
        return pulls;
    }
    @Override
    public int getPrice(){
        return Price;
    }

    @Override
    public void startGame(){

        System.out.println("Launching Gacha: " + name
                + " | You have " + pulls + " pulls "
                + " | Price: $" + Price
                + " | About this game: " + description);
    }
    @Override
    public void endGame(){
        System.out.println("Gacha Games_ConcreteImplementor.Game has been ended");
    }


}

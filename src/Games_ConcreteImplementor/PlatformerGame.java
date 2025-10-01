package Games_ConcreteImplementor;

public class PlatformerGame implements Game {
    String name;
    String description;
    int levels;
    int Price;


    public PlatformerGame(String name,String description,int price,int levels){
        this.name=name;
        this.description=description;
        this.Price=price;
        this.levels=levels;
    }
    @Override
    public String getName(){
        return name;
    }
    @Override
    public String getDescription(){
        return description;
    }
    public int getLevels(){
        return levels;
    }
    @Override
    public int getPrice(){
        return Price;
    }

    @Override
    public void startGame(){

        System.out.println("Launching Platformer: " + name
                + " | You have " + levels + " levels left"
                + " | Price: $" + Price
                + " | About this game: " + description);
    }
    @Override
    public void endGame(){
        System.out.println("Platformer Games_ConcreteImplementor.Game has been ended");
    }


}

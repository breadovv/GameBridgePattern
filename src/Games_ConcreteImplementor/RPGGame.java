package Games_ConcreteImplementor;

public class RPGGame implements Game {
    String name;
    String description;
    String MainCharacterrole;
    int Price;


    public RPGGame(String name,String description,int price,String MainCharacterrole){
        this.name=name;
        this.description=description;
        this.Price=price;
        this.MainCharacterrole=MainCharacterrole;
    }
    @Override
    public String getName(){
        return name;
    }
    @Override
    public String getDescription(){
        return description;
    }
    public String getMainCharacterrole(){
        return MainCharacterrole;
    }
    @Override
    public int getPrice(){
        return Price;
    }

    @Override
    public void startGame(){

        System.out.println("Launching RPG: " + name
                + " | Your role is " + MainCharacterrole
                + " | Price: $" + Price
                + " | About this game: " + description);
    }
    @Override
    public void endGame(){
        System.out.println("RPG Games_ConcreteImplementor.Game has been ended");
    }


}

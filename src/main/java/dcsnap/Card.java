package dcsnap;

import dcsnap.ability.Ability;
import dcsnap.model.Game;

public class Card implements Target {
    private final String name;
    private final int basePower;
    private final int baseCost;
    private int power;
    private int cost;
    private Ability ability;

    public Card(String name,int power,int cost,Ability ability){
        this.name = name;
        this.power = power;
        this.cost = cost;
        this.basePower = power;
        this.baseCost = cost;
        this.ability = ability;
    }

    public String getName(){
        return name;
    }

    public int getBaseCost() {

        return baseCost;
    }

    public int getBasePower()
    {
        return basePower;
    }

    public int getCost() {
        return cost;
    }

    public int getPower() {
        return power;
    }

    public Ability getAbility() {
        return ability;
    }

    public void setCost(int cost) {
        this.cost = cost;
    }

    public void setAbility(Ability ability) {

        this.ability = ability;
    }

    public void setPower(int power) {
        this.power = power;
    }

    public void activate(Game game){
        ability.activate(game,this);
    }
}

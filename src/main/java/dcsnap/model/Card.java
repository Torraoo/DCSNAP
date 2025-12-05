package dcsnap.model;

import dcsnap.ability.Ability;
import dcsnap.ability.TriggerType;

import java.util.List;


public class Card implements Target {
    private final String name;
    private final String description;
    private final int basePower;
    private final int baseCost;
    private int power;
    private int cost;
    private int ongoingPower = 0;
    private List<Ability> abilities;
    private boolean revealed = false;

    public boolean isRevealed() {
        return revealed;
    }

    public void setRevealed(boolean revealed) {
        this.revealed = revealed;
    }

    public Card(String name,String description,int power,int cost,Ability ability){
        this.name = name;
        this.description = description;
        this.power = power;
        this.cost = cost;
        this.basePower = power;
        this.baseCost = cost;
        this.abilities = List.of(ability);
    }

    public Card(String name,String description, int power,int cost,List<Ability> ability){
        this.name = name;
        this.description = description;
        this.power = power;
        this.cost = cost;
        this.basePower = power;
        this.baseCost = cost;
        this.abilities = ability;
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
        return power + ongoingPower;
    }

    public int getPowerWithoutOngoing(){
        return power;
    }

    public int getOngoingPower(){
        return ongoingPower;
    }

    public List<Ability> getAbilities() {
        return abilities;
    }

    public void setCost(int cost) {
        this.cost = cost;
    }

    public void setOngoingPower(int power){
        ongoingPower = power;
    }

    public void setAbility(Ability ability) {

        this.abilities = List.of(ability);
    }

    public void setPower(int power) {
        this.power = power;
    }

    public void activate(Game game) {
        activate(game,TriggerType.ON_REVEAL);
    }


    public void activate(Game game, TriggerType type) {
        for (Ability ability : abilities) {
            ability.activate(game, this, type);
        }
    }


    public String getDescription() {
        return description;
    }

    public void resetOngoing() {
        ongoingPower = 0;
    }
}

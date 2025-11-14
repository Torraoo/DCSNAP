public class Card {
    private int basePower;
    private int baseCost;
    private int power;
    private int cost;

    public Card(int power,int cost){
        this.power = power;
        this.cost = cost;
        this.basePower = power;
        this.baseCost = cost;
    }


    public int getBaseCost() {
        return baseCost;
    }

    public int getBasePower() {
        return basePower;
    }

    public int getCost() {
        return cost;
    }

    public int getPower() {
        return power;
    }
}

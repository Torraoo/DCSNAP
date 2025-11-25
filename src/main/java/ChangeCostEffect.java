public class ChangeCostEffect implements Effect {
    private ChangeType type;
    private int ammount;
    public ChangeCostEffect(ChangeType type, int ammount){
        this.type = type;
        this.ammount = ammount;
    }

    @Override
    public void activate(Game game, Card card, Target target) {
        int newCost;

        if (type == ChangeType.SET) {
            newCost = ammount;
        } else if (type == ChangeType.ADD) {
            newCost = card.getCost() + ammount;
        } else {
            newCost = card.getCost() * ammount;
        }

        newCost = Math.max(0, Math.min(6, newCost));

        card.setCost(newCost);
    }
}


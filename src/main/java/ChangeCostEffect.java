public class ChangeCostEffect implements Effect {
    private ChangeType type;
    private int ammount;
    public ChangeCostEffect(ChangeType type, int ammount){
        this.type = type;
        this.ammount = ammount;
    }
    @Override
    public void activate(Card card) {
        int ammount = this.ammount >= 0 ? this.ammount : 0;
        if (type == ChangeType.SET){
            card.setCost(ammount);
        } else if (type == ChangeType.ADD){
            card.setCost(card.getCost()+ammount);
        }else {
            card.setCost(card.getCost()*ammount);
        }
    }
}


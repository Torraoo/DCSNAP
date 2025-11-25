package dcsnap;

public class ChangePowerEffect implements Effect{
    private ChangeType type;
    private int ammount;
    public ChangePowerEffect(ChangeType type, int ammount){
        this.type = type;
        this.ammount = ammount;
    }
    @Override
    public void activate(Card card) {
        if (type == ChangeType.SET){
            card.setPower(ammount);
        } else if (type == ChangeType.ADD){
            card.setPower(card.getPower()+ammount);
        }else {
            card.setPower(card.getPower()*ammount);
        }
    }
}

package dcsnap;

public class UserAction {

    private final UserActionType type;
    private final int handIndex;
    private final int locationIndex;

    public UserAction(UserActionType type, int handIndex, int locationIndex) {
        this.type = type;
        this.handIndex = handIndex;
        this.locationIndex = locationIndex;
    }

    public static UserAction playCard(int handIndex, int locationIndex) {
        return new UserAction(UserActionType.PLAY_CARD, handIndex, locationIndex);
    }

    public static UserAction endTurn() {
        return new UserAction(UserActionType.END_TURN, -1,-1);
    }

    public static UserAction quit() {
        return new UserAction(UserActionType.QUIT, -1,-1);
    }


    public UserActionType getType() {
        return type;
    }

    public int getHandIndex() {
        return handIndex;
    }

    public int getLocationIndex() {
        return locationIndex;
    }
}

package dcsnap;

public class UserAction {

    private final UserActionType type;
    private final NavigationType navType;
    private final int delta;
    private final int handIndex;
    private final int locationIndex;

    private UserAction(UserActionType type, NavigationType navType, int delta, int handIndex, int locationIndex) {
        this.type = type;
        this.navType = navType;
        this.delta = delta;
        this.handIndex = handIndex;
        this.locationIndex = locationIndex;
    }


    public static UserAction playCard(int handIndex, int locationIndex) {
        return new UserAction(UserActionType.PLAY_CARD,null, 0, handIndex, locationIndex);
    }

    public static UserAction endTurn() {
        return new UserAction(UserActionType.END_TURN, null, 0, -1,-1);
    }

    public static UserAction quit() {
        return new UserAction(UserActionType.QUIT, null, 0, -1,-1);
    }


    public UserActionType getType() {
        return type;
    }

    public NavigationType getNavigationType() { return navType; }

    public int getDelta() { return delta; }

    public int getHandIndex() {
        return handIndex;
    }

    public int getLocationIndex() {
        return locationIndex;
    }
}

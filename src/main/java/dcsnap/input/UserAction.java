package dcsnap.input;

public class UserAction {

    private final UserActionType type;
    private final NavigationType navigationType;
    private final int delta;
    private final int handIndex;
    private final int locationIndex;

    private UserAction(UserActionType type,
                       NavigationType navigationType,
                       int delta,
                       int handIndex,
                       int locationIndex) {
        this.type = type;
        this.navigationType = navigationType;
        this.delta = delta;
        this.handIndex = handIndex;
        this.locationIndex = locationIndex;
    }

    public static UserAction playCard(int handIndex, int locationIndex) {
        return new UserAction(UserActionType.PLAY_CARD, null, 0, handIndex, locationIndex);
    }

    public static UserAction endTurn() {
        return new UserAction(UserActionType.END_TURN, null, 0, -1, -1);
    }

    public static UserAction surrender() {
        return new UserAction(UserActionType.SURRENDER, null, 0, -1, -1);
    }

    public static UserAction navigateLocation(int delta) {
        return new UserAction(UserActionType.NAVIGATION, NavigationType.LOCATION, delta, -1, -1);
    }

    public static UserAction navigateHand(int delta) {
        return new UserAction(UserActionType.NAVIGATION, NavigationType.HAND, delta, -1, -1);
    }

    public static UserAction undo() {
        return new UserAction(UserActionType.UNDO, null, 0, -1, -1);
    }

    public UserActionType getType() {
        return type;
    }

    public NavigationType getNavigationType() {
        return navigationType;
    }

    public int getDelta() {
        return delta;
    }

    public int getHandIndex() {
        return handIndex;
    }

    public int getLocationIndex() {
        return locationIndex;
    }
}
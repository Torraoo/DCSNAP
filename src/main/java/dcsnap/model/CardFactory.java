package dcsnap.model;

import java.util.List;

import dcsnap.ability.Ability;
import dcsnap.ability.ChangeType;
import dcsnap.ability.effect.*;
import dcsnap.ability.targeting.*;

public class CardFactory {

    public static Card createSuperman() {
        Effect effect = new ChangePowerEffect(ChangeType.ADD, 2);
        TargetSelector selector = new AllCardsTargetSelector();
        TargetCondition condition = new AlwaysTrueTargetCondition();
        Ability ability = new Ability(effect, "Increase power of all cards by 2", selector, condition);
        return new Card("Superman", 1, 0, ability);
    }

    public static Card createHulk() {
        Effect effect = new ChangePowerEffect(ChangeType.ADD, 6);
        Ability ability = new Ability(effect, "Gains +6 power", new SelectSelf(), new AlwaysTrueTargetCondition());
        return new Card("Hulk", 6, 12, ability);
    }

    public static Card createFlash() {
        Effect effect = new ChangeCostEffect(ChangeType.ADD, -1);
        Ability ability = new Ability(effect, "Reduce cost of your cards by 1", new MySideTargetSelector(), new AlwaysTrueTargetCondition());
        return new Card("Flash", 2, 3, ability);
    }

    public static Card createBatman() {
        Effect effect = new ChangePowerEffect(ChangeType.ADD, 2);
        Ability ability = new Ability(effect, "Give +2 power to allies here", new MySideLocationTargetSelector(), new AlwaysTrueTargetCondition());
        return new Card("Batman", 3, 4, ability);
    }

    public static Card createJoker() {
        Effect effect1 = new DestroyEffect();
        Effect effect2 = new ChangePowerEffect(ChangeType.ADD,2);
        Ability ability = new Ability(List.of(effect1,effect2), "Destroy a random enemy card", new MySideLocationTargetSelector(), new AlwaysTrueTargetCondition());
        return new Card("Joker", 4, 3, ability);
    }

    public static Card createWonderWoman() {
        Ability ability = new Ability(new ChangePowerEffect(ChangeType.MULTIPLY,2), "Double ally power here", new MySideLocationTargetSelector(), new AlwaysTrueTargetCondition());
        return new Card("Wonder Woman", 5, 5, ability);
    }

}

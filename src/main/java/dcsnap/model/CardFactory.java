package dcsnap.model;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;

import dcsnap.ability.Ability;
import dcsnap.ability.ChangeType;
import dcsnap.ability.effect.*;
import dcsnap.ability.targeting.*;

public class CardFactory {



    public static Card createJoker() {
        Effect effect1 = new DestroyEffect();
        Effect effect2 = new ChangePowerEffect(ChangeType.MULTIPLY,2);
        Ability ability = new Ability(effect1, new MySideLocationTargetSelector(), new NotItselfTargetCondition());
        Ability ability1 = new Ability(effect2, new SelectSelf(),new AlwaysTrueTargetCondition());
        List<Ability> abilities = List.of(ability1,ability);
        return new Card("Joker", "Destroy each card here +2 power for each" ,4, 3, abilities);
    }



}

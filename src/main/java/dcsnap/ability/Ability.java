package dcsnap.ability;

import dcsnap.ability.effect.*;
import dcsnap.ability.targeting.condition.AlwaysTrueTargetCondition;
import dcsnap.ability.targeting.condition.TargetCondition;
import dcsnap.ability.targeting.filter.NoFilter;
import dcsnap.ability.targeting.filter.TargetFilter;
import dcsnap.ability.targeting.selector.SelectSelf;
import dcsnap.ability.targeting.selector.TargetSelector;
import dcsnap.model.*;

import java.util.ArrayList;
import java.util.List;

public class Ability {
    private final Effect effect;
    private final TargetCondition targetCondition;
    private final TargetSelector targetSelector;
    private final TargetFilter targetFilter;
    private final TriggerType triggerType;


    public Ability(Effect effect, TargetSelector targetSelector,TargetCondition targetCondition,TargetFilter targetFilter,TriggerType triggerType){

        this.effect = effect != null ? effect : new ChangePowerEffect(ChangeType.MULTIPLY,1);
        this.targetSelector = targetSelector != null ? targetSelector : new SelectSelf();

        this.targetCondition = targetCondition != null ? targetCondition : new AlwaysTrueTargetCondition();

        this.targetFilter = targetFilter != null ? targetFilter : new NoFilter();

        this.triggerType = triggerType != null ? triggerType : TriggerType.ON_REVEAL;
    }





    public TriggerType getTriggerType() {
        return triggerType;
    }
    public Effect getEffect() {
        return effect;
    }


    public void activate(Game game,Card card){
       activate(game,card,TriggerType.ON_REVEAL);
    }

    public void activate(Game game, Card card, TriggerType type) {

        if (type == TriggerType.ON_GOING) {
            applyOngoing(game, card);
            return;
        }

        if (type != triggerType) return;

        List<Target> targets = targetFilter.filter(game,targetSelector.selectTargets(game, card));
        for (Target target : targets) {
            if (!targetCondition.matches(game, card, target)) continue;
            effect.activate(game, card, target);
        }
    }

    private void applyOngoing(Game game, Card card) {
        if (triggerType != TriggerType.ON_GOING) return;

        List<Target> aftercond = new ArrayList<>();

        for (Target t: targetSelector.selectTargets(game,card)){
            if (targetCondition.matches(game, card, t)) {
                aftercond.add(t);
            }
        }

        List<Target> targets = targetFilter.filter(game, aftercond);

        for (Target t : targets) {

            effect.applyOngoing(game, card, t);

        }
    }

    public static final Ability NO_ABILITY = AbilityBuilder.with(new ChangePowerEffect(ChangeType.MULTIPLY,1)).build();

}

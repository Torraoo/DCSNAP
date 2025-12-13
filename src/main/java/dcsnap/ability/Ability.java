package dcsnap.ability;

import dcsnap.ability.effect.*;
import dcsnap.ability.targeting.condition.AlwaysTrueTargetCondition;
import dcsnap.ability.targeting.condition.TargetCondition;
import dcsnap.ability.targeting.filter.NoFilter;
import dcsnap.ability.targeting.filter.TargetFilter;
import dcsnap.ability.targeting.selector.SelectSelf;
import dcsnap.ability.targeting.selector.TargetSelector;
import dcsnap.model.*;

import java.util.List;

public class Ability {
    private final Effect effect;
    private final TargetCondition targetCondition;
    private final TargetSelector targetSelector;
    private final TargetFilter targetFilter;
    private final TriggerType triggerType;



   public Ability(Effect effect, TargetSelector targetSelector,TargetCondition targetCondition, TargetFilter targetFilter){ // by default abilities are on reveal
        this.effect = effect;
        this.targetSelector = targetSelector;
        this.targetCondition = targetCondition;
        this.targetFilter = targetFilter;
        this.triggerType = TriggerType.ON_REVEAL;
    }

    public Ability(Effect effect, TargetSelector targetSelector,TargetCondition targetCondition,TargetFilter targetFilter,TriggerType triggerType){
        this.effect = effect;
        this.targetSelector = targetSelector;
        this.targetCondition = targetCondition;
        this.targetFilter = targetFilter;
        this.triggerType = triggerType;
    }

    public Ability(Effect effect, TargetSelector targetSelector,TargetCondition targetCondition){ // by default abilities are on reveal
        this.effect = effect;
        this.targetSelector = targetSelector;
        this.targetCondition = targetCondition;
        this.targetFilter = new NoFilter();
        this.triggerType = TriggerType.ON_REVEAL;
    }

    public Ability(Effect effect, TargetSelector targetSelector,TargetCondition targetCondition,TriggerType triggerType){
        this.effect = effect;
        this.targetSelector = targetSelector;
        this.targetCondition = targetCondition;
        this.targetFilter = new NoFilter();
        this.triggerType = triggerType;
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

        for (Target t : targetSelector.selectTargets(game, card)) {
            if (targetCondition.matches(game, card, t)) {
                effect.applyOngoing(game, card, t);
            }
        }
    }

    public static final Ability NO_ABILITY =
            new Ability(
                    new ChangeCostEffect(ChangeType.MULTIPLY,1),
                    new SelectSelf(),
                    new AlwaysTrueTargetCondition()
            );

}

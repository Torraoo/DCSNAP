package dcsnap.ability;

import dcsnap.ability.effect.Effect;
import dcsnap.ability.targeting.condition.TargetCondition;
import dcsnap.ability.targeting.filter.TargetFilter;
import dcsnap.ability.targeting.selector.TargetSelector;

public class AbilityBuilder {

    private Effect effect;
    private TargetSelector selector;
    private TargetCondition condition;
    private TargetFilter filter;
    private TriggerType trigger;

    private AbilityBuilder(Effect effect) {
        this.effect = effect;
    }


    public static AbilityBuilder with(Effect effect) {
        return new AbilityBuilder(effect);
    }


    public AbilityBuilder selector(TargetSelector selector) {
        this.selector = selector;
        return this;
    }

    public AbilityBuilder condition(TargetCondition condition) {
        this.condition = condition;
        return this;
    }

    public AbilityBuilder filter(TargetFilter filter) {
        this.filter = filter;
        return this;
    }

    public AbilityBuilder trigger(TriggerType trigger) {
        this.trigger = trigger;
        return this;
    }


    public Ability build() {
        return new Ability(
                effect,
                selector,
                condition,
                filter,
                trigger
        );
    }
}

package dcsnap.model;

import java.util.List;

import dcsnap.ability.*;
import dcsnap.ability.effect.*;
import dcsnap.ability.targeting.condition.*;
import dcsnap.ability.targeting.filter.HighestCostFilter;
import dcsnap.ability.targeting.filter.LowestCostFilter;
import dcsnap.ability.targeting.filter.RandomNFilter;
import dcsnap.ability.targeting.selector.*;
import dcsnap.stats.StatType;

public class CardFactory {


    public static Card createPlasticMan() {
        Ability move = AbilityBuilder.with(new MoveEffect())
                .selector(new RandomEligibleLocationTargetSelector())
                .build();

        Ability buff = AbilityBuilder.with(new ChangePowerEffect(ChangeType.ADD,3)).trigger(TriggerType.ON_MOVE).build();

        return new Card(
                "Plastic Man",
                "On Reveal: Move to a random Location, +3 for each time it moves",
                1, 2,
                List.of(move,buff)
        );
    }

    public static Card createTheAtom(){
        Ability move = AbilityBuilder.with(new MoveEffect()).selector(new RandomEligibleLocationTargetSelector()).build();

        return new Card(
                "The Atom",
                "On Reveal: Move to a random Location",
                2,1,
                List.of(move)
        );

    }

    public static Card createNightcrawler(){
        Ability movehere = AbilityBuilder.with(new MoveHereEffect()).selector(new MySideTargetSelector()).condition(new NotItselfTargetCondition())
                .filter(new RandomNFilter(1)).build();
        return new Card (
                "Nightcrawler",
                "On Reveal: Pull a random allied card to this location",
                1,2,
                List.of(movehere)
        );
    }

    public static Card createDoctorFate(){
        Ability move = AbilityBuilder.with(new MoveHereEffect()).selector(new MySideTargetSelector())
                .condition(new CompareCostTargetCondition(ComparisonType.EQUAL,1)).filter(new RandomNFilter(1)).build();
        return new Card(
                "Doctor Fate",
                "On Reveal: Pull a random 1 cost card here",
                3,2,
                List.of(move)
        );
    }

    public static Card createKidFlash(){
        Ability movehere = AbilityBuilder.with(new MoveHereEffect()).selector(new MySideTargetSelector()).condition(new NotItselfTargetCondition())
                .filter(new LowestCostFilter(1)).build();
        return new Card(
                "Kid Flash",
                "On Reveal: Pull the lowest cost allied card to this location",
                4,2,
                List.of(movehere)
        );
    }

    public static Card createFlash(){
        Ability movehere = AbilityBuilder.with(new MoveHereEffect()).selector(new AllCardsTargetSelector())
                .condition(new NotItselfTargetCondition()).build();
        return new Card(
                "Flash",
                "On Reveal: Pull All Cards here",
                6,6,
                List.of(movehere)
        );
    }

    public static Card createCaptainCold(){
        Ability buffStat = AbilityBuilder.with(new PowerFromStatEffect(StatType.MOVE, 2)).trigger(TriggerType.ON_GOING).build();
        return new Card(
                "Captian Cold",
                "On Going: +2 Power for each time a card was moved this game",
                2,6,
                List.of(buffStat)
        );
    }

    public static Card createBlackFlash(){
        Ability destroy = AbilityBuilder.with(new DestroyEffect()).selector(new OpponentSideLocationSelector()).trigger(TriggerType.ON_MOVE)
                .filter(new LowestCostFilter(1)).build();
        return new Card(
                "Black Flash",
                "When moved Destroy the lowest cost card here",
                2,4,
                List.of(destroy)
        );
    }

    public static Card createWallyWest(){
        Ability doublePower = AbilityBuilder.with(new ChangePowerEffect(ChangeType.MULTIPLY, 2)).trigger(TriggerType.ON_MOVE).build();
        return new Card(
                "Wally West",
                "When moved double its power",
                1,1,
                List.of(doublePower)
        );
    }


    public static Card createTrickster() {
        Ability move = AbilityBuilder.with(new MoveEffect())
                .selector(new RandomEligibleLocationTargetSelector())
                .build();

        Ability oppDraw = AbilityBuilder.with(new DrawCardEffect())
                .selector(new OtherPlayerTargetSelector())
                .trigger(TriggerType.ON_MOVE)
                .build();

        return new Card(
                "Trickster",
                "On Reveal: Move to a random location. When moved Your opponent draws a card.",
                2, 0,
                List.of(move, oppDraw)
        );
    }

    public static Card createMirrorMaster() {
        Ability pull = AbilityBuilder.with(new MoveHereEffect())
                .selector(new OpponentSideTargetSelector())
                .filter(new HighestCostFilter(1))
                .build();

        return new Card(
                "Mirror Master",
                "On Reveal: Pull the highest-cost enemy card to this location.",
                5, 3,
                List.of(pull)
        );
    }

    public static Card createElongatedMan() {
        Ability buffStat = AbilityBuilder.with(new PowerFromStatEffect(StatType.MOVE, 1)).trigger(TriggerType.ON_GOING).build();

        return new Card(
                "Elongated Man",
                "On Going: +1 Power for each time a card was moved this game",
                2, 4,
                List.of(buffStat)
        );
    }

    //destroy deck

    public static Card createLobo(){
        Ability doublePower = AbilityBuilder.with(new ChangePowerEffect(ChangeType.MULTIPLY,2)).trigger(TriggerType.ON_DESTROY).build();
        Ability bounce = AbilityBuilder.with(new BounceEffect()).trigger(TriggerType.ON_DESTROY).build();
        return new Card(
                "Lobo",
                "When destroyed return to your hand with double its power",
                1,1,
                List.of(bounce,doublePower)
        );
    }

    public static Card createDestroyDummy(){
        Ability doublePower = AbilityBuilder.with(new DestroyEffect()).selector(new MySideLocationTargetSelector()).build();
        return new Card(
                "Destroy dummy",
                "Destroy all other cards here",
                0,0,
                List.of(doublePower)
        );
    }
}





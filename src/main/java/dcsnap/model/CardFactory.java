package dcsnap.model;

import java.util.ArrayList;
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
                .condition(new CompareCostTargetCondition(ComparisonType.EQUAL,1)).build();
        return new Card(
                "Doctor Fate",
                "On Reveal: Pull all 1 cost card here",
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

    public static Card createKillerCroc(){
        Ability destroyOne = AbilityBuilder.with(new DestroyEffect())
                .selector(new MySideLocationTargetSelector())
                .condition(new NotItselfTargetCondition())
                .filter(new RandomNFilter(1))
                .build();

        Ability gain = AbilityBuilder.with(new ChangePowerEffect(ChangeType.ADD, 3))
                .build();

        return new Card(
                "Killer Croc",
                "On Reveal: Destroy a random allied card here. Gain +3 Power.",
                2, 2,
                List.of(destroyOne, gain)
        );
    }
    public static Card createMartyr(){
        Ability buffAlliesHere = AbilityBuilder.with(new ChangePowerEffect(ChangeType.ADD, 2))
                .selector(new MySideLocationTargetSelector())
                .condition(new NotItselfTargetCondition())
                .trigger(TriggerType.ON_DESTROY)
                .build();

        return new Card(
                "Martyr",
                "When destroyed: Give your other cards here +2 Power.",
                2, 1,
                List.of(buffAlliesHere)
        );
    }


    public static Card createExplosiveCorpse(){
        Ability popEnemy = AbilityBuilder.with(new DestroyEffect())
                .selector(new OpponentSideLocationSelector())
                .filter(new RandomNFilter(1))
                .trigger(TriggerType.ON_DESTROY)
                .build();

        return new Card(
                "Explosive Corpse",
                "When destroyed: Destroy a random enemy card here.",
                4, 2,
                List.of(popEnemy)
        );
    }

    public static Card createLastLaugh(){
        Ability draw = AbilityBuilder.with(new DrawCardEffect())
                .trigger(TriggerType.ON_DESTROY)
                .build();

        return new Card(
                "Last Laugh",
                "When destroyed: Draw a card.",
                1, 1,
                List.of(draw)
        );
    }

    public static Card createDoomsday(){
        Ability buff = AbilityBuilder.with(new PowerFromStatEffect(StatType.DESTROY,3)).trigger(TriggerType.ON_GOING)
                .build();

        return new Card(
                "Doomsday",
                "On Going: gets 3 power for each Destroyed Card this game",
                -1, 6,
                List.of(buff)
        );
    }

    public static Card createDeathstroke(){
        Ability buff = AbilityBuilder.with(new ChangePowerForEachEffect(ChangeType.ADD,2)).selector(new MySideLocationTargetSelector())
                .condition(new NotItselfTargetCondition()).build();
        Ability destroy = AbilityBuilder.with(new DestroyEffect()).selector(new MySideLocationTargetSelector())
                .condition(new NotItselfTargetCondition()).build();
        return new Card(
                "DeathStroke",
                "On Reveal: +2 power for each card here, destroy them",
                3,2,
                List.of(buff,destroy)
        );
    }

    public static Card createParademonMedic(){
        Ability buffRandomAlly = AbilityBuilder.with(new ChangePowerEffect(ChangeType.ADD, 2))
                .selector(new MySideTargetSelector())
                .condition(new NotItselfTargetCondition())
                .filter(new RandomNFilter(1))
                .build();

        Ability destroySelf = AbilityBuilder.with(new DestroyEffect())
                .selector(new SelectSelf())
                .build();

        return new Card(
                "Parademon Medic",
                "On Reveal: Give a random allied card +2 Power. Destroy this.",
                3, 2,
                List.of(buffRandomAlly, destroySelf)
        );
    }

    public static Card createGothamJinx(){
        Ability maybeDestroySelf = AbilityBuilder.with(new DestroyEffect())
                .selector(new SelectSelf())
                .condition(new RandomizeTargetCondition(25))
                .build();

        return new Card(
                "Gotham Jinx",
                "On Reveal: 25% chance to destroy itself.",
                5, 1,
                List.of(maybeDestroySelf)
        );
    }

    public static Card createBane(){
        Ability destroyOne = AbilityBuilder.with(new DestroyEffect())
                .selector(new MySideLocationTargetSelector())
                .condition(new NotItselfTargetCondition())
                .filter(new RandomNFilter(1))
                .build();

        Ability buffAllies = AbilityBuilder.with(new ChangePowerEffect(ChangeType.ADD, 2))
                .selector(new MySideLocationTargetSelector())
                .condition(new NotItselfTargetCondition())
                .build();

        return new Card(
                "Bane",
                "On Reveal: Destroy a random allied card here. Give your other cards here +2 Power.",
                6, 5,
                List.of(destroyOne, buffAllies)
        );
    }

    public static Card createRasAlGhul(){
        Ability rebirth = AbilityBuilder
                .with(new SummonCardEffect(CardFactory.createRasAlGhulReborn()))
                .selector(new RandomEligibleLocationTargetSelector())
                .trigger(TriggerType.ON_DESTROY)
                .build();

        return new Card(
                "Ra's al Ghul",
                "When destroyed: Summon Ra's al Ghul to a random location.",
                5, 3,
                List.of(rebirth)
        );
    }

    public static Card createRasAlGhulReborn(){
        Ability noab = Ability.NO_ABILITY;

        return new Card(
                "Ra's al Ghul Reborn",
                "No ability",
                5, 3,
                List.of(noab)
        );
    }

    public static Card createBlackMask(){
        Ability destroyOne = AbilityBuilder.with(new DestroyEffect())
                .selector(new MySideLocationTargetSelector())
                .condition(new NotItselfTargetCondition())
                .filter(new RandomNFilter(1))
                .build();

        Ability drawOnDeath = AbilityBuilder.with(new DrawCardEffect())
                .trigger(TriggerType.ON_DESTROY)
                .build();

        return new Card(
                "Black Mask",
                "On Reveal: Destroy a random allied card here. When destroyed: Draw a card.",
                2, 2,
                List.of(destroyOne, drawOnDeath)
        );
    }

    // clog deck

    public static Card createJunk(){
        return new Card(
                "Junk",
                "Clog token",
                0, 0,
                List.of()
        );
    }

    public static Card createToyman(){
        Ability giveJunk = AbilityBuilder
                .with(new SummonCardEffect(CardFactory.createJunk(), true))
                .selector(new RandomEligibleLocationTargetSelector())
                .build();

        return new Card(
                "Toyman",
                "On Reveal: Give your opponent a Junk card at a random location.",
                2, 2,
                List.of(giveJunk)
        );
    }

    public static Card createRiddler(){
        Ability giveJunk1 = AbilityBuilder
                .with(new SummonCardEffect(CardFactory.createJunk(), true))
                .selector(new RandomEligibleLocationTargetSelector())
                .build();

        Ability giveJunk2 = AbilityBuilder
                .with(new SummonCardEffect(CardFactory.createJunk(), true))
                .selector(new RandomEligibleLocationTargetSelector())
                .build();

        return new Card(
                "Riddler",
                "On Reveal: Give your opponent 2 Junk cards at random locations.",
                3, 3,
                List.of(giveJunk1, giveJunk2)
        );


    }

    public static Card createTwoFace(){
        Ability switchside = AbilityBuilder.with(new GoToOtherSideEffect()).build();
        return new Card(
                "Two Face",
                "Switch sides.",
                -3,2,
                List.of(switchside)
        );
    }

    public static Card createPenguin(){
        Ability debuff = AbilityBuilder.with(new ChangePowerEffect(ChangeType.ADD,-2)).selector(new OpponentSideTargetSelector())
                .condition(new CompareCostTargetCondition(ComparisonType.EQUAL,0)).trigger(TriggerType.ON_GOING).build();
        return new Card(
                "Penguin",
                "On Going: Gives -2 power for each 0-cost card",
                1,4,
                List.of(debuff)
        );
    }

    public static Card createPoisonivy(){
        Ability debuff = AbilityBuilder.with(new ChangePowerEffect(ChangeType.ADD,-1)).selector(new OpponentSideLocationSelector())
                .trigger(TriggerType.ON_GOING).build();
        return new Card(
                "Poison Ivy",
                "On Going: Gives -1 power for each of the opponets card here",
                0,1,
                List.of(debuff)
        );
    }

    public static Card createJoker(){
        Ability buff = AbilityBuilder.with(new ChangePowerForEachEffect(ChangeType.ADD,2))
                .selector(new AllCardsTargetSelector()).condition(new ComparePowerToBaseTargetCondition(ComparisonType.LESS))
                .trigger(TriggerType.ON_GOING).build();
        return new Card(
                "Joker",
                "On Going: +2 power for each card with power reduced",
                -1,6,
                List.of(buff)
        );
    }

    public static Card createHarleyQueen(){
        Ability cost = AbilityBuilder.with(new ChangeCostEffect(ChangeType.ADD,1)).selector(new OpponentHandTargetSelector()).
                condition(new CompareCostTargetCondition(ComparisonType.LESS,2)).build();
        return new Card(
                "Harley Queen",
                "On Reveal: Give +1 cost for all 1 cost or less cards in your opponents deck",
                0,3,
                List.of(cost)
        );
    }


    public static Card createCalendarMan(){
        Ability giveJunkOnDeath = AbilityBuilder
                .with(new ChangePowerEffect(ChangeType.ADD,-1)).selector(new OpponentSideTargetSelector()).build();

        return new Card(
                "Calendar Man",
                "On reveal: Give -1 power for all opponents card",
                3, 2,
                List.of(giveJunkOnDeath)
        );
    }

    public static Card createMadHatter(){
        Ability giveJunkHere = AbilityBuilder
                .with(new SummonCardEffect(CardFactory.createJunk(), true)).selector(new ThisLocationTargetSelector())
                .build();

        Ability givejunk =  AbilityBuilder
                .with(new SummonCardEffect(CardFactory.createJunk())).selector(new ThisLocationTargetSelector()).build();

        return new Card(
                "Mad Hatter",
                "On Reveal: Give your opponent and yourself a Junk card here.",
                1, 2,
                List.of(giveJunkHere,givejunk)
        );
    }

    public static Card createParademonToken(){
        return new Card(
                "Parademon",
                "Token",
                6, 0,
                Ability.NO_ABILITY
        );
    }

    public static Card createBoomTube(){
        Ability summon = AbilityBuilder
                .with(new SummonCardEffect(CardFactory.createParademonToken()))
                .selector(new RandomEligibleLocationTargetSelector())
                .build();

        return new Card(
                "Boom Tube",
                "On Reveal: Summon a Parademon (6 Power) to a random location.",
                -3, 1,
                List.of(summon)
        );
    }

    public static Card createMirrorGate(){
        Ability flip = AbilityBuilder
                .with(new GoToOtherSideEffect())
                .selector(new MySideLocationTargetSelector())
                .condition(new NotItselfTargetCondition())
                .filter(new RandomNFilter(1))
                .build();

        return new Card(
                "Mirror Gate",
                "On Reveal: Send a random other allied card here to the other side.",
                2, 2,
                List.of(flip)
        );
    }

    public static Card createLexLuthor(){
        Ability debuff = AbilityBuilder
                .with(new ChangePowerEffect(ChangeType.ADD, -1))
                .selector(new OpponentSideTargetSelector())
                .condition(new ComparePowerToBaseTargetCondition(ComparisonType.LESS))
                .trigger(TriggerType.ON_GOING)
                .build();

        return new Card(
                "Lex Luthor",
                "On Going: Enemy cards with reduced Power get -1 more Power.",
                2, 5,
                List.of(debuff)
        );
    }

    // zoo

    public static Card createMaia(){

        Ability buffcards = AbilityBuilder.with(new ChangePowerEffect(ChangeType.ADD,1)).trigger(TriggerType.ON_GOING)
                .selector(new MySideTargetSelector()).condition(new NotItselfTargetCondition()).build();

        return new Card(
                "Maia",
                "On Going: Give +1 power for all your cards in play",
                1,5,
                List.of(buffcards)
        );
    }


    public static Card createBot(){
        return new Card(
                "Bot",
                "No Ability besides serving Braniac",
                2,1,
                List.of()
        );
    }


    public static Card createBraniac(){
        Ability summonbot = AbilityBuilder.with(new SummonCardEffect(createBot())).selector(new RandomEligibleLocationTargetSelector()).build();
        Ability summonbot2 = AbilityBuilder.with(new SummonCardEffect(createBot())).selector(new RandomEligibleLocationTargetSelector()).build();
        Ability summonbot3 = AbilityBuilder.with(new SummonCardEffect(createBot())).selector(new RandomEligibleLocationTargetSelector()).build();
        Ability summonbot4 = AbilityBuilder.with(new SummonCardEffect(createBot())).selector(new RandomEligibleLocationTargetSelector()).build();
        Ability summonbot5 = AbilityBuilder.with(new SummonCardEffect(createBot())).selector(new RandomEligibleLocationTargetSelector()).build();
        Ability summonbot6 = AbilityBuilder.with(new SummonCardEffect(createBot())).selector(new RandomEligibleLocationTargetSelector()).build();
        Ability summonbot7= AbilityBuilder.with(new SummonCardEffect(createBot())).selector(new RandomEligibleLocationTargetSelector()).build();
        Ability summonbot8 = AbilityBuilder.with(new SummonCardEffect(createBot())).selector(new RandomEligibleLocationTargetSelector()).build();

        return new Card(
                "Braniac",
                "Fills the other location with bots (2 power)",
                8,6,
                List.of(summonbot,summonbot2,summonbot3,summonbot4,summonbot5,summonbot6,summonbot7,summonbot8)
        );

    }

    public static Card createBoosterGold(){
        Ability buffone = AbilityBuilder.with(new ChangePowerEffect(ChangeType.ADD,1)).selector(new MySideTargetSelector())
                .condition(new CompareCostTargetCondition(ComparisonType.EQUAL,1)).trigger(TriggerType.ON_GOING).build();

        return new Card(
                "Booster Gold",
                "On Going: +1 power for all your 1 cost cards",
                5,4,
                List.of(buffone)
        );
    }

    public static Card createNightwing(){
        Ability buff = AbilityBuilder.with(new ChangePowerEffect(ChangeType.ADD,1)).selector(new MySideLocationTargetSelector())
                .trigger(TriggerType.ON_GOING).build();

        return new Card(
                "NightWing",
                "On Going: +1 power for all power",
                2,3,
                List.of(buff)
        );
    }


    public static Card createRobin(){
        Ability draw = AbilityBuilder.with(new DrawCardEffect()).selector(new MyPlayerTargetSelector())
                .build();

        return new Card(
                "Robin",
                "On Reveal: Draw a card.",
                1, 1,
                List.of(draw)
        );
    }

    public static Card createWonderWoman(){
        Ability buff = AbilityBuilder.with(new ChangePowerForEachEffect(ChangeType.ADD,1))
                .selector(new MySideTargetSelector()).condition(new ComparePowerToBaseTargetCondition(ComparisonType.MORE)).build();
        return new Card(
                "Wonder Woman",
                "On Reveal: +1 power for each of your cards with buffed power",
                4,5,
                List.of(buff)
        );
    }

    public static Card createSupergirl(){
        Ability scale = AbilityBuilder.with(new ChangePowerForEachEffect(ChangeType.ADD, 1))
                .selector(new MySideLocationTargetSelector())
                .condition(new NotItselfTargetCondition())
                .trigger(TriggerType.ON_GOING)
                .build();

        return new Card(
                "Supergirl",
                "On Going: +1 Power for each other allied card here.",
                3, 3,
                List.of(scale)
        );
    }

    public static Card createBatgirl(){
        Ability draw = AbilityBuilder
                .with(new AddToHandEffect(createBot())).selector(new MyPlayerTargetSelector())
                .build();

        return new Card(
                "Batgirl",
                "On Reveal: Add a card to your hand.",
                1, 2,
                List.of(draw)
        );
    }


    public static Card createBlueBeetle(){
        Ability add = AbilityBuilder.with(new AddToHandEffect(createJunk()))
                .selector(new MyPlayerTargetSelector())
                .build();

        return new Card(
                "Blue Beetle",
                "On Reveal: Add Junk to your hand",
                4, 1,
                List.of(add)
        );
    }

    public static Card createSwampThing(){
        Ability scale = AbilityBuilder
                .with(new ChangePowerForEachEffect(ChangeType.ADD, 1))
                .selector(new MySideLocationTargetSelector())
                .condition(new NotItselfTargetCondition())
                .trigger(TriggerType.ON_GOING)
                .build();

        return new Card(
                "Swamp Thing",
                "On Going: +1 Power for each other allied card here.",
                4, 4,
                List.of(scale)
        );
    }



    public static Card createAmbushBug(){
        Ability draw = AbilityBuilder.with(new SummonCardEffect(createBot())).selector(new ThisLocationTargetSelector()).build();

        return new Card(
                "Ambush Bug",
                "On Reveal: Summon a bot.",
                2, 1,
                List.of(draw)
        );
    }
    // bounce deck

    public static Card createBatman(){
        Ability scale = AbilityBuilder
                .with(new PowerFromStatEffect(StatType.BOUNCE, 2))
                .trigger(TriggerType.ON_GOING)
                .build();

        return new Card(
                "Batman",
                "On Going: +2 Power for each card bounced this game.",
                2, 4,
                List.of(scale)
        );
    }

    public static Card createAlfred(){
        Ability scale = AbilityBuilder
                .with(new PowerFromStatEffect(StatType.BOUNCE, 1))
                .trigger(TriggerType.ON_GOING)
                .build();

        return new Card(
                "Alfred Pennyworth",
                "On Going: +1 Power for each card bounced this game.",
                0, 2,
                List.of(scale)
        );
    }

    public static Card createAquaman(){

        Ability ab = AbilityBuilder.with(new ChangePlayerMaxEnergyEffect(ChangeType.ADD,1)).selector(new MyPlayerTargetSelector()).build();
        Ability otherab = AbilityBuilder.with(new ChangePlayerMaxEnergyEffect(ChangeType.ADD,1)).selector(new OtherPlayerTargetSelector()).build();

        return new Card(
                "Aquaman",
                "On reveal: +1 Max Energy for both players",
                2,1,
                List.of(ab,otherab)
        );
    }


    public static Card createSuperman(){
        Ability reduce = AbilityBuilder.with(new ChangeCostEffect(ChangeType.ADD,-1))
                .selector(new MySideLocationTargetSelector()).condition(new NotItselfTargetCondition()).build();
        Ability bounce = AbilityBuilder.with(new BounceEffect()).selector(new MySideLocationTargetSelector())
                .condition(new NotItselfTargetCondition()).build();

        return new Card(
                "Superman",
                "On Reveal: Bounce all your cards here to your hand, -1 cost for each",
                5,3,
                List.of(reduce,bounce)
        );
    }

    public static Card createCyborg(){
        Ability buff = AbilityBuilder.with(new ChangePowerForEachEffect(ChangeType.ADD,2))
                .selector(new MySideLocationTargetSelector()).condition( new NotItselfTargetCondition()).build();
        Ability bounce = AbilityBuilder.with(new BounceEffect()).selector(new MySideLocationTargetSelector())
                .condition(new NotItselfTargetCondition()).build();

        return new Card(
                "Cyborg",
                "On reveal: Bounce all cards here, gains +2 power for each card here",
                0,2,
                List.of(buff,bounce)
        );
    }


    public static Card createJasonTodd() {

        Ability buff = AbilityBuilder.with(new ChangePowerForEachEffect(ChangeType.ADD,2))
                .selector(new MyHandTargetSelector()).trigger(TriggerType.ON_GOING).build();
        return new Card(
                "Jason Todd",
                "On Going: +2 power for each card in your hand",
                3,5,
                List.of(buff)
        );
    }


    public static Card createBatarang(){
        Ability ab = AbilityBuilder.with(new BounceEffect()).selector(new OpponentSideTargetSelector()).filter(new RandomNFilter(1)).build();
        return new Card(
                "Batarang",
                "return a random opponent card to you hand",
                -2,0,
                List.of(ab)
        );
    }

    public static Card createCommissionerGordon(){
        Ability ab = AbilityBuilder.with(new AddToHandEffect(createBatarang())).selector(new MyPlayerTargetSelector()).build();
        return new Card(
                "Commissioner Gordon",
                "On reveal: Adds a batarang to your hand",
                2,2,
                List.of(ab)
        );
    }


    public static Card createCatwoman(){

       Ability ab =  AbilityBuilder.with(new PowerFromStatEffect(StatType.BOUNCE,1)).build();


        return new Card(
                "Catwoman",
                "On Reveal: gain +1 power for each card bounced this game",
                1, 1,
                List.of(ab)
        );
    }


}









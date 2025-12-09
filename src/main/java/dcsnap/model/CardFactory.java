package dcsnap.model;

import java.util.List;

import dcsnap.ability.Ability;
import dcsnap.ability.ChangeType;
import dcsnap.ability.ComparisonType;
import dcsnap.ability.TriggerType;
import dcsnap.ability.effect.*;
import dcsnap.ability.targeting.condition.*;
import dcsnap.ability.targeting.filter.RandomNFilter;
import dcsnap.ability.targeting.selector.*;
import dcsnap.stats.StatType;

public class CardFactory {



    public static Card createJoker() {
        Effect effect1 = new DestroyEffect();
        Effect effect2 = new ChangePowerEffect(ChangeType.MULTIPLY,2);
        Ability ability = new Ability(effect1, new MySideLocationTargetSelector(), new NotItselfTargetCondition());
        Ability ability1 = new Ability(effect2, new SelectSelf(),new AlwaysTrueTargetCondition());
        List<Ability> abilities = List.of(ability1,ability);
        return new Card("Joker", "Destroy all cards here and double its power" ,5, 3, abilities);
    }


    public static Card createBatman() {
        Effect effect = new ChangePowerEffect(ChangeType.ADD, 2);

        Ability ability = new Ability(
                effect,
                new MySideLocationTargetSelector(),
                new NotItselfTargetCondition()
        );

        return new Card(
                "Batman",
                "Gives +2 Power to all other allied cards here.",
                4, 3,
                List.of(ability)
        );
    }


    public static Card createSuperman() {
        Effect effect2 = new BounceEffect();
        Effect effect1 = new ChangeCostEffect(ChangeType.ADD,-1);
        Ability ability2 = new Ability(
                effect2,
                new MySideLocationTargetSelector(),
                new NotItselfTargetCondition()
        );

        Ability ability1 = new Ability(
                effect1,
                new MySideLocationTargetSelector(),
                new NotItselfTargetCondition()
        );

         List<Ability> abilities = List.of(ability1,ability2);

        return new Card(
                "Superman",
                "Return all Cards here to your hand with minus one cost",
                5, 3,abilities

        );
    }


    public static Card createWonderWoman() {
        Effect effect1 = new ChangePowerEffect(ChangeType.ADD, 3);
        Effect effect2 = new ChangePowerEffect(ChangeType.ADD,-5);
        Ability ability1 = new Ability(
                effect1,
                new MySideLocationTargetSelector(),
                new NotItselfTargetCondition()
        );
        Ability ability2 = new Ability(
                effect2,
                new SelectSelf(),
                new AlwaysTrueTargetCondition()
        );
        List<Ability> abilities = List.of(ability1,ability2);
        return new Card(
                "Wonder Woman",
                "Other allied cards here gain +3 Power, -5 power",
                5, 2,abilities

        );
    }



    public static Card createFlash() {
        Effect destroy = new DestroyEffect();

        TargetCondition highPower =
                new ComparePowerTargetCondition(ComparisonType.MORE, 9);

        Ability ability = new Ability(
                destroy,
                new OpponentSideTargetSelector(),
                highPower
        );

        return new Card(
                "The Flash",
                "Destroy all cards with 10 or more Power here.",
                4, 2,
                List.of(ability)
        );
    }


    public static Card createGreenArrow() {
        Effect reduceCost = new ChangeCostEffect(ChangeType.ADD, -1);

        Ability ability = new Ability(
                reduceCost,
                new MyHandTargetSelector(),
                new AlwaysTrueTargetCondition()
        );

        return new Card(
                "Green Arrow",
                "Reduce the cost of all cards in your hand by 1.",
                3, 4,
                List.of(ability)
        );
    }



    public static Card createStarfire(){
        Effect effect = new DestroyEffect();

        Ability ability = new Ability(
                effect,
                new SelectSelf(),
                new RandomizeTargetCondition(25)
        );
        return new Card(
                "StarFire",
                "Has a 25% Chance of destroying itself",
                6, 1,
                List.of(ability)
        );
    }

    public static Card createBeastBoy(){
        Effect effect = new SummonCardEffect(new Card("Gorilla","No Ability",7,5,Ability.NO_ABILITY));
        Ability ability = new Ability(
                effect,
                new RandomEligibleLocationTargetSelector(),
                new AlwaysTrueTargetCondition()
        );
        return new Card("Beast Boy",
                "Plays a Gorilla in a random location",1,5,
                List.of(ability)

        );
    }

    public static Card createCyborg(){
        Effect effect1 = new ChangePlayerMaxEnergyEffect(ChangeType.ADD,-1);
        Ability ability1 = new Ability(
                effect1,
                new MyPlayerTargetSelector(),
                new AlwaysTrueTargetCondition()
        );
        Effect effect2 = new ChangePowerEffect(ChangeType.ADD,8);
        Ability ability2 = new Ability(
                effect2,
                new SelectSelf(),
                new AlwaysTrueTargetCondition()
        );
        return new Card("Cyborg",
                "Get minus one max energy and gain 8 power",1,2,
                List.of(ability1,ability2)

        );
    }

    public static Card createRaven() {
        Effect debuff = new ChangePowerEffect(ChangeType.ADD, -2);

        Ability ability = new Ability(
                debuff,
                new BothSidesLocationTargetSelector(),
                new NotItselfTargetCondition(),
                TriggerType.ON_GOING
        );

        return new Card(
                "Raven",
                "Ongoing: Give -2 Power to all other cards here.",
                1, 1,
                List.of(ability)
        );
    }

        public static Card createAquaman() {
            Effect buffBoard = new ChangePowerEffect(ChangeType.ADD, 1);
            Effect buffHand = new ChangePowerEffect(ChangeType.ADD, 1);

            Ability abilityBoard = new Ability(
                    buffBoard,
                    new MySideLocationTargetSelector(),
                    new NotItselfTargetCondition()
            );

            Ability abilityHand = new Ability(
                    buffHand,
                    new MyHandTargetSelector(),
                    new AlwaysTrueTargetCondition()
            );

            return new Card(
                    "Aquaman",
                    "On Reveal: Give +1 Power to other allied cards here and to all cards in your hand.",
                    2, 3,
                    List.of(abilityBoard, abilityHand)
            );
        }
            public static Card createDeathstroke() {
                Effect destroy = new DestroyEffect();

                TargetCondition weakEnemy =
                        new ComparePowerTargetCondition(ComparisonType.LESS, 4);

                Ability ability = new Ability(
                        destroy,
                        new OpponentSideTargetSelector(),
                        weakEnemy
                );

                return new Card(
                        "Deathstroke",
                        "Destroy all enemy cards here with 3 or less Power.",
                        4, 3,
                        List.of(ability)
                );
            }

            public static Card createPoisonIvy() {
                Effect tax = new ChangeCostEffect(ChangeType.ADD, 1);

                Ability ability = new Ability(
                        tax,
                        new OpponentHandTargetSelector(),
                        new AlwaysTrueTargetCondition()
                );

                return new Card(
                        "Poison Ivy",
                        "Increase the cost of all cards in your opponent's hand by 1.",
                        3, 2,
                        List.of(ability)
                );
            }


    public static Card createDarkseid() {
        Effect reduceEnemyMaxEnergy =
                new ChangePlayerMaxEnergyEffect(ChangeType.ADD, -1);

        Ability ability1 = new Ability(
                reduceEnemyMaxEnergy,
                new OtherPlayerTargetSelector(),
                new AlwaysTrueTargetCondition()
        );

        Effect selfBuff = new ChangePowerEffect(ChangeType.ADD, 6);

        Ability ability2 = new Ability(
                selfBuff,
                new SelectSelf(),
                new AlwaysTrueTargetCondition()
        );

        return new Card(
                "Darkseid",
                "Your opponent gets -1 max Energy. Darkseid gains +6 Power.",
                6, 5,
                List.of(ability1, ability2)
        );
    }

    public static Card createTwoFace() {
        Effect moveToOtherSide =
                new GoToOtherSideEffect();

        Ability ability1 = new Ability(
                moveToOtherSide,
                new SelectSelf(),
                new AlwaysTrueTargetCondition()
        );


        return new Card(
                "TwoFace",
                "Switch sides",
                -3, 2,
                List.of(ability1)
        );
    }

    public static Card createBlackAdam() {
        Effect moveToOtherSide =
                new GoToOtherSideEffect();

        Ability ability1 = new Ability(
                moveToOtherSide,
                new SelectSelf(),
                new AlwaysTrueTargetCondition()
        );


        return new Card(
                "BlackAdam",
                "Switch sides",
                -8, 4,
                List.of(ability1)
        );
    }

    public static Card createScarecrow() {
        Effect weaken = new ChangePowerEffect(ChangeType.ADD, -1);

        Ability ability = new Ability(
                weaken,
                new OpponentSideTargetSelector(),
                new AlwaysTrueTargetCondition());

        return new Card(
                "Scarecrow",
                "Give all enemy cards on the board -1 Power.",
                3, 2,
                List.of(ability)
        );
    }


    public static Card createReverseFlash(){
        Effect effect1 = new ChangePowerForEachEffect(ChangeType.ADD, 2);

        Ability ability1 = new Ability(
                effect1,
                new MySideLocationTargetSelector(),
                new NotItselfTargetCondition());


        Effect effect2 = new DestroyEffect();

        Ability ability2 = new Ability(
                effect2,
                new MySideLocationTargetSelector(),
                new NotItselfTargetCondition());


        return new Card(
                "ReverseFlash",
                "Destroy all allied cards here +2 power for each",
                3, 2,
                List.of(ability1,ability2)
        );
    }

    public static Card createLexLuthor(){
        Effect effect = new ChangePowerEffect(ChangeType.SET,0);

        Ability ability = new Ability(
                effect,
            new BothSidesLocationTargetSelector(),
                new ComparePowerToBaseTargetCondition(ComparisonType.MORE));


        return new Card(
                "Lex Luthor",
                "Set the power of all buffed power cards here to 0",
                0, 6,
                List.of(ability)
        );
    }

    public static Card createHarleyQuinn(){
        Effect effect = new DestroyEffect();
        Ability ability = new Ability(
                effect,
                new AllCardsTargetSelector(),
                new CompareCostTargetCondition(ComparisonType.EQUAL,1)
        );

        return new Card(
                "Harley Quinn",
                "Destroy ALL one cost cards",
                1, 3,
                List.of(ability)
        );
    }


    public static Card createMadHatter(){

        Effect effect = new DrawCardEffect();
        Ability ability = new Ability(
                effect,
                new OtherPlayerTargetSelector(),
                new AlwaysTrueTargetCondition()
        );

        return new Card(
                "Mad Hatter",
                "Your Opponent draws a Card",
                5, 1,
                List.of(ability)
        );
    }

    public static Card createGreenLantern() {
        Effect buffCheapHandCards =
                new ChangePowerEffect(ChangeType.ADD, 1);

        Ability ability = new Ability(
                buffCheapHandCards,
                new MyHandTargetSelector(),
                new CompareCostTargetCondition(ComparisonType.LESS, 3)
        );

        return new Card(
                "Green Lantern",
                "Give +1 Power to all cards in your hand that cost 1 or 2.",
                3, 3,
                List.of(ability)
        );
    }


    public static Card createCatwoman() {
        Effect scaleWithOppHand =
                new ChangePowerForEachEffect(ChangeType.ADD, 1);

        Ability ability = new Ability(
                scaleWithOppHand,
                new OpponentHandTargetSelector(),
                new AlwaysTrueTargetCondition()
        );

        return new Card(
                "Catwoman",
                "Gain +1 Power for each card in your opponent's hand.",
                1, 2,
                List.of(ability)
        );
    }

    public static Card createPenguin() {
        Effect taxExpensive =
                new ChangeCostEffect(ChangeType.ADD, 1);

        Ability ability = new Ability(
                taxExpensive,
                new OpponentHandTargetSelector(),
                new CompareCostTargetCondition(ComparisonType.MORE, 3)
        );

        return new Card(
                "Penguin",
                "Increase the cost of all cards in your opponent's hand that cost 4 or more by 1.",
                6, 3,
                List.of(ability)
        );
    }

    public static Card createNightwing() {
        Effect selfBuff = new ChangePowerEffect(ChangeType.ADD, 2);

        Ability abilityBuff = new Ability(
                selfBuff,
                new SelectSelf(),
                new AlwaysTrueTargetCondition()
        );

        Effect bounceAllies = new BounceEffect();

        Ability abilityBounce = new Ability(
                bounceAllies,
                new MySideLocationTargetSelector(),
                new NotItselfTargetCondition()
        );

        return new Card(
                "Nightwing",
                "Gain +2 Power. Return all other allied cards here to your hand.",
                3, 3,
                List.of(abilityBuff, abilityBounce)
        );
    }


    public static Card createBatgirl() {
        Effect buffAllies = new ChangePowerEffect(ChangeType.ADD, 2);

        Ability abilityBuff = new Ability(
                buffAllies,
                new MySideLocationTargetSelector(),
                new NotItselfTargetCondition()
        );

        Effect bounceSelf = new BounceEffect();

        Ability abilityBounceSelf = new Ability(
                bounceSelf,
                new SelectSelf(),
                new AlwaysTrueTargetCondition()
        );

        return new Card(
                "Batgirl",
                "Give +2 Power to other allied cards here. Return Batgirl to your hand.",
                2, 2,
                List.of(abilityBuff, abilityBounceSelf)
        );
    }

    public static Card createSupergirl() {
        Effect scaleEffect =
                new ChangePowerForEachEffect(ChangeType.ADD, 2);

        Ability ability = new Ability(
                scaleEffect,
                new OpponentSideLocationSelector(),
                new AlwaysTrueTargetCondition()
        );

        return new Card(
                "Supergirl",
                "Gain +2 Power for each enemy card here.",
                2, 3,
                List.of(ability)
        );
    }


    public static Card createTheAtom() {
        Effect moveeffect = new MoveEffect();

        Ability ability = new Ability(
                moveeffect,
                new RandomEligibleLocationTargetSelector(),
                new AlwaysTrueTargetCondition()
        );

        return new Card(
                "The Atom",
                "Move to a random location",
                3, 1,
                List.of(ability)
        );
    }


    public static Card createWonderGirl() {
        Effect effect = new ChangePowerEffect(ChangeType.ADD, 1);

        Ability ability = new Ability(
                effect,
                new MySideTargetSelector(),
                new NotItselfTargetCondition(),
                TriggerType.ON_GOING
        );

        return new Card(
                "Wonder Girl",
                "Ongoing: Other allied cards have +1 Power.",
                3,
                2,
                List.of(ability)
        );
    }



    public static Card createTest() {
        Effect moveeffect = new DestroyEffect();

        Ability ability = new Ability(
                moveeffect,
                new OpponentSideLocationSelector(),
                new AlwaysTrueTargetCondition(),
                new RandomNFilter(1)
        );

        return new Card(
                "Test",
                "Destroy a random card from the opponent side",
                1, 1,
                List.of(ability)
        );
    }
    public static Card createMoveDummy() {
        Effect moveeffect = new MoveEffect();

        Ability ability = new Ability(
                moveeffect,
                new RandomEligibleLocationTargetSelector(),
                new AlwaysTrueTargetCondition()
        );

        return new Card(
                "Move Dummy",
                "Move to a random location",
                0, 0,
                List.of(ability)
        );
    }

    public static Card createDestroyDummy() {
        Effect moveeffect = new DestroyEffect();

        Ability ability = new Ability(
                moveeffect,
                new SelectSelf(),
                new AlwaysTrueTargetCondition()
        );

        return new Card(
                "Destroy Dummy",
                "Destroy itself",
                0, 0,
                List.of(ability)
        );
    }




}





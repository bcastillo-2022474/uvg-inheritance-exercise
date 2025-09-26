package model;

import java.util.Random;

public abstract class Enemy extends Combatant {
    protected Random random;

    public Enemy(String name, int health, int attackPower) {
        super(name, health, attackPower);
        this.random = new Random();
    }

    public abstract String useSpecialAbility(Combatant[] targets);

    @Override
    public String takeTurn(Combatant[] targets) {
        if (random.nextDouble() < 0.3) {
            return useSpecialAbility(targets);
        } else {
            Combatant target = selectTarget(targets);
            if (target != null) {
                return attack(target);
            }
            return name + " mira alrededor pero no encuentra objetivos!";
        }
    }

    protected Combatant selectTarget(Combatant[] targets) {
        for (Combatant target : targets) {
            if (target.isAlive() && target instanceof Player) {
                return target;
            }
        }
        return null;
    }

    @Override
    public String getStartMessage() {
        return name + " aparece y se prepara para luchar!";
    }

    @Override
    public String getDeathMessage() {
        return name + " ha sido derrotado!";
    }

    @Override
    public String getVictoryMessage() {
        return name + " se alza victorioso sobre los héroes caídos!";
    }
}
package model;

public class Goblin extends Enemy {

    public Goblin() {
        super("Goblin", 40, 12);
    }

    @Override
    public String useSpecialAbility(Combatant[] targets) {
        if (random.nextDouble() < 0.7) {
            Combatant target = selectTarget(targets);
            if (target != null) {
                return attack(target) + " ¡" + name + " golpea con precisión astuta!";
            }
        }
        return name + " intenta esquivar pero no logra encontrar una abertura!";
    }

    @Override
    public String getStartMessage() {
        return "¡Un " + name + " sigiloso emerge de las sombras!";
    }
}
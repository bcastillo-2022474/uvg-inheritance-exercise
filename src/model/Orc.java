package model;

public class Orc extends Enemy {

    public Orc() {
        super("Orco", 60, 18);
    }

    @Override
    public String useSpecialAbility(Combatant[] targets) {
        if (random.nextDouble() < 0.6) {
            Combatant target = selectTarget(targets);
            if (target != null) {
                int rageDamage = attackPower + 8;
                target.takeDamage(rageDamage);
                return name + " entra en cólera y causa " + rageDamage + " puntos de daño a " + target.getName() + "!";
            }
        }
        return name + " se golpea el pecho pero la ira no llega!";
    }

    @Override
    public String getStartMessage() {
        return "¡Un " + name + " brutal avanza pisando fuerte, arma en mano!";
    }
}
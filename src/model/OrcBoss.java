package model;

public class OrcBoss extends Orc {

    public OrcBoss() {
        super();
        this.name = "Señor de la Guerra Orco";
        this.maxHealth = 120;
        this.currentHealth = 120;
        this.attackPower = 28;
    }

    @Override
    public String useSpecialAbility(Combatant[] targets) {
        if (random.nextDouble() < 0.5) {
            String result = name + " desata un grito de guerra devastador! ";
            for (Combatant target : targets) {
                if (target.isAlive() && target instanceof Player) {
                    int shoutDamage = 12;
                    target.takeDamage(shoutDamage);
                    result += target.getName() + " recibe " + shoutDamage + " puntos de daño! ";
                }
            }
            return result;
        } else {
            Combatant target = selectTarget(targets);
            if (target != null) {
                int crushDamage = attackPower + 15;
                target.takeDamage(crushDamage);
                return name + " asesta un golpe aplastante a " + target.getName() + " por " + crushDamage + " puntos de daño!";
            }
        }
        return name + " ruge de frustración!";
    }

    @Override
    public String getStartMessage() {
        return "¡El temible " + name + " entra al campo de batalla, haciendo temblar el suelo!";
    }
}
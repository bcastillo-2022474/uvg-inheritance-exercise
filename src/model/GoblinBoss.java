package model;

public class GoblinBoss extends Goblin {

    public GoblinBoss() {
        super();
        this.name = "Jefe Goblin";
        this.maxHealth = 80;
        this.currentHealth = 80;
        this.attackPower = 20;
    }

    @Override
    public String useSpecialAbility(Combatant[] targets) {
        if (random.nextDouble() < 0.4) {
            int oldHealth = getCurrentHealth();
            heal(15);
            int actualHealing = getCurrentHealth() - oldHealth;
            return name + " se reagrupa y recupera " + actualHealing + " puntos de vida!";
        } else {
            Combatant target = selectTarget(targets);
            if (target != null) {
                int poisonDamage = 8;
                target.takeDamage(poisonDamage);
                return name + " lanza una daga envenenada a " + target.getName() + " por " + poisonDamage + " puntos de daño por veneno!";
            }
        }
        return name + " gruñe amenazadoramente!";
    }

    @Override
    public String getStartMessage() {
        return "¡El poderoso " + name + " ruge hacia la batalla, infundiendo respeto y miedo!";
    }
}
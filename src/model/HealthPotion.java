package model;

public class HealthPotion extends Item {
    private int healAmount;

    public HealthPotion() {
        super("Poción de Vida", "Restaura 30 puntos de vida");
        this.healAmount = 30;
    }

    @Override
    public String use(Combatant user, Combatant[] targets) {
        int oldHealth = user.getCurrentHealth();
        user.heal(healAmount);
        int actualHealing = user.getCurrentHealth() - oldHealth;

        return user.getName() + " usa " + name + " y recupera " + actualHealing + " puntos de vida!";
    }
}
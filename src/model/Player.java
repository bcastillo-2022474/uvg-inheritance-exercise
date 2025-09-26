package model;

import java.util.ArrayList;
import java.util.List;

public abstract class Player extends Combatant {
    protected List<Item> inventory;
    protected int strengthBoostTurns;
    protected int baseAttackPower;

    public Player(String name, int health, int attackPower) {
        super(name, health, attackPower);
        this.inventory = new ArrayList<>();
        this.strengthBoostTurns = 0;
        this.baseAttackPower = attackPower;
        initializeInventory();
    }

    protected abstract void initializeInventory();

    @Override
    public String takeTurn(Combatant[] targets) {
        if (strengthBoostTurns > 0) {
            strengthBoostTurns--;
            if (strengthBoostTurns == 0) {
                this.attackPower = baseAttackPower;
                return "¡El impulso de fuerza de " + name + " se desvanece!";
            }
        }
        return "";
    }

    public String useItem(int itemIndex, Combatant[] targets) {
        if (itemIndex < 0 || itemIndex >= inventory.size()) {
            return "¡Selección de objeto inválida!";
        }

        Item item = inventory.get(itemIndex);
        String result = item.use(this, targets);
        inventory.remove(itemIndex);
        return result;
    }

    public List<Item> getInventory() { return new ArrayList<>(inventory); }
    public void setStrengthBoostTurns(int turns) { this.strengthBoostTurns = turns; }

    @Override
    public String getStartMessage() {
        return name + " entra en batalla listo para luchar!";
    }

    @Override
    public String getDeathMessage() {
        return name + " ha caído en batalla...";
    }

    @Override
    public String getVictoryMessage() {
        return name + " emerge victorioso!";
    }
}
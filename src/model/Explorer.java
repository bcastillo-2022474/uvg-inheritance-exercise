package model;

public class Explorer extends Player {

    public Explorer(String name) {
        super(name, 80, 18);
    }

    @Override
    protected void initializeInventory() {
        inventory.add(new HealthPotion());
        inventory.add(new HealthPotion());
        inventory.add(new StrengthBoost());
        inventory.add(new StrengthBoost());
        inventory.add(new HealthPotion());
    }

    @Override
    public String getStartMessage() {
        return name + " el Explorador entra en batalla con ojos agudos y suministros listos!";
    }

    @Override
    public String getVictoryMessage() {
        return name + " el Explorador derrota hábilmente a todos los enemigos!";
    }
}
package model;

public class Warrior extends Player {

    public Warrior(String name) {
        super(name, 120, 25);
    }

    @Override
    protected void initializeInventory() {
        inventory.add(new HealthPotion());
        inventory.add(new StrengthBoost());
    }

    @Override
    public String getStartMessage() {
        return name + " el Guerrero carga hacia la batalla con la espada en alto!";
    }

    @Override
    public String getVictoryMessage() {
        return name + " el Guerrero se yergue triunfante sobre los enemigos caídos!";
    }
}
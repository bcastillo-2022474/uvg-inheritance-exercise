package model;

public abstract class Combatant {
    protected String name;
    protected int maxHealth;
    protected int currentHealth;
    protected int attackPower;
    protected boolean isAlive;

    public Combatant(String name, int health, int attackPower) {
        this.name = name;
        this.maxHealth = health;
        this.currentHealth = health;
        this.attackPower = attackPower;
        this.isAlive = true;
    }

    public abstract String getStartMessage();
    public abstract String getDeathMessage();
    public abstract String getVictoryMessage();
    public abstract String takeTurn(Combatant[] targets);

    public String attack(Combatant target) {
        if (!this.isAlive) {
            return this.name + " está muerto y no puede atacar!";
        }

        int damage = this.attackPower;
        target.takeDamage(damage);

        return this.name + " ataca a " + target.getName() + " por " + damage + " puntos de daño!";
    }

    public void takeDamage(int damage) {
        this.currentHealth -= damage;
        if (this.currentHealth <= 0) {
            this.currentHealth = 0;
            this.isAlive = false;
        }
    }

    public void heal(int amount) {
        this.currentHealth += amount;
        if (this.currentHealth > this.maxHealth) {
            this.currentHealth = this.maxHealth;
        }
    }

    // Getters
    public String getName() { return name; }
    public int getCurrentHealth() { return currentHealth; }
    public int getMaxHealth() { return maxHealth; }
    public int getAttackPower() { return attackPower; }
    public boolean isAlive() { return isAlive; }

    // Setters
    public void setAttackPower(int attackPower) { this.attackPower = attackPower; }

    @Override
    public String toString() {
        return name + " [Vida: " + currentHealth + "/" + maxHealth + "] [Ataque: " + attackPower + "]";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Combatant combatant = (Combatant) obj;
        return name.equals(combatant.name);
    }
}
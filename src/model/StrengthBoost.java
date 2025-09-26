package model;

public class StrengthBoost extends Item {
    private int attackBoost;
    private int duration;

    public StrengthBoost() {
        super("Impulso de Fuerza", "Aumenta el poder de ataque en 10 por 3 turnos");
        this.attackBoost = 10;
        this.duration = 3;
    }

    @Override
    public String use(Combatant user, Combatant[] targets) {
        if (user instanceof Player) {
            Player player = (Player) user;
            player.setAttackPower(player.getAttackPower() + attackBoost);
            player.setStrengthBoostTurns(duration);
            return user.getName() + " usa " + name + " y gana +" + attackBoost + " puntos de ataque!";
        }
        return user.getName() + " no puede usar este objeto!";
    }
}
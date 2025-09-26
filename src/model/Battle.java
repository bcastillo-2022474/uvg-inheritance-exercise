package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Battle {
    private Player player;
    private List<Enemy> enemies;
    private List<String> actionLog;
    private boolean battleEnded;
    private boolean playerVictory;
    private Random random;

    public Battle(Player player) {
        this.player = player;
        this.enemies = new ArrayList<>();
        this.actionLog = new ArrayList<>();
        this.battleEnded = false;
        this.playerVictory = false;
        this.random = new Random();
        generateEnemies();
    }

    private void generateEnemies() {
        int numEnemies = random.nextInt(3) + 1; // 1-3 enemies

        for (int i = 0; i < numEnemies; i++) {
            Enemy enemy;
            double enemyType = random.nextDouble();
            double bossChance = random.nextDouble();

            if (enemyType < 0.5) { // Goblin type
                if (bossChance < 0.2) { // 20% chance for boss
                    enemy = new GoblinBoss();
                } else {
                    enemy = new Goblin();
                }
            } else { // Orc type
                if (bossChance < 0.2) { // 20% chance for boss
                    enemy = new OrcBoss();
                } else {
                    enemy = new Orc();
                }
            }
            enemies.add(enemy);
        }
    }

    public void addToLog(String action) {
        actionLog.add(action);
        if (actionLog.size() > 3) {
            actionLog.remove(0);
        }
    }

    public String playerAttack(int enemyIndex) {
        if (enemyIndex < 0 || enemyIndex >= enemies.size() || !enemies.get(enemyIndex).isAlive()) {
            return "¡Selección de objetivo inválida!";
        }

        Enemy target = enemies.get(enemyIndex);
        String result = player.attack(target);
        addToLog(result);

        if (!target.isAlive()) {
            addToLog(target.getDeathMessage());
        }

        checkBattleEnd();
        return result;
    }

    public String playerUseItem(int itemIndex) {
        Combatant[] targets = getAllCombatants();
        String result = player.useItem(itemIndex, targets);
        addToLog(result);

        String turnResult = player.takeTurn(targets);
        if (!turnResult.isEmpty()) {
            addToLog(turnResult);
        }

        return result;
    }

    public String playerPass() {
        String result = player.getName() + " pasa su turno.";
        addToLog(result);

        Combatant[] targets = getAllCombatants();
        String turnResult = player.takeTurn(targets);
        if (!turnResult.isEmpty()) {
            addToLog(turnResult);
        }

        return result;
    }

    public void processEnemyTurns() {
        Combatant[] targets = getAllCombatants();

        for (Enemy enemy : enemies) {
            if (enemy.isAlive()) {
                String action = enemy.takeTurn(targets);
                if (!action.isEmpty()) {
                    addToLog(action);
                }

                if (!player.isAlive()) {
                    addToLog(player.getDeathMessage());
                    battleEnded = true;
                    playerVictory = false;
                    return;
                }
            }
        }

        checkBattleEnd();
    }

    private void checkBattleEnd() {
        boolean allEnemiesDead = enemies.stream().allMatch(e -> !e.isAlive());

        if (allEnemiesDead) {
            battleEnded = true;
            playerVictory = true;
            addToLog(player.getVictoryMessage());
        } else if (!player.isAlive()) {
            battleEnded = true;
            playerVictory = false;
        }
    }

    private Combatant[] getAllCombatants() {
        List<Combatant> all = new ArrayList<>();
        all.add(player);
        all.addAll(enemies);
        return all.toArray(new Combatant[0]);
    }

    // Getters
    public Player getPlayer() { return player; }
    public List<Enemy> getEnemies() { return new ArrayList<>(enemies); }
    public List<Enemy> getAliveEnemies() {
        return enemies.stream().filter(Enemy::isAlive).collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
    }
    public List<String> getActionLog() { return new ArrayList<>(actionLog); }
    public boolean isBattleEnded() { return battleEnded; }
    public boolean isPlayerVictory() { return playerVictory; }
}
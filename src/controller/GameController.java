package controller;

import model.*;
import view.BattleView;
import java.util.List;

public class GameController {
    private BattleView view;
    private Battle currentBattle;

    public GameController() {
        this.view = new BattleView();
    }

    public void startGame() {
        view.displayWelcome();

        boolean playAgain = true;
        while (playAgain) {
            playBattle();
            playAgain = view.askPlayAgain();
        }

        view.displayGoodbye();
        view.close();
    }

    private void playBattle() {
        Player player = createPlayer();
        currentBattle = new Battle(player);

        view.displayBattleStart(currentBattle);

        while (!currentBattle.isBattleEnded()) {
            view.displayBattleState(currentBattle);

            int action = view.getPlayerAction();
            boolean validAction = processPlayerAction(action);

            if (!validAction) {
                continue;
            }

            if (currentBattle.isBattleEnded()) {
                break;
            }

            currentBattle.processEnemyTurns();
        }

        view.displayBattleEnd(currentBattle);
    }

    private Player createPlayer() {
        int classChoice = view.selectPlayerClass();
        String name = view.getPlayerName();

        if (name.isEmpty()) {
            name = "Héroe";
        }

        switch (classChoice) {
            case 1:
                return new Warrior(name);
            case 2:
                return new Explorer(name);
            default:
                return new Warrior(name);
        }
    }

    private boolean processPlayerAction(int action) {
        switch (action) {
            case 1: // Attack
                return handleAttack();

            case 2: // Use Item
                return handleUseItem();

            case 3: // Pass Turn
                String passResult = currentBattle.playerPass();
                view.displayMessage(passResult);
                return true;

            case 4: // Flee Battle
                view.displayMessage(currentBattle.getPlayer().getName() + " huye de la batalla!");
                return false;

            default:
                view.displayMessage("¡Acción inválida!");
                return false;
        }
    }

    private boolean handleAttack() {
        List<Enemy> aliveEnemies = currentBattle.getAliveEnemies();
        if (aliveEnemies.isEmpty()) {
            view.displayMessage("¡No hay enemigos que atacar!");
            return false;
        }

        int targetIndex = view.selectTarget(aliveEnemies);
        if (targetIndex == -1) {
            return false;
        }

        // Convert alive enemy index to original enemy list index
        Enemy selectedEnemy = aliveEnemies.get(targetIndex);
        List<Enemy> allEnemies = currentBattle.getEnemies();
        int originalIndex = allEnemies.indexOf(selectedEnemy);

        String result = currentBattle.playerAttack(originalIndex);
        view.displayMessage(result);
        return true;
    }

    private boolean handleUseItem() {
        List<Item> inventory = currentBattle.getPlayer().getInventory();
        if (inventory.isEmpty()) {
            view.displayMessage("¡No hay objetos disponibles!");
            return false;
        }

        int itemIndex = view.selectItem(inventory);
        if (itemIndex == -1) {
            return false;
        }

        String result = currentBattle.playerUseItem(itemIndex);
        view.displayMessage(result);
        return true;
    }
}
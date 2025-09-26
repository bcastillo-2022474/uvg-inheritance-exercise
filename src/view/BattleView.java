package view;

import model.*;
import java.util.List;
import java.util.Scanner;

public class BattleView {
    private Scanner scanner;

    public BattleView() {
        this.scanner = new Scanner(System.in);
    }

    public void displayWelcome() {
        System.out.println("==========================================");
        System.out.println("       ¡BIENVENIDO A LA ARENA DE BATALLA!");
        System.out.println("==========================================");
    }

    public int selectPlayerClass() {
        System.out.println("\nElige tu clase:");
        System.out.println("1. Guerrero (Vida Alta, Ataque Alto, Pocos Objetos)");
        System.out.println("2. Explorador (Vida Normal, Ataque Normal, Muchos Objetos)");
        System.out.print("Ingresa tu elección (1-2): ");

        int choice = getIntInput(1, 2);
        return choice;
    }

    public String getPlayerName() {
        System.out.print("Ingresa el nombre de tu personaje: ");
        return scanner.nextLine().trim();
    }

    public void displayBattleStart(Battle battle) {
        System.out.println("\n==========================================");
        System.out.println("              ¡COMIENZA LA BATALLA!");
        System.out.println("==========================================");

        System.out.println(battle.getPlayer().getStartMessage());

        for (Enemy enemy : battle.getEnemies()) {
            System.out.println(enemy.getStartMessage());
        }
        System.out.println();
    }

    public void displayBattleState(Battle battle) {
        System.out.println("\n--- ESTADO DE BATALLA ---");

        // Player status
        Player player = battle.getPlayer();
        System.out.println("JUGADOR: " + player.toString());
        if (!player.getInventory().isEmpty()) {
            System.out.print("Objetos: ");
            for (int i = 0; i < player.getInventory().size(); i++) {
                System.out.print((i + 1) + "." + player.getInventory().get(i).getName() + " ");
            }
            System.out.println();
        }

        // Enemies status
        System.out.println("\nENEMIGOS:");
        List<Enemy> enemies = battle.getEnemies();
        for (int i = 0; i < enemies.size(); i++) {
            Enemy enemy = enemies.get(i);
            String status = enemy.isAlive() ? enemy.toString() : enemy.getName() + " [MUERTO]";
            System.out.println((i + 1) + ". " + status);
        }

        // Action log
        System.out.println("\n--- ACCIONES RECIENTES ---");
        List<String> log = battle.getActionLog();
        if (log.isEmpty()) {
            System.out.println("Aún no hay acciones.");
        } else {
            for (String action : log) {
                System.out.println("• " + action);
            }
        }
        System.out.println();
    }

    public int getPlayerAction() {
        System.out.println("Elige tu acción:");
        System.out.println("1. Atacar");
        System.out.println("2. Usar Objeto");
        System.out.println("3. Pasar Turno");
        System.out.println("4. Huir de la Batalla");
        System.out.print("Ingresa tu elección (1-4): ");

        return getIntInput(1, 4);
    }

    public int selectTarget(List<Enemy> aliveEnemies) {
        if (aliveEnemies.isEmpty()) {
            System.out.println("¡No hay enemigos a los que atacar!");
            return -1;
        }

        System.out.println("Selecciona objetivo:");
        for (int i = 0; i < aliveEnemies.size(); i++) {
            System.out.println((i + 1) + ". " + aliveEnemies.get(i).getName());
        }
        System.out.print("Ingresa tu elección: ");

        return getIntInput(1, aliveEnemies.size()) - 1;
    }

    public int selectItem(List<Item> inventory) {
        if (inventory.isEmpty()) {
            System.out.println("¡No hay objetos disponibles!");
            return -1;
        }

        System.out.println("Selecciona objeto a usar:");
        for (int i = 0; i < inventory.size(); i++) {
            System.out.println((i + 1) + ". " + inventory.get(i).toString());
        }
        System.out.print("Ingresa tu elección: ");

        return getIntInput(1, inventory.size()) - 1;
    }

    public void displayMessage(String message) {
        System.out.println(message);
    }

    public void displayBattleEnd(Battle battle) {
        System.out.println("\n==========================================");
        if (battle.isPlayerVictory()) {
            System.out.println("           ¡VICTORIA!");
            System.out.println("¡Has derrotado a todos los enemigos!");
        } else {
            System.out.println("           ¡DERROTA!");
            System.out.println("Has sido derrotado...");
        }
        System.out.println("==========================================");
    }

    public boolean askPlayAgain() {
        System.out.print("\n¿Te gustaría jugar otra vez? (s/n): ");
        String input = scanner.nextLine().trim().toLowerCase();
        return input.equals("s") || input.equals("si") || input.equals("sí");
    }

    public void displayGoodbye() {
        System.out.println("\n¡Gracias por jugar Arena de Batalla!");
        System.out.println("¡Adiós, valiente guerrero!");
    }

    private int getIntInput(int min, int max) {
        while (true) {
            try {
                String input = scanner.nextLine().trim();
                int value = Integer.parseInt(input);
                if (value >= min && value <= max) {
                    return value;
                } else {
                    System.out.print("Por favor ingresa un número entre " + min + " y " + max + ": ");
                }
            } catch (NumberFormatException e) {
                System.out.print("Por favor ingresa un número válido: ");
            }
        }
    }

    public void close() {
        scanner.close();
    }
}
# Diagrama de Clases - Sistema de Batalla

## Descripción del Diseño

Este diagrama muestra la jerarquía de clases implementada para el sistema de batalla por turnos, siguiendo los principios de herencia y polimorfismo de la Programación Orientada a Objetos.

## Diagrama UML

```mermaid
classDiagram
    %% Clase base abstracta
    class Combatant {
        <<abstract>>
        - String name
        - int maxHealth
        - int currentHealth
        - int attackPower
        - boolean isAlive
        + attack(Combatant target) String
        + takeDamage(int damage) void
        + heal(int amount) void
        + getStartMessage()* String
        + getDeathMessage()* String
        + getVictoryMessage()* String
        + takeTurn(Combatant[] targets)* String
        + toString() String
        + equals(Object obj) boolean
    }

    %% Jerarquía de jugadores
    class Player {
        <<abstract>>
        - List~Item~ inventory
        - int strengthBoostTurns
        - int baseAttackPower
        + useItem(int itemIndex, Combatant[] targets) String
        + initializeInventory()* void
        + setStrengthBoostTurns(int turns) void
        + getInventory() List~Item~
    }

    class Warrior {
        + Warrior(String name)
        + initializeInventory() void
        + getStartMessage() String
        + getVictoryMessage() String
    }

    class Explorer {
        + Explorer(String name)
        + initializeInventory() void
        + getStartMessage() String
        + getVictoryMessage() String
    }

    %% Jerarquía de enemigos
    class Enemy {
        <<abstract>>
        - Random random
        + useSpecialAbility(Combatant[] targets)* String
        + selectTarget(Combatant[] targets) Combatant
        + takeTurn(Combatant[] targets) String
    }

    class Goblin {
        + Goblin()
        + useSpecialAbility(Combatant[] targets) String
        + getStartMessage() String
    }

    class GoblinBoss {
        + GoblinBoss()
        + useSpecialAbility(Combatant[] targets) String
        + getStartMessage() String
    }

    class Orc {
        + Orc()
        + useSpecialAbility(Combatant[] targets) String
        + getStartMessage() String
    }

    class OrcBoss {
        + OrcBoss()
        + useSpecialAbility(Combatant[] targets) String
        + getStartMessage() String
    }

    %% Sistema de ítems
    class Item {
        <<abstract>>
        # String name
        # String description
        + use(Combatant user, Combatant[] targets)* String
        + getName() String
        + getDescription() String
        + toString() String
    }

    class HealthPotion {
        - int healAmount
        + HealthPotion()
        + use(Combatant user, Combatant[] targets) String
    }

    class StrengthBoost {
        - int attackBoost
        - int duration
        + StrengthBoost()
        + use(Combatant user, Combatant[] targets) String
    }

    %% Lógica de batalla
    class Battle {
        - Player player
        - List~Enemy~ enemies
        - List~String~ actionLog
        - boolean battleEnded
        - boolean playerVictory
        - Random random
        + Battle(Player player)
        + playerAttack(int enemyIndex) String
        + playerUseItem(int itemIndex) String
        + playerPass() String
        + processEnemyTurns() void
        + addToLog(String action) void
        + getPlayer() Player
        + getEnemies() List~Enemy~
        + getAliveEnemies() List~Enemy~
        + getActionLog() List~String~
        + isBattleEnded() boolean
        + isPlayerVictory() boolean
    }

    %% Patrón MVC
    class BattleView {
        - Scanner scanner
        + BattleView()
        + displayWelcome() void
        + selectPlayerClass() int
        + getPlayerName() String
        + displayBattleStart(Battle battle) void
        + displayBattleState(Battle battle) void
        + getPlayerAction() int
        + selectTarget(List~Enemy~ aliveEnemies) int
        + selectItem(List~Item~ inventory) int
        + displayMessage(String message) void
        + displayBattleEnd(Battle battle) void
        + askPlayAgain() boolean
        + displayGoodbye() void
        + close() void
    }

    class GameController {
        - BattleView view
        - Battle currentBattle
        + GameController()
        + startGame() void
        - playBattle() void
        - createPlayer() Player
        - processPlayerAction(int action) boolean
        - handleAttack() boolean
        - handleUseItem() boolean
    }

    %% Relaciones de herencia
    Combatant <|-- Player
    Combatant <|-- Enemy
    Player <|-- Warrior
    Player <|-- Explorer
    Enemy <|-- Goblin
    Enemy <|-- Orc
    Goblin <|-- GoblinBoss
    Orc <|-- OrcBoss
    Item <|-- HealthPotion
    Item <|-- StrengthBoost

    %% Relaciones de composición/agregación
    Player *-- Item : "contiene 2-5"
    Battle *-- Player : "1"
    Battle *-- Enemy : "1-3"
    GameController o-- BattleView : "usa"
    GameController o-- Battle : "gestiona"

    %% Notas de implementación
    note for Warrior "HP: 120, ATK: 25\n2 ítems"
    note for Explorer "HP: 80, ATK: 18\n5 ítems"
    note for Goblin "HP: 40, ATK: 12\nPrecisión astuta"
    note for GoblinBoss "HP: 80, ATK: 20\nCuración + veneno"
    note for Orc "HP: 60, ATK: 18\nIra devastadora"
    note for OrcBoss "HP: 120, ATK: 28\nGrito de guerra"
    note for HealthPotion "Restaura 30 HP"
    note for StrengthBoost "+10 ATK por 3 turnos"
```

## Relaciones Principales

### Herencia
- **Combatant** es la clase abstracta base
- **Player** y **Enemy** extienden de Combatant
- **Warrior**, **Explorer** extienden de Player
- **Goblin**, **Orc** extienden de Enemy
- **GoblinBoss** extiende de Goblin
- **OrcBoss** extiende de Orc
- **HealthPotion**, **StrengthBoost** extienden de Item

### Composición/Agregación
- **Battle** contiene un Player y una lista de Enemies
- **Player** contiene una lista de Items
- **GameController** usa BattleView y Battle

### Polimorfismo
- Todos los combatientes implementan métodos abstractos con comportamientos específicos
- Los items se usan polimórficamente a través de la interfaz Item
- Los enemigos usan habilidades especiales específicas de su tipo

## Patrones de Diseño Aplicados

### MVC (Model-View-Controller)
- **Model**: Todas las clases de negocio (Combatant, Battle, Item, etc.)
- **View**: BattleView (toda la interfaz de usuario)
- **Controller**: GameController (coordina Model y View)

### Template Method
- La clase Combatant define el flujo general de combate
- Las subclases implementan métodos específicos (getStartMessage, etc.)

### Factory Method
- Battle genera enemigos aleatoriamente
- GameController crea jugadores según la selección

## Principios SOLID Aplicados

1. **Single Responsibility**: Cada clase tiene una responsabilidad específica
2. **Open/Closed**: Fácil agregar nuevos tipos de enemigos o items
3. **Liskov Substitution**: Cualquier Combatant puede usarse polimórficamente
4. **Interface Segregation**: Interfaces específicas para cada responsabilidad
5. **Dependency Inversion**: Controller depende de abstracciones, no implementaciones
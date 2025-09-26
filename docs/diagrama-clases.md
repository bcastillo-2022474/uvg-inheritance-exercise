# Diagrama de Clases - Sistema de Batalla

## Descripción del Diseño

Este diagrama muestra la jerarquía de clases implementada para el sistema de batalla por turnos, siguiendo los principios de herencia y polimorfismo de la Programación Orientada a Objetos.

## Diagrama UML

```
                           ┌─────────────────┐
                           │   <<abstract>>  │
                           │   Combatant     │
                           ├─────────────────┤
                           │ - name: String  │
                           │ - maxHealth: int│
                           │ - currentHealth:│
                           │   int           │
                           │ - attackPower:  │
                           │   int           │
                           │ - isAlive:      │
                           │   boolean       │
                           ├─────────────────┤
                           │ + attack()      │
                           │ + takeDamage()  │
                           │ + heal()        │
                           │ + getStartMsg() │
                           │ + getDeathMsg() │
                           │ + getVictoryMsg()│
                           │ + takeTurn()    │
                           │ + toString()    │
                           │ + equals()      │
                           └─────────────────┘
                                    │
                    ┌───────────────┴───────────────┐
                    │                               │
         ┌─────────────────┐               ┌─────────────────┐
         │   <<abstract>>  │               │   <<abstract>>  │
         │     Player      │               │     Enemy       │
         ├─────────────────┤               ├─────────────────┤
         │ - inventory:    │               │ - random:       │
         │   List<Item>    │               │   Random        │
         │ - strengthBoost │               ├─────────────────┤
         │   Turns: int    │               │ + useSpecial    │
         │ - baseAttack    │               │   Ability()     │
         │   Power: int    │               │ + selectTarget()│
         ├─────────────────┤               │ + takeTurn()    │
         │ + useItem()     │               └─────────────────┘
         │ + initInventory()│                       │
         │ + takeTurn()    │               ┌───────┴───────┐
         └─────────────────┘               │               │
                  │                ┌─────────────┐ ┌─────────────┐
         ┌────────┴────────┐        │   Goblin    │ │    Orc      │
         │                 │        ├─────────────┤ ├─────────────┤
┌─────────────┐   ┌─────────────┐   │ HP: 40      │ │ HP: 60      │
│   Warrior   │   │  Explorer   │   │ ATK: 12     │ │ ATK: 18     │
├─────────────┤   ├─────────────┤   ├─────────────┤ ├─────────────┤
│ HP: 120     │   │ HP: 80      │   │ + useSpecial│ │ + useSpecial│
│ ATK: 25     │   │ ATK: 18     │   │   Ability() │ │   Ability() │
│ Items: 2    │   │ Items: 5    │   │   (Precisión│ │   (Ira)     │
├─────────────┤   ├─────────────┤   │    Astuta)  │ │             │
│ + initInv() │   │ + initInv() │   └─────────────┘ └─────────────┘
└─────────────┘   └─────────────┘           │               │
                                            │               │
                                   ┌─────────────┐ ┌─────────────┐
                                   │ GoblinBoss  │ │  OrcBoss    │
                                   ├─────────────┤ ├─────────────┤
                                   │ HP: 80      │ │ HP: 120     │
                                   │ ATK: 20     │ │ ATK: 28     │
                                   ├─────────────┤ ├─────────────┤
                                   │ + useSpecial│ │ + useSpecial│
                                   │   Ability() │ │   Ability() │
                                   │   (Curación │ │   (Grito de │
                                   │    +Veneno) │ │    Guerra)  │
                                   └─────────────┘ └─────────────┘

┌─────────────────┐                ┌─────────────────┐
│   <<abstract>>  │                │     Battle      │
│      Item       │                ├─────────────────┤
├─────────────────┤                │ - player: Player│
│ - name: String  │                │ - enemies:      │
│ - description:  │                │   List<Enemy>   │
│   String        │                │ - actionLog:    │
├─────────────────┤                │   List<String>  │
│ + use()         │                │ - battleEnded:  │
│ + getName()     │                │   boolean       │
│ + getDesc()     │                │ - playerVictory:│
│ + toString()    │                │   boolean       │
└─────────────────┘                ├─────────────────┤
         │                         │ + playerAttack()│
   ┌─────┴─────┐                   │ + playerUseItem()│
   │           │                   │ + playerPass()  │
┌─────────┐ ┌─────────┐            │ + processEnemy  │
│ Health  │ │Strength │            │   Turns()       │
│ Potion  │ │ Boost   │            │ + checkBattleEnd│
├─────────┤ ├─────────┤            │ + addToLog()    │
│ +30 HP  │ │ +10 ATK │            └─────────────────┘
│         │ │ 3 turnos│
└─────────┘ └─────────┘

                     ┌─────────────────┐
                     │   BattleView    │
                     ├─────────────────┤
                     │ - scanner:      │
                     │   Scanner       │
                     ├─────────────────┤
                     │ + displayWelcome│
                     │ + selectPlayer  │
                     │   Class()       │
                     │ + getPlayerName │
                     │ + displayBattle │
                     │   Start()       │
                     │ + displayBattle │
                     │   State()       │
                     │ + getPlayerAct  │
                     │   ion()         │
                     │ + selectTarget()│
                     │ + selectItem()  │
                     │ + displayMsg()  │
                     │ + displayBattle │
                     │   End()         │
                     │ + askPlayAgain()│
                     │ + displayGoodbye│
                     └─────────────────┘
                              │
                              │ uses
                              ▼
                     ┌─────────────────┐
                     │ GameController  │
                     ├─────────────────┤
                     │ - view:         │
                     │   BattleView    │
                     │ - currentBattle:│
                     │   Battle        │
                     ├─────────────────┤
                     │ + startGame()   │
                     │ + playBattle()  │
                     │ + createPlayer()│
                     │ + processPlayer │
                     │   Action()      │
                     │ + handleAttack()│
                     │ + handleUseItem │
                     │   ()            │
                     └─────────────────┘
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
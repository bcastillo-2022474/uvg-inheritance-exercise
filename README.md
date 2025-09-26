# Sistema de Batalla - Juego de Rol por Turnos

## Descripción

Implementación de un juego de batalla por turnos que demuestra los principios de Programación Orientada a Objetos, incluyendo herencia, polimorfismo y el patrón arquitectural MVC.

## Características Principales

### 🎮 Gameplay
- **Combate por turnos** entre jugador y 1-3 enemigos aleatorios
- **Dos clases de jugador**: Guerrero (tanque) y Explorador (versátil)
- **Sistema de ítems** limitados con efectos temporales
- **Registro de acciones** de las últimas 3 jugadas
- **Interfaz completamente en español**

### 🏗️ Arquitectura
- **Patrón MVC estricto**: Separación clara de responsabilidades
- **Herencia multi-nivel**: Jerarquías de combatientes y objetos
- **Polimorfismo**: Comportamientos específicos por tipo
- **Encapsulación**: Atributos protegidos con getters/setters

### 👹 Enemigos Implementados
1. **Goblin**
   - Normal: Precisión astuta
   - Jefe: Curación + veneno
2. **Orco**
   - Normal: Ira devastadora
   - Señor de la Guerra: Grito de guerra + golpe aplastante

## Estructura del Proyecto

```
inheritance-oop/
├── src/
│   ├── Main.java                    # Punto de entrada
│   ├── model/                       # 📊 Lógica de negocio
│   │   ├── Combatant.java          # Clase base abstracta
│   │   ├── Player.java             # Jugador abstracto
│   │   ├── Warrior.java            # Guerrero
│   │   ├── Explorer.java           # Explorador
│   │   ├── Enemy.java              # Enemigo abstracto
│   │   ├── Goblin.java + GoblinBoss.java
│   │   ├── Orc.java + OrcBoss.java
│   │   ├── Item.java               # Ítem abstracto
│   │   ├── HealthPotion.java       # Poción de vida
│   │   ├── StrengthBoost.java      # Impulso de fuerza
│   │   └── Battle.java             # Motor de batalla
│   ├── view/                        # 🎨 Interfaz de usuario
│   │   └── BattleView.java         # UI (únicos System.out.println)
│   └── controller/                  # 🎮 Control de flujo
│       └── GameController.java     # Coordinador MVC
├── docs/                            # 📚 Documentación
│   ├── diagrama-clases.md          # Diagrama UML completo
│   ├── requisitos.md               # Análisis de requisitos
│   └── README.md                   # Este archivo
└── out/                             # 🔧 Archivos compilados
```

## Instalación y Ejecución

### Prerrequisitos
- Java 8 o superior
- Terminal/línea de comandos

### Pasos

1. **Clonar el repositorio**
   ```bash
   git clone <url-del-repositorio>
   cd inheritance-oop
   ```

2. **Compilar el proyecto**
   ```bash
   mkdir -p out
   javac -d out src/**/*.java src/*.java
   ```

3. **Ejecutar el juego**
   ```bash
   cd out
   java Main
   ```

## Cómo Jugar

1. **Selecciona tu clase**:
   - **Guerrero**: Alta resistencia, pocos ítems
   - **Explorador**: Equilibrado, muchos ítems

2. **Ingresa el nombre** de tu personaje

3. **En cada turno puedes**:
   - **Atacar**: Causa daño a un enemigo
   - **Usar ítem**: Consume un objeto del inventario
   - **Pasar turno**: Salta tu turno
   - **Huir**: Abandona la batalla

4. **Objetivo**: Derrota a todos los enemigos para ganar

## Principios de Diseño Aplicados

### SOLID
- **S**ingle Responsibility: Cada clase tiene una responsabilidad específica
- **O**pen/Closed: Fácil extensión sin modificar código existente
- **L**iskov Substitution: Subclases intercambiables con sus bases
- **I**nterface Segregation: Interfaces específicas y cohesivas
- **D**ependency Inversion: Dependencias hacia abstracciones

### Patrones de Diseño
- **MVC**: Separación clara Modelo-Vista-Controlador
- **Template Method**: Flujo base en Combatant, especialización en subclases
- **Factory Method**: Generación automática de enemigos

### Herencia y Polimorfismo
```java
// Polimorfismo en acción
Combatant[] fighters = {warrior, goblin, orcBoss};
for (Combatant fighter : fighters) {
    System.out.println(fighter.getStartMessage()); // Comportamiento específico
}
```

## Cumplimiento de Requisitos Académicos

| Criterio | Estado | Observaciones |
|----------|---------|---------------|
| ✅ Herencia multi-nivel | Completo | 3-4 niveles de jerarquía |
| ✅ Polimorfismo | Completo | Override en todos los métodos virtuales |
| ✅ MVC estricto | Completo | Sin System.out.println fuera de Vista |
| ✅ Enemigos + jefes | Completo | 2 tipos × 2 variantes = 4 enemigos |
| ✅ Sistema de ítems | Completo | Efectos permanentes y temporales |
| ✅ Combate por turnos | Completo | 1-3 enemigos, log de acciones |
| ✅ Buenas prácticas | Completo | toString, equals, encapsulación |
| ❌ Penalizaciones | Ninguna | Sin while(true), sin prints dispersos |

## Posibles Extensiones

### Funcionalidades Adicionales (+15 pts)
- **Interfaz gráfica**: JavaFX o Swing
- **Carga desde CSV**: Configuración de enemigos y ítems
- **Sistema de niveles**: Experiencia y progresión
- **Más tipos de enemigo**: Dragones, esqueletos, etc.
- **Habilidades de jugador**: Hechizos, combo de ataques

### Mejoras Técnicas
- **Persistencia**: Guardar/cargar partidas
- **Configuración**: Archivos de properties
- **Testing**: JUnit para pruebas automatizadas
- **Documentación**: Javadoc completo

## Autor

Desarrollado como parte del curso CC2008 - Introducción a la Programación Orientada a Objetos, Universidad del Valle de Guatemala, Semestre II 2025.

---

**Nota**: Este proyecto demuestra el uso efectivo de conceptos fundamentales de POO y está diseñado específicamente para cumplir con los criterios de evaluación académica establecidos.
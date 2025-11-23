# 🏢 3 days to save the world    — Jeu 2D en Java

**3 days to save the world ** est un jeu en 2D se déroulant dans un bureau.  
Le joueur incarne un employé qui doit accomplir des missions quotidiennes, interagir avec l’environnement, et faire des choix impactant directement la fin du jeu.

Ce projet a été développé en Java avec **libGDX**, **LWJGL3** et **IdealUI**, dans le cadre du module **T-JAV-501**.

---

## 📚 Table des matières

 [Fonctionnalités](#-fonctionnalités)  
 [Contrôles](#-contrôles)  
 [Installation & Lancement](#-installation--lancement)  
 [Tests & Couverture Jacoco](#-tests--couverture-jacoco)  
 [Structure du projet](#-structure-du-projet)  
 [Technologies](#-technologies)  
 [Équipe](#-équipe)  


---

## ✨ Fonctionnalités

- 👣 Déplacement du joueur dans un environnement 2D  
- 🗨️ Interactions via la touche **E**  
- 🗂️ Missions journalières à accomplir  
- 🔀 Choix du joueur influençant l’histoire et la fin  
- 🧩 Mini-jeux intégrés :
  - Filtrage  
  - Memory  
  - Snake  
  - Anti-virus  
- 🖥️ Interface graphique avec IdealUI  
- 🗺️ Maps créées avec **Tiled (TMX / TSX)**  

---

## 🎮 Contrôles

| Action                 | Touche                   |
|------------------------|--------------------------|
| Se déplacer            | Flèches directionnelles |
| Interagir              | `E`                      |

---

## 🚀 Installation & Lancement

### 🔧 Prérequis

- Java **17+**
- Terminal ou IDE (IntelliJ recommandé)
- Gradle (inclus via `gradlew`)

## 🚀 Lancer le jeu (via le Launcher)

### ✔️ Via IntelliJ (méthode recommandée)

1. Ouvrir le projet dans **IntelliJ IDEA**
2. Dans l’arborescence, naviguer vers :  
   `lwjgl3/src/main/java/com.popoline.lwjgl3/`
3. Ouvrir le fichier **Lwjgl3Launcher.java**
4. Cliquer sur **Run ▶️** pour lancer le jeu

Le jeu démarre immédiatement via le launcher LWJGL3.


---

## 🧪 Tests & Couverture Jacoco

Le projet inclut :

- Tests unitaires (`core/src/test/java/`)
- Un script pour exécuter les tests
- Un rapport de couverture généré par **Jacoco**

### ▶️ Lancer les tests

#### Via Gradle :

\`\`\`bash
./gradlew test
\`\`\`

#### Via le script Windows :

\`\`\`bash
run-tests.bat
\`\`\`

---

## 📊 Générer le rapport de couverture Jacoco

Toujours depuis la racine du projet :

### Windows :

\`\`\`bash
.\gradlew :core:jacocoTestReport
\`\`\`

### Linux / Mac :

\`\`\`bash
./gradlew :core:jacocoTestReport
\`\`\`

### 📁 Rapport généré ici :

\`\`\`text
core/build/reports/jacoco/test/html/index.html
\`\`\`

---

## 🗂 Structure du projet

\`\`\`text
assets/
 ├─ accueil/
 ├─ filtrageGame/
 ├─ fonts/
 └─ maps/
      ├─ objets/
      ├─ *.tmx
      └─ *.tsx

core/
 ├─ build/                     
 └─ src/
      ├─ main/java/com.popoline.core/
      │    ├─ miniJeux/
      │    │    ├─ filtrageGame/
      │    │    ├─ memoryGame/
      │    │    ├─ snakeGame/
      │    │    └─ virusGame/
      │    ├─ objetsBureau/
      │    ├─ personnageInteractif/
      │    ├─ personnage/
      │    ├─ gdx/
      │    ├─ globalGraphic/
      │    ├─ DayManager.java
      │    ├─ MiniGameManager.java
      │    ├─ Mission.java
      │    ├─ Tuto.java
      │    └─ Main.java
      └─ test/java/com.popoline.core/
           ├─ OfficeTest.java
           ├─ PlayerTest.java
           └─ TutoTest.java

lwjgl3/
 └─ src/main/java/com.popoline.lwjgl3/
      ├─ Lwjgl3Launcher.java
      └─ StartupHelper.java
\`\`\`

---

## 🧰 Technologies

- Java 17  
- libGDX  
- LWJGL3  
- IdealUI  
- Gradle  
- JUnit  
- Jacoco  
- Tiled (pour les maps)  


---

## 👨‍💻 Équipe

Projet réalisé par:

- Appoline Vautrin
- Stephanie Gadko
- Adrian Markov



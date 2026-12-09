# Graph Editor — ENSISA

**Projet de groupe — Architecture des Interfaces Homme-Machine (IHM)**

Développement d'une application interactive d'édition de graphes non orientés en JavaFX, dans le cadre des travaux pratiques d'IHM à l'ENSISA.

## 1. Présentation du projet

L'objectif est de développer progressivement une application permettant à l'utilisateur de créer et manipuler des graphes non orientés.

Le projet est organisé en trois parties :

- **TP1 :** Conception du modèle conceptuel et création de l'interface permettant de placer et déplacer des sommets.
- **TP2 :** Évolution du modèle conceptuel et de l'interface.
- **TP3 :** Implémentation d'une fonctionnalité complémentaire.

Les objectifs globaux annoncés dans le sujet comprennent la manipulation directe, les commandes annulables et les animations.

## 2. Technologies utilisées

| Technologie | Utilisation |
|---|---|
| Java 17 | Langage de programmation |
| JavaFX 21.0.6 | Interface graphique |
| FXML | Définition de l'interface |
| CSS | Mise en forme de l'interface |
| Maven | Gestion des dépendances et compilation |
| JUnit 5 | Tests unitaires |
| Git / GitHub | Gestion de versions et travail collaboratif |

## 3. Architecture logicielle

Le projet repose sur le modèle MVC (Model-View-Controller).

```text
fr.ensisa.grapheditor
│
├── Main.java
│
├── model/
│   ├── Graph.java
│   ├── Vertex.java
│   └── Edge.java
│
├── view/
│   └── GraphEditorView.java
│
├── controller/
│   ├── MainController.java
│   └── EditorController.java
│
├── service/
│   └── GraphService.java
│
└── command/
    ├── Command.java
    ├── AddVertexCommand.java
    └── MoveVertexCommand.java
```

### Model

Contient les données et la logique métier du graphe.

- `Graph` : gestion des sommets et des arêtes.
- `Vertex` : représentation d'un sommet et de ses coordonnées.
- `Edge` : représentation d'une arête non orientée entre deux sommets.

Les propriétés JavaFX observables sont utilisées pour permettre la synchronisation entre le modèle et l'interface.

### View

Responsable de la représentation graphique du graphe et de l'interface utilisateur.

- `GraphEditorView` : vue de l'éditeur graphique.
- `main-view.fxml` : structure de la fenêtre principale.
- `style.css` : présentation visuelle.

### Controller

Assure la communication entre le modèle et la vue et gère les interactions de l'utilisateur.

- `MainController` : coordination de la fenêtre principale.
- `EditorController` : gestion des interactions avec l'éditeur.

### Service et Command

Packages prévus pour organiser les opérations métier et les commandes annulables dans les prochaines étapes.

## 4. État d'avancement

### TP1 — Première étape

- [x] Création de la structure Maven.
- [x] Configuration de Java 17 et JavaFX.
- [x] Mise en place du module Java.
- [x] Création du modèle `Vertex`.
- [x] Création du modèle `Edge`.
- [x] Création du modèle `Graph`.
- [x] Utilisation des propriétés JavaFX observables.
- [x] Gestion des listes observables de sommets et d'arêtes.
- [x] Compilation Maven réussie.

### Fonctionnalités restantes

- [ ] Création de la fenêtre principale.
- [ ] Construction de l'interface avec FXML.
- [ ] Création de la zone de dessin.
- [ ] Ajout de sommets par clic.
- [ ] Déplacement des sommets.
- [ ] Mise en place des Data Bindings entre le modèle et la vue.
- [ ] Tests unitaires.
- [ ] Documentation technique.

Les fonctionnalités des TP2 et TP3 seront ajoutées progressivement.

## 5. Installation et compilation

### Prérequis

- JDK 17 ou supérieur compatible avec la configuration du projet.
- Maven.
- Git.

### Récupération du projet

```bash
git clone https://github.com/beckbrel-dotcom/TP_Archi_Ihm.git
cd TP_Archi_Ihm
```

### Compilation

```bash
mvn clean compile
```

### Tests

```bash
mvn test
```

Le lancement de l'application sera documenté une fois l'interface FXML initialisée.

## 6. Organisation du travail collaboratif

Le développement est réalisé en groupe de trois étudiants.

Les contributions sont organisées autour des différentes responsabilités du projet :

- Modèle et logique métier.
- Interface graphique et ergonomie.
- Contrôleurs et interactions utilisateur.

Les modifications doivent être intégrées progressivement après vérification et compilation.

## 7. Objectif final

Obtenir une application d'édition de graphes non orientés :

- Respectant l'architecture MVC.
- Utilisant les mécanismes de Data Binding de JavaFX.
- Présentant une interface intuitive.
- Permettant la manipulation directe des graphes.
- Évolutive et maintenable.
- Documentée et testée.

---

**ENSISA — Architecture des Interfaces Homme-Machine — 2026**

Projet réalisé dans le cadre des travaux pratiques JavaFX.
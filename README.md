# Optimisation de collecte des déchets par théorie des graphes

Projet Java réalisé dans le cadre d'un module de théorie des graphes. L'objectif est de modéliser une commune sous forme de graphe afin d'optimiser les tournées de collecte des déchets, la gestion des points de collecte et la planification des passages par secteur.

## Objectifs du projet

Le programme permet de travailler sur plusieurs problématiques classiques de théorie des graphes appliquées à un cas concret :

- représentation d'un réseau routier sous forme de graphe pondéré ;
- recherche d'itinéraires de collecte ;
- étude de tournées eulériennes selon différents types de rues ;
- optimisation de passages par points de collecte ;
- planification des jours de collecte par coloration de graphes.

## Fonctionnalités principales

### Thème 1 — Itinéraires et tournées

- Chargement d'un réseau routier depuis des fichiers de test.
- Calcul d'itinéraires de collecte.
- Étude de cas non orientés, orientés et mixtes.
- Utilisation d'approches liées aux graphes eulériens.

### Thème 2 — Optimisation des points de collecte

- Approche du plus proche voisin.
- Approche par arbre couvrant de poids minimum (MST).
- Découpage des tournées selon des contraintes de capacité.

### Thème 3 — Planification des secteurs

- Modélisation de secteurs communaux.
- Application d'une coloration de graphe.
- Planification de passages en évitant que deux secteurs voisins soient collectés le même jour.

## Technologies utilisées

- Java
- Programmation orientée objet
- Console Java
- Algorithmes de graphes

## Structure du projet

```text
collecte-dechets-graphes-java/
├── data/                  # Fichiers de test et données utilisées par le programme
├── docs/                  # Notes complémentaires
├── src/main/java/         # Code source Java
│   ├── graphe/            # Classes principales du graphe
│   ├── theme1/            # Itinéraires et tournées
│   ├── theme2/            # MST et plus proche voisin
│   ├── theme3/            # Coloration et secteurs
│   ├── Scenario/          # Menus et scénarios d'exécution
│   ├── UtilisateurP/      # Gestion côté utilisateur
│   └── Main.java          # Point d'entrée du programme
├── .gitignore
├── compile_and_run.bat    # Lancement rapide sous Windows
├── compile_and_run.sh     # Lancement rapide sous Linux/macOS
└── README.md
```

## Lancer le projet

### Méthode simple sous Windows

Double-cliquer sur :

```text
compile_and_run.bat
```

Ou exécuter dans un terminal :

```bash
compile_and_run.bat
```

### Méthode manuelle

Depuis la racine du projet :

```bash
javac -encoding UTF-8 -d out $(find src/main/java -name "*.java")
java -cp out Main
```

Sous Windows PowerShell :

```powershell
Get-ChildItem -Recurse src/main/java -Filter *.java | ForEach-Object { $_.FullName } > sources.txt
javac -encoding UTF-8 -d out @sources.txt
java -cp out Main
Remove-Item sources.txt
```

## Données de test

Les fichiers utilisés par le programme sont placés dans le dossier `data/`. Ils contiennent notamment :

- les rues et distances ;
- les points de collecte ;
- les contenances ;
- les tournées de test ;
- les communes et secteurs utilisés pour la planification.

## Compétences mises en avant

- Modélisation d'un problème réel sous forme de graphe.
- Implémentation d'algorithmes en Java.
- Manipulation de fichiers de données.
- Programmation orientée objet.
- Analyse de complexité et comparaison d'approches algorithmiques.
- Construction d'un programme console structuré avec plusieurs scénarios.

## Exemple de description pour un CV

**Projet Java — Optimisation de collecte des déchets par théorie des graphes**  
Modélisation d'un réseau routier en graphe pondéré, calcul de tournées de collecte, utilisation d'algorithmes eulériens, MST, plus proche voisin et coloration de graphes pour la planification des passages.

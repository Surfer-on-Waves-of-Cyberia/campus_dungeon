# Campus Dungeon

Ein textbasiertes Adventure-Spiel auf dem Campus der Hochschule, entwickelt im Rahmen des Kurses *Programmiermethoden und Werkzeuge 2* (Sommersemester 2026) als Simulation des Studentenlebens

## Über das Spiel

Der Hauptziel ist, als Student durch den Semester zu überleben. Der Spieler bewegt sich als Student durch verschiedene Orte auf dem Campus (Mensa, Bibliothek, Hörsaal, Prüfungsamt, ...) und interagiert über Text-Kommandos mit der Welt. Manchmal trifft er jemandem und kriegt neue Infos über die anstehenden Veranstaltungen oder Prüfungen. Manchmal muss er sich auch Auf Prüfungen vorbereiten und diese bestehen, nicht ohne jeglicher Hilfsmitteln :-).

## Projektdesign

Der Projekt beinhaltet verschiedene Module, die miteinander verknüpft sind:

1. Modul `world` (**Welt/Campus**): verwaltet die Geographie des Spieles
2. Modul `core`:
    1. `GameLoop`: steuert das gesamte Spiel, verarbeitet Eingaben, koordiniert Module, aktualisiert den Spielzustand, gibt Ergebnisse aus
    2. `Command`: repräsentiert den vom Spieler eingegebenen Befehl (Verb + Ziel)
    3. `CommandParser`: verarbeitet die Spielereingabe, validiert und normalisiert sie und erzeugt daraus ein `Command`
    4. `GameState`: speichert den Spielzustand und die Spielvariablen
    5. `GameEvent`: Abstraktion eines Ereignisses, das den Spielzustand ändert; wird von `TestStressEvent` implementiert
    6. `OutputRenderer`: Abstraktion der Ausgabe; wird vom `ConsoleOutputRenderer` für Konsolenausgabe implementiert
3. Modul `npc` (**NPCs und Dialoge**): verwaltet NPC-Stimmungen, verzweigte Dialoge, Spielerantworten und stimmungsabhängige Reaktionen
4. Modul `assessment` (**Prüfungen und Quiz**): verwaltet Fragen, Punktestände und Prüfungsergebnisse

## Team

| Person             | Modul                                         | Committer-Name(n)      |
| --------------------| -----------------------------------------------| ------------------------|
| Paul Voht          | Welt/Campus (`Location`, `Campus`, `Command`) | Paul Voht              |
| Noor E Amna        | *(Modul ergänzen)*                            | NooreAmna, Noor E Amna |
| Vladyslav Hnatenko | Game State & Loop - Core-Modul                | Vladyslav Hnatenko     |
| Karina Sisoeva     | Core/Renderer (GameState, Inventar, Konsolen- und GUI-Ausgabe)                            | Karina Sisoeva         |
| Jonas Herbert      | NPCs & Dialoge                                | Jonas Herbert          |

Die vollständige Zuordnung von Committer-Namen zu FD-Nummern findet sich in [`team.csv`].

## Projektstruktur

    src/main/java/de/hsfulda/campusdungeon/
    ├── assessment/ # Exam, Question, QuizEngine, Prüfungsevents
    ├── core/       # GameLoop, Commands, Spielzustand und Ausgabe
    ├── npc/        # NPCs, Stimmung, Dialogbäume und Reaktionen
    └── world/      # Location und Campus

    src/test/java/de/hsfulda/campusdungeon/
    ├── assessment/ # Unittests zum Prüfungsmodul
    ├── core/       # Unittests zum Core-Modul
    ├── npc/        # Unittests zum NPC-Modul
    └── world/      # Unittests zum Welt-Modul

## Bauen und Testen

Voraussetzung: Java 17+, Maven.

    mvn compile   # Produktivcode kompilieren
    mvn test      # Unittests ausführen

Das Spiel kann anschließend aus der IDE über `CampusDungeonApplication` oder im Terminal gestartet werden:

    java -cp target/classes de.hsfulda.campusdungeon.CampusDungeonApplication

## Spielbefehle

| Befehl             | Funktion                                      |
| ------------------ | --------------------------------------------- |
| `geh <ort>`        | Zu einem direkt verbundenen Campus-Ort gehen |
| `personen`         | NPCs am aktuellen Ort anzeigen                |
| `rede <name>`      | Einen Dialog mit einem NPC beginnen           |
| `antwort <nummer>` | Eine nummerierte Dialogantwort auswählen      |
| `inventar`         | Das Inventar anzeigen                         |
| `quit`             | Das Spiel beenden                             |

NPC-Namen können vollständig oder als Kurzname eingegeben werden. Beispielsweise startet `rede erna` in der Mensa einen Dialog mit Mensa-Erna. Sarah befindet sich in der Bibliothek und Prof. Grimmig im Hörsaal.

## Entwicklungs-Workflow

- Jeder arbeitet auf einem eigenen Feature-Branch (`feature-<name>`)
- Änderungen werden per Merge Request in `master` integriert
- `master` ist geschützt, kein direkter Push möglich
- Commit-Konventionen: 
  - optionale Präfixe `feat:`, `test:`; 
  - Pflicht-Präfix `refactoring: ` für reine Refactoring-Commits;
  - `fix:` und `docs:` sind am Ende als unnötig zusammenzufassen.
- Da der Runner für persönliche Forks nicht eingestellt ist, muss es nach jedem Push mit `mvn clean test` manuell getestet werden.

## Checklisten für die Bewertung

**Abgabetermin:** 20. Juli 2026, 23:59 Uhr MEZ

- [x] **Mindestgröße:** mindestens 4 Personen.
- [x] **Repository:** *eigenes* Projekt-Repository in Gruppe von Projekten.
- [x] **Namenskonvention:** eindeutiger Gruppenname.
- [x] **CI/CD:** `.gitlab-ci.yml` im ersten Commit erstellt und angepasst.
- [x] **Runner:** der Runner `#3907 (-JK4GOkP)`.
- [ ] **team.csv:** Die Datei ist im letzten Commit des `master`/`main`-Branches absolut aktuell.
- [x] **Test-Isolierung:** Alle Unittest-Dateien liegen in einer eigenen Verzeichnishierarchie (z. B. `src/test/**`). 

### Checkliste Vlad (frei für alle kopierbar und nutzbar)

Jede Person wird einzeln bewertet. Die Bewertung basiert ausschließlich auf Commits, die vom letzten Commit des Haupt-Branches (`master`/`main`) erreichbar sind. Offene Branches oder "Squash-Commits" zählen nicht!

- [x] **Branching:** Mindestens einen eigenen Branch angelegt.
- [x] **Merging:** Mindestens 2 Merges des eigenen Branches in den Standard-Branch (`master`/`main`) durchgeführt.
- [x] **Commit-Volumen:** Mindestens 50 eigene Commits und dabei mindestens die Hälfte von der maximalen Anzahl an Commits innerhalb des Teams.
- [ ] **Refactoring-Anteil:** mindestens 20% der Commits, *keine* funktionalen Änderungen.
- [ ] **Unittest-Anteil:** mindestens 20% der Commits, betrifft Dateien mit der Namenskonvention `*Test.*`.
- [ ] **Clean Commits & CI-Pipeline:** keine Squash-Commits und keine nicht von CI/CD geprüfte Commits.

## Hinweise zur Vorlage

Die ursprüngliche Projekt-Vorlage mit Setup-Anleitung (Fork-Anleitung, team.csv-Format etc.) befindet sich weiterhin in [`Vorlage.md`].

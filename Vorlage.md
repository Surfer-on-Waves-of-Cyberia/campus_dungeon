# Vorlage für Gruppenprojekte
## Projekt anlegen
### Fork

- forken Sie dieses Projekt **mit einem anderen Namen** in die Gruppe [Gruppen-Projekte](https://git-ce.rwth-aachen.de/hs-fulda-programmiermethoden_und_werkzeuge/2025-sose/projects)


- für **Java**-Projekte benennen Sie die Datei `.gitlab-ci_java.yml` nach `.gitlab-ci.yml` um.

- für **C**-Projekte benennen Sie die Datei `.gitlab-ci_c.yml` nach `.gitlab-ci.yml` um.

- Für Projekte in anderen Programmiersprachen müssen sie selbst eine passende  `.gitlab-ci.yml` anlegen, vorzugsweise auf Basis eines geeigneten Build-Containers.
Lassen Sie sich von [einer KI](https://duck.ai/chat) dabei helfen.

***Diese Änderung muss ihr erster eigener Commit im Repository sein!***

- Ändern Sie die Datei `team.csv` wie im folgenden Beschrieben.

### Neues Projekt
Legen Sie in der Gruppe [Gruppen-Projekte](https://git-ce.rwth-aachen.de/hs-fulda-programmiermethoden_und_werkzeuge/2025-sose/projects) ein neues Projekt an.

- Erzeugen Sie die Datei `.gitlab-ci.yml` mit Ihrem ersten Commit.
Lassen Sie sich von [einer KI](https://duck.ai/chat) beim erstellen dieser Datei helfen.

- Erzeugen Sie die Datei `team.csv` wie im folgenden Beschrieben.

Überprüfen Sie in der ![Pipeline-Ansicht](https://i.sstatic.net/QZCgUrnZ.png), dass das CI-System in Ihrem neuen Projekt arbeitet.   

## Identifikation

- Fügen Sie in der Datei `team.csv` für jedes Teammitglied eine Zeile ein. 
Diese Zeile besteht aus Ihrem *COMMITTER-NAME*, wie er von dem Befehl `git shortlogs --no-merges` angezeigt wird und durch ein Komma getrennt Ihrer *FD-NUMMER* (klein geschrieben, **nicht** Ihre Matrikelnummer).

- Sollten Sie verschiedene *Committer-Namen* verwendet haben tragen Sie  für **jede Variante** eine weitere Zeile ein. 
So eine Zeile wird auch benötigt, wenn der Committer-Name Ihre FD-Nummer ist, in diesem fall steht Ihre FD-Nummer zwei mal in dieser Zeile. 

- Groß-/Kleinschreibung bei den COMMITTER-NAME beachten!
Committer-Namen, die sich nur in der Groß/Kleinschreibung Unterscheiden benötigen jeweils eine eigenen Eintrag in der `team.csv`. 

Beispiel:

    COMMITTER-NAME, FD-NUMMER
    Thomas Papendieck, fdai0127
    PapendieckT, fdai0127
    fdai0127, fdai0127
    FDAI0127, fdai0127


## Bewertung der Commits

Es gelten die Kriterien, wie ich sie in der ersten Vorlesung kommuniziert hatte. 
Beachten Sie darüber hinaus folgendes:

- Jede Student:In wird einzeln bewertet.

- Meine Bewertung basiert auf den Commits, die vom letzten Commit im Standard-Branch des Repositories (`master` bzw. `main`) erreichbar sind. "Squash-Commits" zum Mergen in den Standard-Branch sind also von Nachteil.

- Jede Student:In soll mindestens einen eigenen Branch anlegen und es muss insgesamt mindestens 2 Merges ihre[s|r] Branches in den Standard-Branch geben.
Diese Merges sollten als *MergeRequest* in Gitlab initiiert werden.

- Commits in offenen Branches, die nicht in den Standard-Branch des Repositories (`master` bzw. `main`) gemerged sind bleiben für die Bewertung unberücksichtigt.

- Jede Student:In muss mindestens 50 Commits (exclusive Merges) beisteuern. Achten Sie auf ein ausgewogenes Verhältnis der beigetragenen Commits innerhalb des Teams!

### Spezielle Commits 
- Merge-Commits werden für die folgenden Bewertungen grundsätzlich nicht gezählt.
- Die Commits, die Sie zum Projekt bei tragen müssen mindestens zu je 20% *Refactorings* und *Unittest* sein. 
- Diese Anforderung gilt für **jede** Teilnehmer:In. Diese speziellen Commits tragen jeweils 10% zur Ihrer Gesamtbewertung bei. 
- Refactoring-Commits können nicht gleichzeitig Unittest-Commits sein.

#### Refactoring-Commits

- Kennzeichnen Sie Refactoring-Commits mit dem Prefix `refactoring: ` in der Commit-Message (alles klein, inklusive Leerzeichen nach dem Doppelpunkt) gefolgt von der eigentlichen Commit-Nachricht. 

- Solche Commits dürfen keine funktionalen Änderungen enthalten.

- Erzeugen Sie separate Commits für Refactorings im Produktiv-Code und im Test-Code.

- Refactoring-Commits, die sowohl Unittests- wie auch Produktions-Code ändern dürfen ausschließlich die Signatur einer Prozedur ändern, die im  `/* act */` Teil der Unittests genutzt wird`

#### Unittest-Commits

- Dateien mit Unittests müssen entweder `test_*.*` oder `*Test.*` benannt werden. 
- Als "Unittests-Commits" werte ich solche Commits, die **NICHT** mit `refactoring: ` gekennzeichnet sind und die Änderungen an Dateien mit dieser Namenskonvention haben, die nicht nur Kommentare sind. 
- Zusammengehörende Änderungen an Unittest-Code und Produktiv-Code im selben Commit sind hier ausdrücklich erwünscht.

- Unittest-Dateien, die sich in den selben Verzeichnissen wie die getesteten Dateien befinden, also nicht in einer eigenen Verzeichnishirarchie (`src/test/**`), führen zur Halbierung der Bewertung (2% statt 4%).

### ***CLEAN COMMITS SIND PFLICHT***
- Puschen Sie ***jeden Commit separat*** in Ihr Gruppenprojet-Repository auf Gitlab, so das jeder Commit auf vom Gitlab-CI-System getestet wird.
- Es dürfen maximal 30% aller Commits ohne Gitlab-CI-Ergebnis sein, also gemeinsam mit nachfolgenden Commits gepusht werden. 

***Tipp:*** Erzeugen Sie einen (weiteren) Fork den Gruppenprojekts in Ihrem privaten Bereich auf Gitlab und pushen Sie zuerst dort hin. Im Falle eines Fehlschlags können Sie dann den Commit berichtigen (`git commit --amend`), bevor Sie ihn in das eigentliche Repository des Gruppenprojekts pushen.

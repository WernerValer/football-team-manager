
# Football Team Manager

Java nyelven készült, konzolos focicsapat-kezelő alkalmazás.

A projekt célja egy olyan objektumorientált program elkészítése, amely lehetővé teszi focicsapatok és játékosok kezelését, a játékosok teljesítményének kiszámítását, valamint ranglisták létrehozását.

## Felhasznált technológiák

- Java 21
- Maven
- IntelliJ IDEA
- JUnit 5
- Git és GitHub

## Funkciók

### 1. Csapatok kezelése
- Új focicsapat létrehozása
- Csapatok listázása
- Több csapat kezelése

### 2. Játékosok kezelése
- Új játékos hozzáadása
- Játékosok listázása
- Játékos törlése
- Gólok rögzítése
- Játékosok rendezése gólszám alapján

A játékosokhoz név, életkor, poszt és gólszám tartozik.

### 3. Játékosposztok

A program négy különböző posztot kezel:

- Csatár (Striker)
- Középpályás (Midfielder)
- Védő (Defender)
- Kapus (Goalkeeper)

Minden posztnak saját speciális képessége és teljesítményszámítása van.

### 4. Teljesítményszámítás

A játékosok teljesítménye a posztjuk és a szerzett góljaik alapján változik.

Alapképletek:

- Csatár: 65 + gólok * 5
- Középpályás: 60 + gólok * 3
- Védő: 60 + gólok * 2
- Kapus: 60 + gólok * 2

A teljesítményt a bónuszok tovább növelhetik.

### 5. Decorator Pattern – Játékosbónuszok

A program három különböző bónuszt támogat:

- Góllövőbónusz: +15 pont
- Csapatkapitányi bónusz: +10 pont
- Szerelési bónusz: +8 pont

A bónuszok külön-külön be- és kikapcsolhatók.

Egyszerre több bónusz is alkalmazható ugyanarra a játékosra.

A Decorator Pattern segítségével a játékosok képességei és teljesítménye dinamikusan bővíthetők.

### 6. Játékosrangok

A játékosok a teljesítményük alapján rangot kapnak.

| Rang | Pontszám |
|------|----------|
| Bronz | 0–69 |
| Ezüst | 70–84 |
| Arany | 85–99 |
| Platina | 100–119 |
| Gyémánt | 120 vagy több |

A rang automatikusan változik, ha a játékos teljesítménye módosul.

### 7. Csapatonkénti ranglista

A program minden csapathoz külön ranglistát készít.

A ranglista megjeleníti:

- A játékos nevét és posztját
- A teljesítménypontszámát
- A játékos rangját
- A szerzett gólokat
- Az aktív bónuszokat

A játékosok teljesítmény szerint, csökkenő sorrendben jelennek meg.

A program kiírja a csapat legjobb játékosát is.

### 8. Fájlkezelés

A program szöveges fájlba menti a csapatokat és a játékosokat.

Mentett adatok:

- Csapat neve
- Játékos neve
- Életkor
- Poszt
- Gólok
- Aktív bónuszok

A program indításkor betölti a korábban mentett adatokat.

A rangot nem szükséges külön tárolni, mert a program a teljesítmény alapján automatikusan kiszámítja.

## Objektumorientált megoldások

### Öröklődés

A Player absztrakt osztályból származnak a játékosokat reprezentáló osztályok.

A FieldPlayer osztály a mezőnyjátékosok közös alapja.

### Polimorfizmus

A különböző játékosposztok eltérően valósítják meg a speciális képességeket és a teljesítményszámítást.

### Interface

A PlayerAbility interface két metódust definiál:

- getSpecialAbility()
- calculatePerformance()

### Factory Pattern

A PlayerFactory osztály felelős a különböző posztú játékosok létrehozásáért.

### Decorator Pattern

A PlayerDecorator absztrakt osztály a PlayerAbility interface-t valósítja meg.

Konkrét dekorátorok:

- GoalScorerDecorator
- CaptainDecorator
- TacklingDecorator

Ezek a meglévő játékosok teljesítményét és képességeit bővítik.

### Kivételkezelés

A program ellenőrzi a játékosok adatait és a felhasználói bemeneteket.

Hibás játékosadatok esetén az InvalidPlayerException használható.

## Program menüpontjai

1. Új csapat létrehozása
2. Új játékos hozzáadása
3. Csapatok listázása
4. Játékosok listázása
5. Gól rögzítése
6. Játékosok rendezése gólok szerint
7. Játékos törlése
8. Csapatonkénti ranglista
9. Játékosbónuszok kezelése
10. Mentés és kilépés

## Projekt felépítése

```text
src/
├── main/
│   └── java/
│       └── footballmanager/
│           ├── Main.java
│           ├── Player.java
│           ├── PlayerAbility.java
│           ├── FieldPlayer.java
│           ├── Striker.java
│           ├── Midfielder.java
│           ├── Defender.java
│           ├── Goalkeeper.java
│           ├── Team.java
│           ├── PlayerFactory.java
│           ├── PlayerDecorator.java
│           ├── GoalScorerDecorator.java
│           ├── CaptainDecorator.java
│           ├── TacklingDecorator.java
│           ├── PlayerRank.java
│           ├── FileManager.java
│           └── InvalidPlayerException.java
└── test/
    └── java/
        └── footballmanager/
            ├── PlayerTest.java
            ├── TeamTest.java
            ├── FileManagerTest.java
            ├── PlayerRankTest.java
            └── PlayerDecoratorTest.java
```

## Futtatás

1. A projekt megnyitása IntelliJ IDEA-ban.
2. A Maven-függőségek betöltése.
3. A Main.java osztály futtatása.
4. A kívánt menüpont kiválasztása a konzolban.

A program Java 21 környezetet igényel.

## Tesztelés

A projekt JUnit 5 teszteket tartalmaz.

A tesztek a következő területeket ellenőrzik:

- Játékosok működése
- Csapatok kezelése
- Mentés és betöltés
- Rangrendszer
- Decorator Pattern és bónuszok

A tesztek IntelliJ IDEA-ban vagy Maven segítségével futtathatók.

Maven parancs:

```bash
mvn test
```

## Továbbfejlesztési lehetőségek

- Mérkőzések szimulálása
- Bajnokság és tabella létrehozása
- Játékosátigazolások
- Grafikus felhasználói felület
- Részletesebb játékosstatisztikák

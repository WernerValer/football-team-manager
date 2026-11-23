
package footballmanager;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.Comparator;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<Team> teams = FileManager.load();

        int valasztas = 0;

        while (valasztas != 10) {

            System.out.println("\n===== FOOTBALL TEAM MANAGER =====");
            System.out.println("1. Uj csapat letrehozasa");
            System.out.println("2. Uj jatekos hozzaadasa");
            System.out.println("3. Csapatok listazasa");
            System.out.println("4. Jatekosok listazasa");
            System.out.println("5. Gol rogzitese");
            System.out.println("6. Jatekosok rendezese golok szerint");
            System.out.println("7. Jatekos torlese");
            System.out.println("8. Csapatonkenti ranglista");
            System.out.println("9. Jatekosbonuszok kezelese");
            System.out.println("10. Mentes es kilepes");

            System.out.print("Valasztas: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Kerlek szamot adj meg!");
                scanner.nextLine();
                continue;
            }

            valasztas = scanner.nextInt();
            scanner.nextLine();

            switch (valasztas) {

                case 1: {

                    System.out.print("Add meg a csapat nevet: ");
                    String teamName = scanner.nextLine();

                    if (teamName.isBlank()) {
                        System.out.println("A csapat neve nem lehet ures!");
                    } else if (teamName.contains(";")) {
                        System.out.println(
                                "A nev nem tartalmazhat pontosvesszot!"
                        );
                    } else {
                        Team newTeam = new Team(teamName);
                        teams.add(newTeam);

                        System.out.println(
                                "Csapat sikeresen letrehozva!"
                        );
                    }

                    break;
                }

                case 2: {

                    if (teams.isEmpty()) {
                        System.out.println(
                                "Eloszor hozz letre egy csapatot!"
                        );
                        break;
                    }

                    Team selectedTeam = selectTeam(scanner, teams);

                    if (selectedTeam == null) {
                        break;
                    }

                    System.out.print("Jatekos neve: ");
                    String playerName = scanner.nextLine();

                    System.out.print("Jatekos eletkora: ");

                    if (!scanner.hasNextInt()) {
                        System.out.println("Ervenytelen eletkor!");
                        scanner.nextLine();
                        break;
                    }

                    int age = scanner.nextInt();
                    scanner.nextLine();

                    System.out.println("\nValaszd ki a jatekos posztjat:");
                    System.out.println("1. Csatar");
                    System.out.println("2. Kozeppalyas");
                    System.out.println("3. Vedo");
                    System.out.println("4. Kapus");
                    System.out.print("Jatekos posztja: ");

                    if (!scanner.hasNextInt()) {
                        System.out.println("Ervenytelen poszt!");
                        scanner.nextLine();
                        break;
                    }

                    int type = scanner.nextInt();
                    scanner.nextLine();

                    try {

                        Player newPlayer = PlayerFactory.createPlayer(
                                playerName, age, type
                        );

                        selectedTeam.addPlayer(newPlayer);

                        System.out.println(
                                "Jatekos sikeresen hozzaadva!"
                        );

                        newPlayer.showInfo();

                    } catch (InvalidPlayerException e) {

                        System.out.println(
                                "Hiba: " + e.getMessage()
                        );
                    }

                    break;
                }

                case 3: {

                    if (teams.isEmpty()) {
                        System.out.println(
                                "Meg nincs letrehozott csapat!"
                        );
                    } else {

                        System.out.println("\n===== CSAPATOK =====");

                        for (Team team : teams) {
                            System.out.println(team.getName());
                        }
                    }

                    break;
                }

                case 4: {

                    if (teams.isEmpty()) {
                        System.out.println("Nincs meg csapat!");
                    } else {

                        for (Team team : teams) {
                            team.showPlayers();
                        }
                    }

                    break;
                }

                case 5: {

                    if (teams.isEmpty()) {
                        System.out.println("Nincs meg csapat!");
                        break;
                    }

                    Team goalTeam = selectTeam(scanner, teams);

                    if (goalTeam == null) {
                        break;
                    }

                    Player goalPlayer = selectPlayer(
                            scanner, goalTeam
                    );

                    if (goalPlayer == null) {
                        break;
                    }

                    System.out.print(
                            "Hany golt szeretnel rogizteni? "
                    );

                    if (!scanner.hasNextInt()) {
                        System.out.println(
                                "Kerlek szamot adj meg!"
                        );
                        scanner.nextLine();
                        break;
                    }

                    int goalAmount = scanner.nextInt();
                    scanner.nextLine();

                    try {

                        goalPlayer.addGoals(goalAmount);

                        System.out.println(
                                "Golok sikeresen rogzitve!"
                        );

                        System.out.println(
                                "Osszes gol: " + goalPlayer.getGoals()
                        );

                        System.out.println(
                                "Uj teljesitmeny: "
                                        + getPerformance(goalPlayer)
                        );

                        System.out.println(
                                "Uj rang: "
                                        + PlayerRank.getPlayerRank(goalPlayer)
                        );

                    } catch (IllegalArgumentException e) {

                        System.out.println(
                                "Hiba: " + e.getMessage()
                        );
                    }

                    break;
                }

                case 6: {

                    if (teams.isEmpty()) {
                        System.out.println("Nincs meg csapat!");
                        break;
                    }

                    for (Team team : teams) {

                        ArrayList<Player> players =
                                team.getPlayers();

                        players.sort(
                                Comparator.comparingInt(
                                        Player::getGoals
                                ).reversed()
                        );

                        System.out.println(
                                "\nCsapat: " + team.getName()
                        );

                        for (Player player : players) {

                            System.out.println(
                                    player.getName()
                                            + " - Golok: "
                                            + player.getGoals()
                            );
                        }
                    }

                    break;
                }

                case 7: {

                    if (teams.isEmpty()) {
                        System.out.println("Nincs meg csapat!");
                        break;
                    }

                    Team deleteTeam = selectTeam(
                            scanner, teams
                    );

                    if (deleteTeam == null) {
                        break;
                    }

                    Player deletedPlayer = selectPlayer(
                            scanner, deleteTeam
                    );

                    if (deletedPlayer == null) {
                        break;
                    }

                    deleteTeam.removePlayer(deletedPlayer);

                    System.out.println(
                            "Jatekos sikeresen torolve!"
                    );

                    break;
                }

                case 8: {

                    if (teams.isEmpty()) {
                        System.out.println(
                                "Nincs meg csapat!"
                        );
                        break;
                    }

                    System.out.println(
                            "\n===== CSAPATONKENTI RANGLISTAK ====="
                    );

                    for (Team team : teams) {

                        System.out.println(
                                "\n=================================="
                        );

                        System.out.println(
                                "CSAPAT: " + team.getName()
                        );

                        System.out.println(
                                "=================================="
                        );

                        if (team.getPlayers().isEmpty()) {

                            System.out.println(
                                    "Ebben a csapatban meg nincs jatekos."
                            );

                            continue;
                        }

                        // Masolat keszitese, hogy az eredeti
                        // jatekossorrend ne valtozzon meg.
                        ArrayList<Player> rankedPlayers =
                                new ArrayList<>(team.getPlayers());

                        // Rendezes vegso teljesitmeny szerint.
                        rankedPlayers.sort(
                                Comparator.comparingInt(
                                        Main::getPerformance
                                ).reversed()
                        );

                        int rankNumber = 1;

                        for (Player player : rankedPlayers) {

                            int performance =
                                    getPerformance(player);

                            String rank =
                                    PlayerRank.getRank(performance);

                            System.out.println(
                                    rankNumber + ". "
                                            + player.getName()
                                            + " (" + player.getPosition() + ")"
                            );

                            System.out.println(
                                    "   Teljesitmeny: "
                                            + performance + " pont"
                            );

                            System.out.println(
                                    "   Rang: " + rank
                            );

                            System.out.println(
                                    "   Golok: " + player.getGoals()
                            );

                            System.out.println(
                                    "   Bonuszok: " + getBonusSummary(player)
                            );

                            System.out.println();

                            rankNumber++;
                        }

                        Player bestPlayer = rankedPlayers.get(0);

                        System.out.println(
                                "A csapat legjobb jatekosa: "
                                        + bestPlayer.getName()
                        );

                        System.out.println(
                                "Legmagasabb teljesitmeny: "
                                        + getPerformance(bestPlayer)
                                        + " pont"
                        );
                    }

                    break;
                }

                case 9: {

                    if (teams.isEmpty()) {
                        System.out.println("Nincs meg csapat!");
                        break;
                    }

                    Team bonusTeam = selectTeam(
                            scanner, teams
                    );

                    if (bonusTeam == null) {
                        break;
                    }

                    Player bonusPlayer = selectPlayer(
                            scanner, bonusTeam
                    );

                    if (bonusPlayer == null) {
                        break;
                    }

                    int bonusChoice = -1;

                    while (bonusChoice != 4) {

                        System.out.println(
                                "\n===== JATEKOS BONUSZOK ====="
                        );

                        System.out.println(
                                "Jatekos: " + bonusPlayer.getName()
                        );

                        System.out.println(
                                "1. Gollovo bonusz (+15): "
                                        + status(
                                        bonusPlayer.hasGoalScorerBonus()
                                )
                        );

                        System.out.println(
                                "2. Csapatkapitany (+10): "
                                        + status(
                                        bonusPlayer.hasCaptainBonus()
                                )
                        );

                        System.out.println(
                                "3. Szereles (+8): "
                                        + status(
                                        bonusPlayer.hasTacklingBonus()
                                )
                        );

                        System.out.println("4. Vissza");

                        System.out.print("Valasztas: ");

                        if (!scanner.hasNextInt()) {

                            System.out.println(
                                    "Ervenytelen valasztas!"
                            );

                            scanner.nextLine();
                            continue;
                        }

                        bonusChoice = scanner.nextInt();
                        scanner.nextLine();

                        switch (bonusChoice) {

                            case 1:

                                bonusPlayer.setGoalScorerBonus(
                                        !bonusPlayer.hasGoalScorerBonus()
                                );

                                break;

                            case 2:

                                bonusPlayer.setCaptainBonus(
                                        !bonusPlayer.hasCaptainBonus()
                                );

                                break;

                            case 3:

                                bonusPlayer.setTacklingBonus(
                                        !bonusPlayer.hasTacklingBonus()
                                );

                                break;

                            case 4:
                                break;

                            default:

                                System.out.println(
                                        "Ervenytelen valasztas!"
                                );

                                continue;
                        }

                        if (bonusChoice != 4) {

                            System.out.println(
                                    "Bonusz sikeresen modositva!"
                            );

                            bonusPlayer.showInfo();
                        }
                    }

                    break;
                }

                case 10: {

                    FileManager.save(teams);

                    System.out.println(
                            "Program bezarasa..."
                    );

                    break;
                }

                default:

                    System.out.println(
                            "Ervenytelen valasztas!"
                    );
            }
        }

        scanner.close();
    }

    private static Team selectTeam(
            Scanner scanner,
            ArrayList<Team> teams) {

        System.out.println("\nValassz csapatot:");

        for (int i = 0; i < teams.size(); i++) {

            System.out.println(
                    (i + 1) + ". " + teams.get(i).getName()
            );
        }

        System.out.print("Csapat sorszama: ");

        if (!scanner.hasNextInt()) {

            System.out.println("Ervenytelen szam!");
            scanner.nextLine();

            return null;
        }

        int index = scanner.nextInt() - 1;
        scanner.nextLine();

        if (index < 0 || index >= teams.size()) {

            System.out.println("Ervenytelen csapat!");
            return null;
        }

        return teams.get(index);
    }

    private static Player selectPlayer(
            Scanner scanner,
            Team team) {

        if (team.getPlayers().isEmpty()) {

            System.out.println(
                    "Nincs jatekos a csapatban!"
            );

            return null;
        }

        System.out.println("\nValassz jatekost:");

        for (int i = 0; i < team.getPlayers().size(); i++) {

            System.out.println(
                    (i + 1) + ". "
                            + team.getPlayers().get(i).getName()
            );
        }

        System.out.print("Jatekos sorszama: ");

        if (!scanner.hasNextInt()) {

            System.out.println("Ervenytelen szam!");
            scanner.nextLine();

            return null;
        }

        int index = scanner.nextInt() - 1;
        scanner.nextLine();

        if (index < 0 || index >= team.getPlayers().size()) {

            System.out.println(
                    "Ervenytelen jatekos!"
            );

            return null;
        }

        return team.getPlayers().get(index);
    }

    private static int getPerformance(Player player) {

        return player
                .getDecoratedAbility()
                .calculatePerformance();
    }

    private static String getBonusSummary(Player player) {

        ArrayList<String> bonuses = new ArrayList<>();

        if (player.hasGoalScorerBonus()) {
            bonuses.add("Gollovo");
        }

        if (player.hasCaptainBonus()) {
            bonuses.add("Csapatkapitany");
        }

        if (player.hasTacklingBonus()) {
            bonuses.add("Szereles");
        }

        if (bonuses.isEmpty()) {
            return "Nincs aktiv bonusz";
        }

        return String.join(", ", bonuses);
    }

    private static String status(boolean active) {

        return active
                ? "BEKAPCSOLVA"
                : "KIKAPCSOLVA";
    }
}

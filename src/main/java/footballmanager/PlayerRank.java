
package footballmanager;

public class PlayerRank {

    public static String getRank(int performance) {

        if (performance >= 120) {
            return "Gyemant";
        } else if (performance >= 100) {
            return "Platina";
        } else if (performance >= 85) {
            return "Arany";
        } else if (performance >= 70) {
            return "Ezust";
        } else {
            return "Bronz";
        }
    }

    public static String getPlayerRank(Player player) {

        int performance = player
                .getDecoratedAbility()
                .calculatePerformance();

        return getRank(performance);
    }
}

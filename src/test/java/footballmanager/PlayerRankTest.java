
package footballmanager;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PlayerRankTest {

    @Test
    void testBronzRank() {
        assertEquals("Bronz", PlayerRank.getRank(50));
        assertEquals("Bronz", PlayerRank.getRank(69));
    }

    @Test
    void testEzustRank() {
        assertEquals("Ezust", PlayerRank.getRank(70));
        assertEquals("Ezust", PlayerRank.getRank(84));
    }

    @Test
    void testAranyRank() {
        assertEquals("Arany", PlayerRank.getRank(85));
        assertEquals("Arany", PlayerRank.getRank(99));
    }

    @Test
    void testPlatinaRank() {
        assertEquals("Platina", PlayerRank.getRank(100));
        assertEquals("Platina", PlayerRank.getRank(119));
    }

    @Test
    void testGyemantRank() {
        assertEquals("Gyemant", PlayerRank.getRank(120));
        assertEquals("Gyemant", PlayerRank.getRank(150));
    }

    @Test
    void testPlayerRankWithoutBonus() {

        Player player = new Striker("Saka", 24);

        assertEquals("Bronz", PlayerRank.getPlayerRank(player));
    }

    @Test
    void testPlayerRankWithGoalsAndBonus() {

        Player player = new Striker("Saka", 24);

        player.addGoals(5);
        player.setGoalScorerBonus(true);

        // 65 + 5 * 5 + 15 = 105 pont
        assertEquals(105,
                player.getDecoratedAbility().calculatePerformance());

        assertEquals("Platina",
                PlayerRank.getPlayerRank(player));
    }

    @Test
    void testRankChangesAutomatically() {

        Player player = new Midfielder("Rice", 27);

        assertEquals("Bronz", PlayerRank.getPlayerRank(player));

        player.setCaptainBonus(true);

        assertEquals("Ezust", PlayerRank.getPlayerRank(player));

        player.addGoals(5);

        // 60 + 10 + 5 * 3 = 85 pont
        assertEquals("Arany", PlayerRank.getPlayerRank(player));
    }
}

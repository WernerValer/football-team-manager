
package footballmanager;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PlayerDecoratorTest {

    @Test
    void testGoalScorerBonus() {

        Player player = new Striker("Saka", 24);

        assertEquals(65, player.calculatePerformance());

        player.setGoalScorerBonus(true);

        assertEquals(80,
                player.getDecoratedAbility().calculatePerformance());
    }

    @Test
    void testCaptainBonus() {

        Player player = new Midfielder("Rice", 27);

        assertEquals(60, player.calculatePerformance());

        player.setCaptainBonus(true);

        assertEquals(70,
                player.getDecoratedAbility().calculatePerformance());
    }

    @Test
    void testTacklingBonus() {

        Player player = new Defender("Saliba", 25);

        assertEquals(60, player.calculatePerformance());

        player.setTacklingBonus(true);

        assertEquals(68,
                player.getDecoratedAbility().calculatePerformance());
    }

    @Test
    void testAllBonusesTogether() {

        Player player = new Striker("Saka", 24);

        player.setGoalScorerBonus(true);
        player.setCaptainBonus(true);
        player.setTacklingBonus(true);

        // 65 + 15 + 10 + 8 = 98
        assertEquals(98,
                player.getDecoratedAbility().calculatePerformance());

        assertEquals("Arany",
                PlayerRank.getPlayerRank(player));
    }

    @Test
    void testBonusCanBeDisabled() {

        Player player = new Striker("Saka", 24);

        player.setGoalScorerBonus(true);

        assertEquals(80,
                player.getDecoratedAbility().calculatePerformance());

        player.setGoalScorerBonus(false);

        assertEquals(65,
                player.getDecoratedAbility().calculatePerformance());
    }

    @Test
    void testGoalsAndBonusesTogether() {

        Player player = new Striker("Saka", 24);

        player.addGoals(4);
        player.setGoalScorerBonus(true);

        // 65 + 4 * 5 + 15 = 100
        assertEquals(100,
                player.getDecoratedAbility().calculatePerformance());

        assertEquals("Platina",
                PlayerRank.getPlayerRank(player));
    }

    @Test
    void testDecoratorChangesSpecialAbility() {

        Player player = new Defender("Saliba", 25);

        String originalAbility = player.getSpecialAbility();

        player.setTacklingBonus(true);

        String decoratedAbility =
                player.getDecoratedAbility().getSpecialAbility();

        assertNotEquals(originalAbility, decoratedAbility);

        assertTrue(decoratedAbility.contains("szereles"));
    }

    @Test
    void testBonusesAreIndependent() {

        Player player = new Midfielder("Rice", 27);

        player.setCaptainBonus(true);
        player.setTacklingBonus(true);

        assertTrue(player.hasCaptainBonus());
        assertTrue(player.hasTacklingBonus());
        assertFalse(player.hasGoalScorerBonus());

        // 60 + 10 + 8 = 78
        assertEquals(78,
                player.getDecoratedAbility().calculatePerformance());
    }
}

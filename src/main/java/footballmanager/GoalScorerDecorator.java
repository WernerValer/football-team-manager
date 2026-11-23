
package footballmanager;

public class GoalScorerDecorator extends PlayerDecorator {

    public GoalScorerDecorator(PlayerAbility player) {
        super(player);
    }

    @Override
    public String getSpecialAbility() {
        return player.getSpecialAbility()
                + ", kivalo golszerzo";
    }

    @Override
    public int calculatePerformance() {
        return player.calculatePerformance() + 15;
    }
}

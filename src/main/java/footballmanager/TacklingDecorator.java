
package footballmanager;

public class TacklingDecorator extends PlayerDecorator {

    public TacklingDecorator(PlayerAbility player) {
        super(player);
    }

    @Override
    public String getSpecialAbility() {
        return player.getSpecialAbility()
                + ", kivalo szerelesi kepesseg";
    }

    @Override
    public int calculatePerformance() {
        return player.calculatePerformance() + 8;
    }
}

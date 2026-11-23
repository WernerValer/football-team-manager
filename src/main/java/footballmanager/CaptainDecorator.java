
package footballmanager;

public class CaptainDecorator extends PlayerDecorator {

    public CaptainDecorator(PlayerAbility player) {
        super(player);
    }

    @Override
    public String getSpecialAbility() {
        return player.getSpecialAbility()
                + ", kivalo csapatkapitanyi kepessegek";
    }

    @Override
    public int calculatePerformance() {
        return player.calculatePerformance() + 10;
    }
}

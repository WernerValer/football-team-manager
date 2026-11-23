
package footballmanager;

public abstract class PlayerDecorator implements PlayerAbility {

    protected PlayerAbility player;

    public PlayerDecorator(PlayerAbility player) {
        if (player == null) {
            throw new IllegalArgumentException(
                    "A dekoralt jatekos nem lehet null!"
            );
        }

        this.player = player;
    }

    @Override
    public String getSpecialAbility() {
        return player.getSpecialAbility();
    }

    @Override
    public int calculatePerformance() {
        return player.calculatePerformance();
    }
}

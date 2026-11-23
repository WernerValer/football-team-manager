
package footballmanager;

public class FieldPlayer extends Player {

    public FieldPlayer(String name, int age) {
        super(name, age);
    }

    @Override
    public String getPosition() {
        return "Mezonyjatekos";
    }

    @Override
    public String getSpecialAbility() {
        return "Jo labdakezeles es passzolas";
    }

    @Override
    public int calculatePerformance() {
        return 50 + getGoals() * 5;
    }
}

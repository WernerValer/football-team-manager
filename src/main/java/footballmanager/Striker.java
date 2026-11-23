
package footballmanager;

public class Striker extends FieldPlayer {

    public Striker(String name, int age) {
        super(name, age);
    }

    @Override
    public String getPosition() {
        return "Csatar";
    }

    @Override
    public String getSpecialAbility() {
        return "Kivalo lovesek es golszerzes";
    }

    @Override
    public int calculatePerformance() {
        return 65 + getGoals() * 5;
    }
}

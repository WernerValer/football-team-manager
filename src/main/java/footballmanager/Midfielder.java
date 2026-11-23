
package footballmanager;

public class Midfielder extends FieldPlayer {

    public Midfielder(String name, int age) {
        super(name, age);
    }

    @Override
    public String getPosition() {
        return "Kozeppalyas";
    }

    @Override
    public String getSpecialAbility() {
        return "Pontos passzok es kivalo palyalatas";
    }

    @Override
    public int calculatePerformance() {
        return 60 + getGoals() * 3;
    }
}

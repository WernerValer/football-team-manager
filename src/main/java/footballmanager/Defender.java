
package footballmanager;

public class Defender extends FieldPlayer {

    public Defender(String name, int age) {
        super(name, age);
    }

    @Override
    public String getPosition() {
        return "Vedo";
    }

    @Override
    public String getSpecialAbility() {
        return "Eros szerelesek es kivalo vedekezes";
    }

    @Override
    public int calculatePerformance() {
        return 60 + getGoals() * 2;
    }
}

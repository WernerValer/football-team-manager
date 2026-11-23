
package footballmanager;

public class PlayerFactory {

    public static Player createPlayer(String name, int age, int type) {

        switch (type) {
            case 1:
                return new Striker(name, age);

            case 2:
                return new Midfielder(name, age);

            case 3:
                return new Defender(name, age);

            case 4:
                return new Goalkeeper(name, age);

            default:
                throw new InvalidPlayerException(
                        "Ervenytelen jatekos tipus!"
                );
        }
    }
}

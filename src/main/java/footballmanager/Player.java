
package footballmanager;

public abstract class Player implements PlayerAbility {

    private String name;
    private int age;
    private int goals;

    private boolean goalScorerBonus;
    private boolean captainBonus;
    private boolean tacklingBonus;

    public Player(String name, int age) {

        if (name == null || name.isBlank()) {
            throw new InvalidPlayerException(
                    "A jatekos neve nem lehet ures!"
            );
        }

        if (name.contains(";")) {
            throw new InvalidPlayerException(
                    "A jatekos neve nem tartalmazhat pontosvesszot!"
            );
        }

        if (age < 1 || age > 100) {
            throw new InvalidPlayerException(
                    "A jatekos eletkora 1 es 100 kozott lehet!"
            );
        }

        this.name = name;
        this.age = age;
        this.goals = 0;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int getGoals() {
        return goals;
    }

    public void addGoal() {
        addGoals(1);
    }

    public void addGoals(int amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "A golok szamanak pozitivnak kell lennie!"
            );
        }

        if (amount > Integer.MAX_VALUE - goals) {
            throw new IllegalArgumentException(
                    "Tul nagy golmennyiseg!"
            );
        }

        goals += amount;
    }

    public void setGoals(int goals) {

        if (goals < 0) {
            throw new IllegalArgumentException(
                    "A golok szama nem lehet negativ!"
            );
        }

        this.goals = goals;
    }

    public boolean hasGoalScorerBonus() {
        return goalScorerBonus;
    }

    public boolean hasCaptainBonus() {
        return captainBonus;
    }

    public boolean hasTacklingBonus() {
        return tacklingBonus;
    }

    public void setGoalScorerBonus(boolean value) {
        goalScorerBonus = value;
    }

    public void setCaptainBonus(boolean value) {
        captainBonus = value;
    }

    public void setTacklingBonus(boolean value) {
        tacklingBonus = value;
    }

    public PlayerAbility getDecoratedAbility() {

        PlayerAbility ability = this;

        if (goalScorerBonus) {
            ability = new GoalScorerDecorator(ability);
        }

        if (captainBonus) {
            ability = new CaptainDecorator(ability);
        }

        if (tacklingBonus) {
            ability = new TacklingDecorator(ability);
        }

        return ability;
    }

    public abstract String getPosition();

    @Override
    public abstract String getSpecialAbility();

    @Override
    public abstract int calculatePerformance();

    public void showInfo() {

        PlayerAbility ability = getDecoratedAbility();

        int performance = ability.calculatePerformance();
        String rank = PlayerRank.getRank(performance);

        System.out.println("Nev: " + name);
        System.out.println("Eletkor: " + age);
        System.out.println("Golok: " + goals);
        System.out.println("Poszt: " + getPosition());

        System.out.println(
                "Specialis kepesseg: " + ability.getSpecialAbility()
        );

        System.out.println(
                "Teljesitmeny: " + performance
        );

        System.out.println(
                "Jatekos rangja: " + rank
        );
    }
}

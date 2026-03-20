package game;

public class BaseHero implements Hero {
    private final String name;

    public BaseHero(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getHealth() {
        return 100;
    }

    @Override
    public int getAttack() {
        return 20;
    }

    @Override
    public int getDefense() {
        return 10;
    }

    @Override
    public int getMagic() {
        return 5;
    }

    @Override
    public int getSpeed() {
        return 10;
    }

    @Override
    public String getDescription() {
        return "Base Hero";
    }
}

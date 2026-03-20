package game;

public class FirePowerDecorator extends HeroDecorator {

    public FirePowerDecorator(Hero hero) {
        super(hero);
    }

    @Override
    public int getAttack() {
        return hero.getAttack() + 5;
    }

    @Override
    public int getMagic() {
        return hero.getMagic() + 25;
    }

    @Override
    public String getDescription() {
        return hero.getDescription() + ", Fire Power";
    }
}

package game;

public class RageBuffDecorator extends HeroDecorator {

    public RageBuffDecorator(Hero hero) {
        super(hero);
    }

    @Override
    public int getAttack() {
        return hero.getAttack() + 10;
    }

    @Override
    public int getSpeed() {
        return hero.getSpeed() + 8;
    }

    @Override
    public String getDescription() {
        return hero.getDescription() + ", Rage Buff";
    }
}

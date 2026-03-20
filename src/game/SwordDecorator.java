package game;

public class SwordDecorator extends HeroDecorator {

    public SwordDecorator(Hero hero) {
        super(hero);
    }

    @Override
    public int getAttack() {
        return hero.getAttack() + 15;
    }

    @Override
    public String getDescription() {
        return hero.getDescription() + ", Sword";
    }
}

package game;

public class SteelArmorDecorator extends HeroDecorator {

    public SteelArmorDecorator(Hero hero) {
        super(hero);
    }

    @Override
    public int getHealth() {
        return hero.getHealth() + 30;
    }

    @Override
    public int getDefense() {
        return hero.getDefense() + 20;
    }

    @Override
    public String getDescription() {
        return hero.getDescription() + ", Steel Armor";
    }
}
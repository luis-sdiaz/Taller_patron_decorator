package game;

public class HeroBuilderService {

    public Hero buildHero(String name, boolean sword, boolean armor, boolean power, boolean buff) {
        Hero hero = new BaseHero(name);

        if (sword) {
            hero = new SwordDecorator(hero);
        }

        if (armor) {
            hero = new SteelArmorDecorator(hero);
        }

        if (power) {
            hero = new FirePowerDecorator(hero);
        }

        if (buff) {
            hero = new RageBuffDecorator(hero);
        }

        return hero;
    }
}

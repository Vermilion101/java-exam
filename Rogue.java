public class Rogue extends Class {
    private int energy;

    public Rogue(String className, String starterWeapon, int damage) {
        super(className, starterWeapon, damage);
        this.energy = 100;
    }

    @Override 
    public void attack() {
        super.attack();
        if (energy >= 100) {
            System.out.println(super.getClassName() + "s energy bar is full.");
        } else {
            energy = energy + 10;
            System.out.println(super.getClassName() + " recived 10 energy.");
        }
    }
    @Override 
    public void useAbility() {
        if (energy < 20) {
            System.out.println(super.getClassName() + " dont have enough energy to use an ability!");
        } else {
            energy = energy - 20;
            System.out.println(super.getClassName() + " spends 20 energy and uses an ability. It deals " + (super.getDamage() * 1.5) + " damage!");
        }
    }
}

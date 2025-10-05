public class Main {
    public static void main(String[] args) {
        Ability magic = new MagicAbility();
        Ability physical = new PhysicalAbility();

        Character warrior = new Warrior(physical);
        Character mage = new Mage(magic);

        warrior.performAbility();
        mage.performAbility();
    }
}

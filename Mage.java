class Mage extends Character {

    public Mage(Ability ability) {
        super(ability);
    }

    @Override
    void performAbility() {
        System.out.print("Mage: ");
        ability.useAbility();
    }
}

class Warrior extends Character {

    public Warrior(Ability ability) {
        super(ability);
    }

    @Override
    void performAbility() {
        System.out.print("Warrior: ");
        ability.useAbility();
    }
}

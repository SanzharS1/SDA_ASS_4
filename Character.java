abstract class Character {
    protected Ability ability;

    protected Character(Ability ability) {
        this.ability = ability;
    }

    abstract void performAbility();
}

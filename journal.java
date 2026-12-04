
package WizardBusiness;

public class journal extends Item {

    private boolean hasBeenRead = false;

    public journal() {
        super("journal");
    }

    @Override
    public void read() {

        if (!hasBeenRead) {

            Game.print("You open your mom's journal...");
            Game.print("");
            Game.print("Dear Diary,");
            Game.print("Today I hid my child's phone in the attic safe.");
            Game.print("Hopefully this teaches them responsibility.");
            Game.print("");
            Game.print("I also hid my emergency chocolate stash");
            Game.print("behind the old couch in the living room.");
            Game.print("");
            Game.print("Nobody must find it.");
            Game.print("");
            Game.print("- Mom");

            hasBeenRead = true;

        } else {

            Game.print("You've already read this.");
            Game.print("Your mom really needs a better hobby.");
        }
    }
}

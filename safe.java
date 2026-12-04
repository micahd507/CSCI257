
package WizardBusiness;

public class safe extends Item {

    private boolean isOpen = false;
    private boolean phoneTaken = false;

    public safe() {
        super("safe");
    }

    @Override
    public void open() {

        if (!Game.atticLit) {
            Game.print("It's too dark to see the safe properly!");
            Game.print("You should find a flashlight.");
            return;
        }

        if (isOpen) {
            Game.print("The safe is already open.");
            return;
        }

        if (!Game.hasItem("combination")) {
            Game.print("The safe is locked!");
            Game.print("You need to find its combination.");
            return;
        }

        isOpen = true;

        Game.print("You enter the combination and hear a click.");
        Game.print("The safe opens...");

        if (!phoneTaken) {
            Game.getCurrentRoom().setItem("phone", new Item("phone"));

            Game.print("There's your phone!");
            Game.print("Your mom really thought she could hide it forever.");
        }
    }

    @Override
    public void close() {

        if (isOpen) {
            isOpen = false;
            Game.print("You close the safe.");
        } else {
            Game.print("The safe is already closed.");
        }
    }
}

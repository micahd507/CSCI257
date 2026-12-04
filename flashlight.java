
package WizardBusiness;

public class flashlight extends Item {
    private boolean isOn = false;

    public flashlight() {
        super("flashlight");
    }

    @Override
    public void use() {
        if (Game.getCurrentRoom().getName().equals("Attic")) {
            if (!isOn) {
                isOn = true;
                Game.atticLit = true;
                Game.print("You turn on the flashlight.");
                Game.print("The attic is now visible!");
            } else {
                isOn = false;
                Game.atticLit = false;
                Game.print("You turn off the flashlight.");
            }
        } else {
            Game.print("You turn on the flashlight.");
            Game.print("You don't really need it here.");
            isOn = true;
        }
    }
}




package WizardBusiness;

public class dad extends NPC {

    private int convo = 0;

    public dad() {
        super("dad");
    }

    public void talk() {

        if (Game.hasItem("combination")) {
            say("I already gave you what you wanted. Now leave me alone.");
            return;
        }

        switch(convo) {

        case 0:
            convo = convo1();
            break;

        case 1:
            convomoney();
            break;

        }
    }

    public int convo1() {

        say("What do you want lul bro");

        String[] responses = {
            "Bold to think I need something from you.",
            "Cast Necrotic Curse on Fred.",
            "I NEED that safe combination dawg."
        };

        int option = getResponse(responses);

        switch(option) {

        case 1:
            say("Bro we can throw down right on the porch like gladiators.");
            return 0;

        case 2:
            say("My liver hurts");
            return 0;

        case 3:
            say("Yeah. If you want it, gimme $20.");
            NPC.asked = true;
            return 1;

        default:
            say("Sure, just stand there looking dumb");
            return 0;
        }
    }

    public void convomoney() {
        say("Still waiting on my money lil bro.");
    }

    @Override
    public int give(Item n) {

        if (!NPC.asked) {
            say("Ill take your stuff but I want to scam you legitimately. Why are you giving me this?");
            return 1;
        }

        if (n.getItem().equalsIgnoreCase("money")) {

            if (Game.hasItem("money")) {

                Game.Storage.remove(n);

                Item combination = new Item("combination");
                Game.Storage.add(combination);

                NPC.asked = false;
                convo = 2;

                say("You a bitch.");
                Game.print("Fred threw the combination at you.");
                Game.print("+ combination");
                Game.print("- money");

                return 2;
            }

        } else {
            say("Hey bro so this is not what I fucking asked for.");
        }

        return 1;
    }
}

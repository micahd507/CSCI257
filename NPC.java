package WizardBusiness;
import java.util.Scanner;
import java.util.ArrayList;


import javax.swing.JOptionPane;

public class NPC {
	Scanner input = new Scanner(System.in);
	private String npc_Name;
	protected static NPC[] NPCS = {};
	protected static boolean asked = false; 
	public NPC(String npc_Name) {
		this.npc_Name = npc_Name;
	}

	public String getNpc_Name() {
		return npc_Name;
	}

	public void setNpc_Name(String npc_Name) {
		this.npc_Name = npc_Name;
	}
	public void say(String Sentence) {
		Game.print(getNpc_Name().toUpperCase() + "\n" + Sentence);
	}
	public void talk() {
		Game.print("Yo!, " + getNpc_Name() + "cant "
				+ "talk to people like YOU.");
	}
	public int getResponse(String[] responses) {
		int total = 1;
		for(String r: responses) {
			Game.print(total + ") ");
			Game.print(r + "\n");
			total += 1;	
		}
		Game.print("Choose an option: ");
		String s = JOptionPane.showInputDialog(null, "Choose an option:");
		return Integer.parseInt(s);
	}
	public int give(Item thing) {
		Game.print(npc_Name + "doent want the " + thing.getItem());
		return 0;//
	}
}

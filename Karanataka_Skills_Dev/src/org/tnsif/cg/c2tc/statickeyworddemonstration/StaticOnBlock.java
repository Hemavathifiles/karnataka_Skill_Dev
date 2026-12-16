package org.tnsif.cg.c2tc.statickeyworddemonstration;

class LudoApp
{
	static int maxPlayers;
	static int tokensPerPlayer;
	String playerName;
	
	//static block
	static
	{
		maxPlayers=4;
		tokensPerPlayer=4;
		System.out.println("Static block : Ludo rules loaded");
		System.out.println("-----------");
	}
	LudoApp(String playerName)
	{
		this.playerName=playerName;
		System.out.println("Constructor :"+ playerName +" joined");
		
	}
	void showPlayer()
	{
		
		System.out.println(playerName +" has "+tokensPerPlayer +" tokens");
		
	}
}

public class StaticOnBlock {

	public static void main(String[] args) {
		LudoApp ludo1=new LudoApp("Ravi");
		LudoApp ludo2=new LudoApp("Meena");
		
		ludo1.showPlayer();
		ludo2.showPlayer();
		
		System.out.println("-----------");
		System.out.println("Max players :"+LudoApp.maxPlayers);
	}

}

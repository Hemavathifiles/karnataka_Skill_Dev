package org.tnsif.cg.c2tc.multipleinheritance;

interface Camera
{
	void takePhoto();
}

interface MusicPlayer
{
	void playMusic();
	
}
class SmartPhone implements Camera, MusicPlayer
{

	@Override
	public void playMusic() {
		System.out.println("Playing music on the smartphone");
		
	}

	@Override
	public void takePhoto() {
		System.out.println("Taking photo with the smartphone camera");
		
	}
	
}

public class MultipleInterfaceDemo {

	public static void main(String[] args) {
		SmartPhone smart=new SmartPhone ();
		smart.takePhoto();
		smart.playMusic();

	}

}

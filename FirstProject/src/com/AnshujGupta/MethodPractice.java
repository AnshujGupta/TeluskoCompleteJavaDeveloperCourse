package com.AnshujGupta;

public class MethodPractice {
	public static void main(String args[]) {

		Computer obj = new Computer();
		obj.playMusic();
		System.out.println(obj.getPen(10));
		System.out.println(obj.getPen(5));

	}

}

class Computer{
	public void playMusic() {
		System.out.println("Music playing");
	}

	public String getPen(int cost) {

		if(cost>=10) {
			return "Pen received";
		}
		else {
			return "Cost is less";
		}
	}
}
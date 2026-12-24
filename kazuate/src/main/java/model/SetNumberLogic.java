package model;

public class SetNumberLogic {
	public void execute(Com com) {
		int num = (int)(Math.random() * 9) + 1;
		com.setNumber(num);
	}
}

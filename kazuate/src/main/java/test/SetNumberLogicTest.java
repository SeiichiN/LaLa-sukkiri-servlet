package test;

import model.Com;
import model.SetNumberLogic;

public class SetNumberLogicTest {

	public static void main(String[] args) {
		
		SetNumberLogic logic = new SetNumberLogic();
		Com com = new Com();
		logic.execute(com);
		System.out.println(com.getNumber());
	}

}

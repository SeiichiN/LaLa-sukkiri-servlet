package test;

import model.Com;
import model.SetMsgLogic;

public class SetMsgLogicTest {

	public static void main(String[] args) {
		Com com = new Com();
		com.setNumber(8);
		com.setUser(8);
		SetMsgLogic logic = new SetMsgLogic();
		logic.execute(com);
		System.out.println(com.getMsg());
	}

}

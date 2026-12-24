package model;

public class SetMsgLogic {

	public void execute(Com com) {
		String msg = "";
		int comNum = com.getNumber();
		int userNum = com.getUser();
		if (comNum == userNum) {
			msg = "正解です";
		} else if (comNum < userNum) {
			msg = "大きすぎます";
		} else {
			msg = "小さすぎます";
		}
		com.setMsg(msg);
	}
	
}

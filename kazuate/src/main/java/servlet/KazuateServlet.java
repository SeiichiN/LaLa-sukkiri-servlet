package servlet;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import model.Com;
import model.SetMsgLogic;
import model.SetNumberLogic;

@WebServlet("/KazuateServlet")
public class KazuateServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		RequestDispatcher d =
				request.getRequestDispatcher("WEB-INF/jsp/input.jsp");
		d.forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String userTxt = request.getParameter("user");
		int user = Integer.parseInt(userTxt);
		Com com = new Com();
		com.setUser(user);
		SetNumberLogic setNumberLogic = new SetNumberLogic();
		setNumberLogic.execute(com);
		SetMsgLogic setMsgLogic = new SetMsgLogic();
		setMsgLogic.execute(com);
		request.setAttribute("com", com);
		
		RequestDispatcher d =
				request.getRequestDispatcher("WEB-INF/jsp/result.jsp");
		d.forward(request, response);
	}

}

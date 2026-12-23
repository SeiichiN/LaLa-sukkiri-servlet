package servlet;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ForwardSample")
public class ForwardSample extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		System.out.println("ここはサーブレット");
		String url = "WEB-INF/jsp/forwardSample.jsp";
		String url2 = "UranaiServlet";
		RequestDispatcher d = request.getRequestDispatcher(url2);
		d.forward(request, response);
	}

}

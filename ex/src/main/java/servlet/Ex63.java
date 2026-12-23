package servlet;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ex63")
public class Ex63 extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int num = (int)(Math.random() * 10);
		System.out.println(num);
		if (num % 2 == 1) {
			response.sendRedirect("redirected.jsp");
			return;
		} else {
			RequestDispatcher d =
					request.getRequestDispatcher("forwarded.jsp");
			d.forward(request, response);
		}
	}

}

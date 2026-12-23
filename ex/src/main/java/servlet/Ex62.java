package servlet;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ex62")
public class Ex62 extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int num = (int)(Math.random() * 10);
		System.out.println(num);
		// int num2 = new Random().nextInt(10);
		int odd = num % 2;
		switch (odd) {
		case 1 -> {
			response.sendRedirect("redirected.jsp");
			return;
		}
		default -> {
			RequestDispatcher d = 
					request.getRequestDispatcher("forwarded.jsp");
			d.forward(request, response);
		}
		}
	}

}

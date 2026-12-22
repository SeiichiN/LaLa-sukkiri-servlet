package servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.regex.Pattern;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/zipcheck")
public class ZipCheck extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		String zip = request.getParameter("zip");
		
		Pattern pattern = Pattern.compile("^[0-9]{3}-[0-9]{4}$");
		String msg = ""; 
		String errorMsg = "";
		if (pattern.matcher(zip).matches()) {
			msg = "郵便番号:" + zip;
		} else {
			errorMsg = "形式が不正です";
		}
		if (errorMsg.length() != 0) {
			msg = errorMsg;
		}
		
		response.setContentType("text/html; charset=UTF-8");
		PrintWriter out = response.getWriter();
		out.println("<html><body>");
		out.println("<p>" + msg + "</p>");
		out.println("</body></html>");
	}

}

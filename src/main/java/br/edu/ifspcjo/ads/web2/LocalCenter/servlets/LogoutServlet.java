package br.edu.ifspcjo.ads.web2.LocalCenter.servlets;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	public LogoutServlet() {
		super();
	}

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// Pega a sessão atual, se existir
		HttpSession session = req.getSession(false);
		
		if (session != null) {
			session.invalidate(); // Destrói a sessão no servidor
		}
		
		// Redireciona para a tela de login
		// Usar sendRedirect é geralmente melhor para logout para mudar a URL no navegador
		resp.sendRedirect("login.jsp");
	}
}
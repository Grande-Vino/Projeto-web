package br.edu.ifspcjo.ads.web2.LocalCenter.servlets;

import java.io.IOException;
import java.util.List;

import br.edu.ifspcjo.ads.web2.LocalCenter.dao.CarDao;
import br.edu.ifspcjo.ads.web2.LocalCenter.dao.ClientDao;
import br.edu.ifspcjo.ads.web2.LocalCenter.dao.RentalCarDao;
import br.edu.ifspcjo.ads.web2.LocalCenter.model.Car;
import br.edu.ifspcjo.ads.web2.LocalCenter.model.Client;
import br.edu.ifspcjo.ads.web2.LocalCenter.model.RentalCar;
import br.edu.ifspcjo.ads.web2.LocalCenter.model.User;
import br.edu.ifspcjo.ads.web2.LocalCenter.utils.DataSourceSearcher;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/homeServlet")
public class HomeServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	public HomeServlet() {
		super();
	}

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		doPost(req, resp);
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session = req.getSession(false);
		
		if (session == null || session.getAttribute("user") == null) {
			resp.sendRedirect("login.jsp");
			return;
		}
		
		// 1. Carros (Frota)
		CarDao carDao = new CarDao(DataSourceSearcher.getInstance().getDataSource());
		List<Car> carList = carDao.findAll();
		
		// 2. Clientes
		ClientDao clientDao = new ClientDao(DataSourceSearcher.getInstance().getDataSource());
		List<Client> clientList = clientDao.findAll();
		
		// 3. Locações (Histórico)
		RentalCarDao rentalDao = new RentalCarDao(DataSourceSearcher.getInstance().getDataSource());
		List<RentalCar> rentalList = rentalDao.findAll();

		req.setAttribute("carList", carList);
		req.setAttribute("clientList", clientList);
		req.setAttribute("rentalList", rentalList);
		
		// --- O TRUQUE DO LIMPAR ---
		// Verifica se veio um parâmetro na URL pedindo uma aba específica
		String tab = req.getParameter("tab");
		if (tab != null && !tab.isEmpty()) {
			req.setAttribute("activeTab", tab);
		}

		RequestDispatcher dispatcher = req.getRequestDispatcher("/home.jsp");
		dispatcher.forward(req, resp);
	}
}
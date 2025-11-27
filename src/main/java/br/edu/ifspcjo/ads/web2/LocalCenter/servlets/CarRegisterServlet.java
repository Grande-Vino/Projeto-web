package br.edu.ifspcjo.ads.web2.LocalCenter.servlets;

import java.io.IOException;
import java.util.Optional;

import com.google.gson.Gson;

// Importações atualizadas para o LocalCenter
import br.edu.ifspcjo.ads.web2.LocalCenter.dao.CarDao;
import br.edu.ifspcjo.ads.web2.LocalCenter.model.Car;
import br.edu.ifspcjo.ads.web2.LocalCenter.utils.DataSourceSearcher;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/carRegisterServlet")
public class CarRegisterServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	public CarRegisterServlet() {
		super();
	}

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// 1. Recebendo os dados do formulário de carros
		// Nota: O JSP deve enviar um input hidden com name="id" e value="0" se for novo cadastro
		String idParam = req.getParameter("id");
		Long id = (idParam != null && !idParam.isEmpty()) ? Long.parseLong(idParam) : 0L;
		
		String brand = req.getParameter("brand");
		String model = req.getParameter("model");
		String color = req.getParameter("color");
		String plate = req.getParameter("plate");
		
		// Conversões de números
		Integer year = Integer.parseInt(req.getParameter("year"));
		Double dailyRate = Double.parseDouble(req.getParameter("dailyRate"));

		// 2. Instanciando o DAO e o Modelo
		CarDao carDao = new CarDao(DataSourceSearcher.getInstance().getDataSource());
		Car car = new Car();
		
		car.setBrand(brand);
		car.setModel(model);
		car.setColor(color);
		car.setPlate(plate);
		car.setYear(year);
		car.setDailyRate(dailyRate);

		// 3. Lógica de Salvar (Novo) ou Atualizar (Existente)
		boolean success = false;
		
		if (id == 0) {
			// Novo Carro
			success = carDao.save(car);
		} else {
			// Atualizar Carro existente
			car.setId(id);
			success = carDao.update(car);
		}
		
		if (success) {
			req.setAttribute("result", "registered");
		} else {
			req.setAttribute("result", "error");
		}
		
		// Redireciona de volta para a tela de cadastro
		RequestDispatcher dispatcher = req.getRequestDispatcher("/car-register.jsp");
		dispatcher.forward(req, resp);
	}
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		String action = req.getParameter("action");
		
		// Se não tiver action, redireciona para a home
		if (action == null) {
			resp.sendRedirect("homeServlet");
			return;
		}

		
		CarDao carDao = new CarDao(DataSourceSearcher.getInstance().getDataSource());
		String url = null;
		
		if (action.equals("list")) {
		    RequestDispatcher dispatcher = req.getRequestDispatcher("/car-register.jsp");
		    dispatcher.forward(req, resp);
		    return;
		}
		
		// Ação de carregar dados para edição
		if (action.equals("update")) {
			
			Long carId = Long.parseLong(req.getParameter("car-id"));
			
			Optional<Car> carOptional = carDao.findById(carId);
			if (carOptional.isPresent()) {
				req.setAttribute("car", carOptional.get());
				url = "/car-register.jsp";
				RequestDispatcher dispatcher = req.getRequestDispatcher(url);
				dispatcher.forward(req, resp);
			} else {
				// Se não achar o carro, volta pra home
				resp.sendRedirect("homeServlet");
			}
		}
		
		// Ação de exclusão (chamada via AJAX/Fetch API)
		else if (action.equals("delete")) {
			
			Long carId = Long.parseLong(req.getParameter("car-id"));
			
			// Como o método delete espera o ID, passamos direto
			Boolean response = carDao.delete(carId);
			
			// Retornando JSON para o JavaScript
			Gson gson = new Gson();
			String json = gson.toJson(response);
			resp.setContentType("application/json");
			resp.setCharacterEncoding("UTF-8");
			resp.getWriter().write(json);
		}
	}
}
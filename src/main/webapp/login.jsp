<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="fn" uri="jakarta.tags.functions"%>
<!doctype html>
<html lang="pt-BR" data-bs-theme="light">
  <head>
    <!-- Required meta tags -->
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">

    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <!-- Se não tiver o arquivo css/styles.css ainda, pode remover a linha abaixo -->
    <link href="css/styles.css" rel="stylesheet">
    <title>LocalCenter - Login</title>
  </head>
  <body>
 	<div class="container mt-5">
		<div class="col-lg-4 offset-lg-4 col-sm-12">
			
			<!-- Mensagens de Feedback -->
			<c:choose>
				<c:when test="${result == 'registered'}">
					<div class="alert alert-success alert-dismissible fade show"
						role="alert">
						Funcionário cadastrado com sucesso! Faça o login.
						<button type="button" class="btn-close" data-bs-dismiss="alert"
							aria-label="Close"></button>
					</div>
				</c:when>
				<c:when test="${result == 'loginError'}">
					<div class="alert alert-danger alert-dismissible fade show"
						role="alert">
						E-mail e/ou senha inválidos.
						<button type="button" class="btn-close" data-bs-dismiss="alert"
							aria-label="Close"></button>
					</div>
				</c:when>
			</c:choose>
			
			<!-- Card para dar um visual mais profissional -->
			<div class="card shadow">
				<div class="card-body p-4">
			 		<form action="loginServlet" method="post">
			 			<div class="text-center mb-4">
			 				<h2 class="fw-bold">Login</h2>
			 				<p class="text-muted">Acesso restrito a funcionários</p>
			 			</div>
			 				
		 				<div class="input-group mb-3">
		 					<span class="input-group-text">
		 						<!-- Ícone SVG de Envelope (Email) -->
		 						<svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" fill="currentColor" class="bi bi-envelope-fill" viewBox="0 0 16 16">
								  <path d="M.05 3.555A2 2 0 0 1 2 2h12a2 2 0 0 1 1.95 1.555L8 8.414.05 3.555zM0 4.697v7.104l5.803-3.558L0 4.697zM6.761 8.83l-6.57 4.027A2 2 0 0 0 2 14h12a2 2 0 0 0 1.808-1.144l-6.57-4.027L8 9.586l-1.239-.757zm3.436-.586L16 11.801V4.697l-5.803 3.546z"/>
								</svg>
		 					</span>
		 					<input type="email" name="email" id="email"
		 						placeholder="E-mail" required="required"
		 						class="form-control">
		 				</div>
			 				
		 				<div class="input-group mb-3">
		 					<span class="input-group-text">
		 						<!-- Ícone SVG de Cadeado (Senha) -->
		 						<svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" fill="currentColor" class="bi bi-lock-fill" viewBox="0 0 16 16">
								  <path d="M8 1a2 2 0 0 1 2 2v4H6V3a2 2 0 0 1 2-2zm3 6V3a3 3 0 0 0-6 0v4a2 2 0 0 0-2 2v5a2 2 0 0 0 2 2h6a2 2 0 0 0 2-2V9a2 2 0 0 0-2-2z"/>
								</svg>
		 					</span>
		 					<input type="password" name="password" id="password"
		 						placeholder="Senha" required="required"
		 						class="form-control">
		 				</div>
			 				
		 				<div class="d-grid gap-2 mb-3">
		 					<button type="submit" class="btn btn-primary">Entrar</button>
		 				</div>
			 				
		 				<div class="text-center">
		 					<a href="user-register.jsp" id="link" class="text-decoration-none">
		 						Cadastrar novo funcionário
		 					</a>
		 				</div>
			 		</form>
		 		</div>
	 		</div>
 		</div>
 	</div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
	<!-- Se você não tiver o theme.js, remova a linha abaixo -->
	<script type="text/javascript" src="js/theme.js"></script>
  </body>
</html>
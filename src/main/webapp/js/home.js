// Inicializa as tooltips do Bootstrap (igual ao seu modelo original)
var tooltipTriggerList = [].slice.call(document.querySelectorAll('[data-bs-toggle="tooltip"]'))
var tooltipList = tooltipTriggerList.map(function (tooltipTriggerEl) {
  return new bootstrap.Tooltip(tooltipTriggerEl)
})

// Configuração do Modal de Exclusão
// Certifique-se que no home.jsp o ID do modal seja 'deleteModal'
var myModal = document.getElementById('deleteModal'); 

if (myModal) {
	var bsModal = new bootstrap.Modal(myModal);
	
	myModal.addEventListener('show.bs.modal', function (event) {
	  // Botão que acionou o modal (lixeira)
	  var button = event.relatedTarget;
	  
	  // Extrair informações dos atributos data-bs-*
	  var id = button.getAttribute('data-bs-id');
	  var type = button.getAttribute('data-bs-type'); // 'car' ou 'client'
	
	  // Atualizar o conteúdo do modal
	  var modalTitle = myModal.querySelector('.modal-title');
	  var modalBody = myModal.querySelector('.modal-body p'); // Certifique-se que existe um <p> no body do modal
	  var modalButton = myModal.querySelector('.modal-footer #confirmDeleteBtn');
	
	  if (type === 'car') {
	  	modalTitle.textContent = 'Excluir Veículo #' + id;
        if(modalBody) modalBody.textContent = 'Tem certeza que deseja excluir o veículo?';
	  } else {
	  	modalTitle.textContent = 'Excluir Item #' + id;
	  }
	  
	  // Removemos listeners antigos clonando o botão para evitar cliques duplicados
	  var newButton = modalButton.cloneNode(true);
	  modalButton.parentNode.replaceChild(newButton, modalButton);
	  
	  // Adiciona o novo evento de clique
	  newButton.addEventListener('click', function(){
			deleteItem(button, id, type);
			bsModal.hide();
		});
	});
}

function deleteItem(button, id, type) {
	// Encontra a linha da tabela (TR) para remover depois
    // closest('tr') sobe na árvore DOM até achar a tag <tr>
	var row = button.closest('tr');
	
	let url = "";
	
	// Define qual Servlet chamar baseado no tipo (Carro ou Cliente)
	if (type === 'car') {
		url = "carRegisterServlet?action=delete&car-id=" + id;
	} else if (type === 'client') {
		url = "clientRegisterServlet?action=delete&client-id=" + id;
	}

	// Solicitação via Fetch (AJAX)
	fetch(url)
		.then(response => {
			return response.json(); // converter resposta para JSON
		})
		.then(data => {
			if (data === true) {
				if (row) {
					row.remove(); // Remove a linha da tabela visualmente
				} else {
					window.location.reload(); // Se não achar a linha, recarrega
				}
			} else {
				alert("Não foi possível excluir. O item pode estar vinculado a uma locação.");
			}
		})
		.catch(error => console.log('Erro de solicitação', error));
}
var myModal = document.getElementById('deleteModal');
if (myModal) {
    var bsModal = new bootstrap.Modal(myModal);
    
    myModal.addEventListener('show.bs.modal', function (event) {
      var button = event.relatedTarget;
      var id = button.getAttribute('data-bs-id');
      var type = button.getAttribute('data-bs-type');
    
      var modalTitle = myModal.querySelector('.modal-title');
      var modalButton = myModal.querySelector('.modal-footer #confirmDeleteBtn');
    
      // Lógica para o título do modal
      if (type === 'car') {
        modalTitle.textContent = 'Excluir Veículo #' + id;
      } else if (type === 'rental') {
        modalTitle.textContent = 'Excluir Locação #' + id;
      } else {
        modalTitle.textContent = 'Excluir Item #' + id;
      }
      
      var newButton = modalButton.cloneNode(true);
      modalButton.parentNode.replaceChild(newButton, modalButton);
      
      newButton.addEventListener('click', function(){
            deleteItem(button, id, type);
            bsModal.hide();
        });
    });
}

function deleteItem(button, id, type) {
    var row = button.closest('tr');
    let url = "";
    
    if (type === 'car') {
        url = "carRegisterServlet?action=delete&car-id=" + id;
    } else if (type === 'client') {
        url = "clientRegisterServlet?action=delete&client-id=" + id;
    } else if (type === 'rental') {
        // Nova URL para exclusão de locação
        url = "rentalServlet?action=delete&rental-id=" + id;
    }

    fetch(url)
        .then(response => response.json())
        .then(data => {
            if (data === true) {
                if (row) row.remove();
                else window.location.reload();
            } else {
                alert("Erro ao excluir. Tente novamente.");
            }
        })
        .catch(error => console.log('Erro de solicitação', error));
}
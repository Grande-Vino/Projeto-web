"use strict"

window.onload = initPage;

function initPage(){
	let form;
	// Certifique-se que seu user-register.jsp tem <form id="form1">
	form = document.getElementById('form1');
	
	// desativar a validação automática do HTML5 (balõezinhos do navegador)
	if(form) {
		form.noValidate = true;
		form.addEventListener('submit', function(e){
			let valid = processValidity(this);
			if(!valid){
				e.preventDefault();
			}
		});
	}
}

function processValidity(form){
	let valid;
	validatePassword(form);
	valid = applyValidity(form);
	return valid;
}

function applyValidity(form){
	let valid = true;
	let count = 0;
	let elements = form.elements;
	
	// Percorre os campos do formulário
	for(let i = 0; i < elements.length - 1; i++){
		let element = elements[i];
		let span = document.getElementById(i);
		
		// Se existir um span com o ID igual ao índice do campo
		if(span) {
			if(!element.validity.valid){
				span.innerHTML = element.validationMessage;
				// Adiciona classe de erro do Bootstrap para ficar vermelho, se quiser
				span.classList.add("text-danger"); 
				count++;
			}else{
				span.innerHTML = "";
				span.classList.remove("text-danger");
			}
		}
	}
	
	if(count > 0){
		valid = false;
	}
	return valid;
}

function validatePassword(form){
	let password, confirmPassword;
	password = document.getElementById('password');
	confirmPassword = document.getElementById('confirmPassword');
	
	if(password && confirmPassword) {
		if(password.value != confirmPassword.value){
			password.setCustomValidity(
			'Os valores dos campos de senha e confirmação de senha são diferentes.');
		}else{
			password.setCustomValidity('');
		}
	}
}
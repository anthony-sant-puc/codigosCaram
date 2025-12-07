
function toggleFormOk() {
  document.getElementById("descricao").classList.add('is-valid');
  
  document.getElementById("descricao").classList.remove('is-invalid');
} 

function toggleFormError() {
  document.getElementById("descricao").classList.remove('is-valid');
  
  document.getElementById("descricao").classList.add('is-invalid');
}

function formSucesso() {
  document.getElementById("fmCad").reset();
  toggleFormOk();
  var a = new bootstrap.Toast(document.getElementById("toastOk"));
  a.show()
}


function formErro(erro) {
  document.getElementById("toastMessage").innerText = erro;
  toggleFormError();
  var notOk = new bootstrap.Toast(document.getElementById("toastError"));
  notOk.show()
  console.error('Error:', erro);
}

function cadastrarPartida() {
  var nomeEquipe = document.getElementById("descricao").value;
  
  $.post({
    url: 'http://localhost:9999/equipes/'+nomeEquipe,
    //data: texto,
    contentType: 'text/plain',
    success: function (response) {
      formSucesso();
    },
    error: function (error) {
      formErro("ERRO! Favor verificar conexão com o servidor.");
      console.error('Error:', error);
    }
  });
}

function validar() {
  var form = document.querySelector('#fmCad')
  var valid = true;

  if (!form.checkValidity()) {
    valid = false;
  }

  if (valid)
    cadastrarPartida();
  else {
    formErro("Favor preencher corretamente o formulário");
  }
}
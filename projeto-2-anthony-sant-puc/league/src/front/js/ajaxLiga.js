  
function criarPartidas(){
    var areaConteudo = document.getElementById("principal");
    var stringPartidas ="";
    if(partidas.length==0){
        stringPartidas = "<h1 class='text-center mt-5'> Nada por aqui ainda! </h1>"
    }
    else{
        var cont = 1;
        partidas.forEach(
            partida =>{
                var novoCard = 
                    `<article class="card mx-2 my-1 p-2 col-5 " >
                    <div class="dadosFilme">
                        <div class="card-body">
                        <h5 class="card-title">Partida ${cont}</h5>
                            <p class="card-text generos">${partida.placar}</p>
                            
                            </div>
                    </div>  
                    </article>`;
                stringPartidas+=novoCard; 
                cont++;
            }
            
        )
    }
    areaConteudo.innerHTML+= stringPartidas;
}

  
function preencherEquipe(res){
    var areaConteudo = document.getElementById("principal");
    
        var novoCard = 
            `<table class="table table-sm">
                <thead>
                <tr>
                <th scope="col">Nome</th>
                <th scope="col">Pontos</th>
                <th scope="col">Partidas</th>
                <th scope="col">Vitórias</th>
                <th scope="col">Empates</th>
                <th scope="col">Derrotas</th>
                <th scope="col">Gols Feitos</th>
                <th scope="col">Gols Sofridos</th>
                <th scope="col">Saldo</th>

                </tr>
            </thead>
            <tbody>
                <tr>
                <th scope="row">${res.nome}</th>
                <td>${res.pontosGanhos}</td>
                <td>${res.partidasDisputadas}</td>
                <td>${res.vitorias}</td>
                <td>${res.empates}</td>
                <td>${res.derrotas}</td>
                <td>${res.golsMarcados}</td>
                <td>${res.golsSofridos}</td>
                <td>${res.saldo}</td>
                </tr>
            </tbody>
            </table>`;
        areaConteudo.innerHTML = novoCard;
    }
    


function filtro(){
    var equipe = document.getElementById("textoFiltro").value;

    $.ajax({
    url: 'http://localhost:9999/equipes/'+equipe,
    success: function (response) {
        preencherEquipe(response);
        }
    
    });
}

function limparForm(){
    document.getElementById("textoFiltro").value="";    
}

function carregarPartidas(){
    url = "http://localhost:9999/partidas/";
    fetch(url)
    .then(resposta => resposta.json())
    .then(dados => preencherPartidas(dados))
}

function preencherPartidas(res){
    for(let i = 0; i<res.length; i++){
        partidas.push(res[i]);
    }
    criarPartidas();
}


window.onload = (event) => {
  carregarPartidas();
};
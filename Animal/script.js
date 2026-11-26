
document.getElementById("formAnimal").addEventListener("submit", function(event) {
    event.preventDefault();
    const dados = new FormData();
    dados.append("nome", document.getElementById("nome").value);
    dados.append("tipo", document.getElementById("tipo").value);
    dados.append("Raça", document.getElementById("Raça").value);
    dados.append("idade", document.getElementById("idade").value);
    dados.append("sexo", document.getElementById("sexo").value);
    dados.append("nome tutor", document.getElementById("NomeTutor").value);
    dados.append("thumbnail", document.getElementById("thumbnail").files[0]);

    fetch('http://localhost:8080/animal/create', {
        method: "POST",
        body: dados
    })

    .then(response => {
        if (!response.ok) {

            throw new Error("Erro ao cadastrar animal");
        }

        return response.json();
    })

    .then(data => {
        alert("Animal cadastrado com sucesso!");
        document.getElementById("formAnimal").reset();
    })

    .catch(error => {
        alert("Erro ao cadastrar: " + error.message);
    });

});

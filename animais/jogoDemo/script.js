const form = document.getElementById("formAnimal");
const mensagem = document.getElementById("mensagem");

form.addEventListener("submit", async function(event) {
    event.preventDefault();

    const botao = form.querySelector('button[type="submit"]');
    botao.disabled = true;
    mensagem.textContent = "Cadastrando...";
    mensagem.className = "mensagem";

    try {
        const response = await fetch("http://localhost:8080/animais/create", {
            method: "POST",
            body: new FormData(form)
        });

        if (!response.ok) {
            throw new Error(`Não foi possível cadastrar o pet (HTTP ${response.status}).`);
        }

        form.reset();
        mensagem.textContent = "Pet cadastrado com sucesso!";
        mensagem.classList.add("sucesso");
    } catch (error) {
        mensagem.textContent = `Erro ao cadastrar: ${error.message}`;
        mensagem.classList.add("erro");
    } finally {
        botao.disabled = false;
    }
});

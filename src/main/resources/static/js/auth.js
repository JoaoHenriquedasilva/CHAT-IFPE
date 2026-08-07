document.addEventListener('DOMContentLoaded', () => {
    const secLogin = document.getElementById('sec-login');
    const secCadastro = document.getElementById('sec-cadastro');
    const formLogin = document.getElementById('form-login');
    const formCadastro = document.getElementById('form-cadastro');
    const formSubtitle = document.getElementById('form-subtitle');
    const alertMsg = document.getElementById('alert-msg');
    const selectSala = document.getElementById('cad-sala');

    document.getElementById('link-trocar-cadastro').addEventListener('click', (e) => {
        e.preventDefault();
        alertMsg.classList.add('d-none');
        secLogin.classList.add('d-none');
        secCadastro.classList.remove('d-none');
        formSubtitle.innerText = 'Crie sua conta para acessar a comunidade';
        carregarSalas();
    });

    document.getElementById('link-trocar-login').addEventListener('click', (e) => {
        e.preventDefault();
        alertMsg.classList.add('d-none');
        secCadastro.classList.add('d-none');
        secLogin.classList.remove('d-none');
        formSubtitle.innerText = 'Faça login para entrar nas salas de bate-papo';
    });

    function mostrarAlerta(msg, tipo = 'danger') {
        alertMsg.className = `alert alert-${tipo}`;
        alertMsg.innerText = msg;
        alertMsg.classList.remove('d-none');
    }

    async function carregarSalas() {
        try {
            const res = await fetch('/api/salas');
            const salas = await res.json();
            selectSala.innerHTML = '<option value="">Selecione o seu período</option>';
            salas.forEach(sala => {
                selectSala.innerHTML += `<option value="${sala.id}">${sala.nome}</option>`;
            });
        } catch (err) {
            mostrarAlerta('Erro ao carregar lista de salas!');
        }
    }

    formLogin.addEventListener('submit', async (e) => {
        e.preventDefault();
        alertMsg.classList.add('d-none');

        const email = document.getElementById('login-email').value;
        const senha = document.getElementById('login-senha').value;

        try {
            const res = await fetch('/api/auth/login', {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify({ email, senha })
            });

            if (res.ok) {
                const dados = await res.json();

                localStorage.setItem('token', dados.token);
                localStorage.setItem('usuarioLogado', JSON.stringify(dados));

                window.location.href = '/salas.html';
            } else {
                const erro = await res.text();
                mostrarAlerta(erro || 'Credenciais inválidas!');
            }
        } catch (err) {
            mostrarAlerta('Erro na conexão com o servidor.');
        }
    });

    formCadastro.addEventListener('submit', async (e) => {
        e.preventDefault();
        alertMsg.classList.add('d-none');

        const payload = {
            nome: document.getElementById('cad-nome').value,
            matricula: document.getElementById('cad-matricula').value,
            email: document.getElementById('cad-email').value,
            senha: document.getElementById('cad-senha').value,
            salaId: document.getElementById('cad-sala').value
        };

        try {
            const res = await fetch('/api/auth/cadastrar', {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(payload)
            });

            if (res.ok) {
                mostrarAlerta('Cadastro realizado com sucesso! Faça login.', 'success');
                setTimeout(() => document.getElementById('link-trocar-login').click(), 1500);
            } else {
                const erro = await res.text();
                mostrarAlerta(erro || 'Erro ao realizar cadastro.');
            }
        } catch (err) {
            mostrarAlerta('Erro na conexão com o servidor.');
        }
    });
});
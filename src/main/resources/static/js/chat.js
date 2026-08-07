document.addEventListener('DOMContentLoaded', () => {
    const usuarioSalvo = localStorage.getItem('usuarioLogado');
    const salaSalva = sessionStorage.getItem('salaAtiva');
    const token = localStorage.getItem('token');

    if (!usuarioSalvo || !salaSalva || !token) {
        window.location.href = '/salas.html';
        return;
    }

    const usuario = JSON.parse(usuarioSalvo);
    const sala = JSON.parse(salaSalva);

    document.getElementById('user-display').innerText = usuario.nome;
    document.getElementById('chat-sala-nome').innerText = sala.nome;

    document.getElementById('btn-logout').addEventListener('click', () => {
        localStorage.removeItem('usuarioLogado');
        localStorage.removeItem('token');
        sessionStorage.removeItem('salaAtiva');
        window.location.href = '/index.html';
    });

    const chatMessages = document.getElementById('chat-messages');
    const formMensagem = document.getElementById('form-mensagem');
    const inputMensagem = document.getElementById('input-mensagem');

    const textoInfoSala = document.getElementById('texto-info-sala');
    const textareaInfoSala = document.getElementById('textarea-info-sala');
    const viewInfoContainer = document.getElementById('view-info-container');
    const editInfoContainer = document.getElementById('edit-info-container');
    const btnEditarInfo = document.getElementById('btn-editar-info');
    const btnCancelarEdit = document.getElementById('btn-cancelar-edit');
    const btnSalvarInfo = document.getElementById('btn-salvar-info');

    let stompClient = null;

    function conectar() {
        const socket = new SockJS('/ws');
        stompClient = Stomp.over(socket);

        stompClient.debug = null;

        const headers = {
            'Authorization': `Bearer ${token}`
        };

        stompClient.connect(headers, () => {
            stompClient.subscribe(`/topic/sala/${sala.id}`, (resposta) => {
                const mensagem = JSON.parse(resposta.body);
                exibirMensagem(mensagem);
            });
        }, (erro) => {
            console.error('Erro na conexão WebSocket:', erro);
        });
    }

    function exibirMensagem(msg) {
        const ehMinha = msg.remetente === usuario.nome;

        const messageDiv = document.createElement('div');
        messageDiv.className = `message-bubble ${ehMinha ? 'message-mine' : 'message-other'}`;

        messageDiv.innerHTML = `
            <div class="message-info fw-bold mb-1">${ehMinha ? 'Você' : msg.remetente}</div>
            <div>${escapeHtml(msg.conteudo)}</div>
            <div class="message-info text-end mt-1">${msg.timestamp}</div>
        `;

        chatMessages.appendChild(messageDiv);
        chatMessages.scrollTop = chatMessages.scrollHeight; // Rolagem automática
    }

    function escapeHtml(text) {
        const div = document.createElement('div');
        div.innerText = text;
        return div.innerHTML;
    }

    formMensagem.addEventListener('submit', (e) => {
        e.preventDefault();
        const texto = inputMensagem.value.trim();

        if (texto && stompClient) {
            const chatMessage = {
                remetente: usuario.nome,
                conteudo: texto,
                salaId: sala.id
            };

            stompClient.send(`/app/chat.enviarMensagem/${sala.id}`, {}, JSON.stringify(chatMessage));
            inputMensagem.value = '';
        }
    });

    async function carregarHistorico() {
        try {
            const res = await fetch(`/api/salas/${sala.id}/mensagens`, {
                headers: {
                    'Authorization': `Bearer ${token}`
                }
            });
            if (res.ok) {
                const mensagens = await res.json();
                mensagens.forEach(msg => exibirMensagem(msg));
            }
        } catch (err) {
            console.error('Erro ao carregar histórico:', err);
        }
    }

    const btnInfoSala = document.getElementById('btn-info-sala');

    if (btnInfoSala) {
        btnInfoSala.addEventListener('click', () => {
            carregarInformacoesSala();
        });
    }

    async function carregarInformacoesSala() {
        try {
            const res = await fetch(`/api/salas/${sala.id}`, {
                headers: {
                    'Authorization': `Bearer ${token}`
                }
            });
            if (res.ok) {
                const salaDados = await res.json();
                if (salaDados.informacoesFixas && salaDados.informacoesFixas.trim() !== '') {
                    textoInfoSala.innerText = salaDados.informacoesFixas;
                } else {
                    textoInfoSala.innerText = 'Nenhuma informação fixa cadastrada para esta sala ainda.';
                }
            }
        } catch (err) {
            console.error('Erro ao carregar informações da sala:', err);
        }
    }

    btnEditarInfo.addEventListener('click', () => {
        textareaInfoSala.value = textoInfoSala.innerText.includes('Nenhuma informação') ? '' : textoInfoSala.innerText;
        viewInfoContainer.classList.add('d-none');
        editInfoContainer.classList.remove('d-none');
    });

    btnCancelarEdit.addEventListener('click', () => {
        editInfoContainer.classList.add('d-none');
        viewInfoContainer.classList.remove('d-none');
    });

    btnSalvarInfo.addEventListener('click', async () => {
        const novoTexto = textareaInfoSala.value.trim();

        try {
            const res = await fetch(`/api/salas/${sala.id}/informacoes`, {
                method: 'PUT',
                headers: {
                    'Content-Type': 'application/json',
                    'Authorization': `Bearer ${token}`
                },
                body: JSON.stringify({ informacoesFixas: novoTexto })
            });

            if (res.ok) {
                textoInfoSala.innerText = novoTexto || 'Nenhuma informação fixa cadastrada para esta sala ainda.';
                editInfoContainer.classList.add('d-none');
                viewInfoContainer.classList.remove('d-none');
            } else {
                alert('Erro ao salvar as informações da sala.');
            }
        } catch (err) {
            console.error('Erro ao atualizar informações:', err);
        }
    });

    carregarInformacoesSala();
    carregarHistorico().then(() => {
        conectar();
    });
});
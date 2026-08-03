document.addEventListener('DOMContentLoaded', () => {
    const usuarioSalvo = localStorage.getItem('usuarioLogado');
    const salaSalva = sessionStorage.getItem('salaAtiva');

    if (!usuarioSalvo || !salaSalva) {
        window.location.href = '/salas.html';
        return;
    }

    const usuario = JSON.parse(usuarioSalvo);
    const sala = JSON.parse(salaSalva);

    document.getElementById('user-display').innerText = usuario.nome;
    document.getElementById('chat-sala-nome').innerText = sala.nome;

    document.getElementById('btn-logout').addEventListener('click', () => {
        localStorage.removeItem('usuarioLogado');
        sessionStorage.removeItem('salaAtiva');
        window.location.href = '/index.html';
    });

    const chatMessages = document.getElementById('chat-messages');
    const formMensagem = document.getElementById('form-mensagem');
    const inputMensagem = document.getElementById('input-mensagem');

    let stompClient = null;

    function conectar() {
        const socket = new SockJS('/ws');
        stompClient = Stomp.over(socket);

        stompClient.debug = null;

        stompClient.connect({}, () => {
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
            const res = await fetch(`/api/salas/${sala.id}/mensagens`);
            if (res.ok) {
                const mensagens = await res.json();
                mensagens.forEach(msg => exibirMensagem(msg));
            }
        } catch (err) {
            console.error('Erro ao carregar histórico:', err);
        }
    }

    carregarHistorico().then(() => {
        conectar();
    });
});
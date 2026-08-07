document.addEventListener('DOMContentLoaded', () => {
    const usuarioSalvo = localStorage.getItem('usuarioLogado');
    const token = localStorage.getItem('token');

    if (!usuarioSalvo || !token) {
        window.location.href = '/index.html';
        return;
    }

    const usuario = JSON.parse(usuarioSalvo);
    document.getElementById('user-display').innerText = `Olá, ${usuario.nome}`;

    // Botão de Logout
    document.getElementById('btn-logout').addEventListener('click', () => {
        localStorage.removeItem('usuarioLogado');
        localStorage.removeItem('token');
        sessionStorage.removeItem('salaAtiva');
        window.location.href = '/index.html';
    });

    const listaSalasContainer = document.getElementById('lista-salas');

    async function carregarSalas() {
        try {
            const res = await fetch('/api/salas', {
                headers: {
                    'Authorization': `Bearer ${token}`
                }
            });

            if (!res.ok) {
                throw new Error('Não autorizado ou falha na requisição');
            }

            const salas = await res.json();

            listaSalasContainer.innerHTML = '';

            salas.forEach(sala => {
                const ehMinhaSala = usuario.salaId === sala.id;

                const cardHtml = `
                    <article class="col-md-4">
                        <div class="card h-100 shadow-sm border-0 ${ehMinhaSala ? 'border-start border-4 border-success' : ''}">
                            <div class="card-body d-flex flex-column justify-content-between p-4">
                                <div>
                                    <div class="d-flex justify-content-between align-items-center mb-2">
                                        <h3 class="card-title h5 fw-bold text-success mb-0">${sala.nome}</h3>
                                        ${ehMinhaSala ? '<span class="badge bg-success">Seu Período</span>' : ''}
                                    </div>
                                    <p class="card-text text-muted small">Conecte-se com os estudantes da turma do ${sala.nome}.</p>
                                </div>
                                <button onclick="entrarNaSala(${sala.id}, '${sala.nome}')" class="btn btn-ifpe w-100 mt-3 py-2">
                                    Entrar na Sala
                                </button>
                            </div>
                        </div>
                    </article>
                `;
                listaSalasContainer.innerHTML += cardHtml;
            });
        } catch (err) {
            listaSalasContainer.innerHTML = `
                <div class="alert alert-danger" role="alert">
                    Erro ao carregar as salas. Tente novamente mais tarde.
                </div>
            `;
        }
    }

    carregarSalas();
});

function entrarNaSala(salaId, salaNome) {
    sessionStorage.setItem('salaAtiva', JSON.stringify({ id: Number(salaId), nome: salaNome }));
    window.location.href = '/chat.html';
}
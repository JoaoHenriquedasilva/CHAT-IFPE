(function aplicarTemaInicial() {
    const temaSalvo = localStorage.getItem('tema') || 'light';
    document.documentElement.setAttribute('data-bs-theme', temaSalvo);
})();

document.addEventListener('DOMContentLoaded', () => {
    const btnThemeToggle = document.getElementById('btn-theme-toggle');

    if (btnThemeToggle) {
        atualizarIconeBotao(btnThemeToggle);

        btnThemeToggle.addEventListener('click', () => {
            const temaAtual = document.documentElement.getAttribute('data-bs-theme');
            const novoTema = temaAtual === 'dark' ? 'light' : 'dark';

            document.documentElement.setAttribute('data-bs-theme', novoTema);
            localStorage.setItem('tema', novoTema);
            atualizarIconeBotao(btnThemeToggle);
        });
    }
});

function atualizarIconeBotao(btn) {
    const temaAtual = document.documentElement.getAttribute('data-bs-theme');
    if (temaAtual === 'dark') {
        btn.innerHTML = '☀️ Modo Claro';
        btn.classList.remove('btn-outline-light');
        btn.classList.add('btn-outline-warning');
    } else {
        btn.innerHTML = '🌙 Modo Escuro';
        btn.classList.remove('btn-outline-warning');
        btn.classList.add('btn-outline-light');
    }
}
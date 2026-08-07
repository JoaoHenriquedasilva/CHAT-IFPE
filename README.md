# CHAT IFPE — Sistema de Bate-Papo em Tempo Real

O **CHAT IFPE** é uma aplicação web completa desenvolvida para facilitar a comunicação instantânea entre os estudantes do Instituto Federal de Pernambuco (IFPE). O sistema organiza os alunos em salas temáticas por período acadêmico, permitindo a troca de mensagens em tempo real e mantendo o histórico persistido.

---

## Tecnologias Utilizadas

### **Back-end**
- **Java 25** & **Spring Boot 3**
- **Spring Security** (Autenticação e Autorização)
- **JWT (JSON Web Token)** (Sessão stateless segura)
- **Spring WebSocket + STOMP / SockJS** (Comunicação bidirecional em tempo real)
- **Spring Data JPA & Hibernate** (Mapeamento objeto-relacional)

### **Banco de Dados & Infraestrutura**
- **PostgreSQL** (Hospedado no Supabase)
- **Docker** (Conteinerização multi-stage build)
- **Render** (Hospedagem em nuvem e deploy contínuo)

### **Front-end**
- **HTML5**, **CSS3** (Bootstrap 5)
- **JavaScript (ES6+)** (Consumo de APIs REST e cliente STOMP)

---

## Funcionalidades do Sistema

- **Cadastro e Autenticação de Estudantes:** Registro com validação de e-mail institucional e geração de Token JWT para acesso seguro às rotas protegidas.
- **Salas por Período:** Organização automática dos estudantes por salas correspondentes ao seu período no curso.
- **Bate-papo em Tempo Real:** Envio e recebimento instantâneo de mensagens utilizando arquitetura de Pub/Sub com WebSocket e STOMP.
- **Histórico Persistido:** Carregamento de mensagens anteriores diretamente do banco PostgreSQL via chamadas REST.
- **Informações Fixas da Sala:** Consulta e edição colaborativa de avisos fixos de cada sala.
- **Limpeza Automática:** Rotina programada no back-end para remoção de mensagens antigas da base de dados.

---

## Arquitetura e Deploy

O deploy da aplicação foi realizado no **Render** utilizando um container Docker configurado com multi-stage build (compilação com Maven JDK 25 e execução em JRE 25).

A aplicação em produção está acessível no endereço:
**[https://chat-ifpe.onrender.com](https://chat-ifpe.onrender.com)**

---

## Como Rodar o Projeto Localmente

### **Pré-requisitos**
- Java 25 (ou compatível com a versão configurada no `pom.xml`)
- Maven 3.9+
- Instância do PostgreSQL (local ou remota via Supabase)


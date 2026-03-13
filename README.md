# ⚽ API de Estatísticas de Futebol

API REST para gerenciamento de times, jogadores e estatísticas de futebol.

Este projeto foi desenvolvido utilizando **Java e Spring Boot** e simula um serviço de backend capaz de armazenar times de futebol e estatísticas de jogadores.

---

# 🚀 Funcionalidades

- Criar e gerenciar times de futebol
- Criar e gerenciar jogadores
- Armazenar estatísticas de jogadores (gols, assistências, partidas)
- Relacionamento entre jogadores e times
- Arquitetura de API RESTful
- Documentação interativa da API com Swagger

---

# 🛠 Tecnologias Utilizadas

- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- Banco de dados H2
- Swagger / OpenAPI
- Maven

---

# 📚 Documentação da API

Este projeto inclui documentação com Swagger.

Após executar a aplicação, acesse:

http://localhost:8080/swagger-ui/index.html

A partir daí, é possível testar todos os endpoints da API diretamente no navegador.

---

# 📦 Exemplos de Endpoints

## Times


GET /teams
POST /teams
GET /teams/{id}
DELETE /teams/{id}


## Jogadores


GET /players
POST /players
GET /players/{id}
PUT /players/{id}
DELETE /players/{id}


---

# ⚙️ Executando o Projeto

Clone o repositório:


git clone https://github.com/yourusername/football-stats-api.git


Execute o projeto:


./mvnw spring-boot:run


-API será iniciada em:


http://localhost:8080


---

# 📌 Objetivo do Projeto

Este projeto foi criado para praticar:

- Desenvolvimento backend com Spring Boot
- Criação de APIs REST
- Relacionamentos entre entidades com JPA
- Documentação de APIs com Swagger

---

# 👨‍💻 Autor

**Sergio Mirabelo**

Desenvolvedor Backend focado no ecossistema Java e Spring.

GitHub:  
https://github.com/sergiomirabelo
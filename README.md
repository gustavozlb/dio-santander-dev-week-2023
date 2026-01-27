# Santander Dev Week 2023

Java RESTful API criada para a Santander Dev Week, adaptada e expandida com entidades próprias como **Game**, **Cart**, **Order**, **Review** e **User**.

## 🚀 Principais Tecnologias
- **Java 17** → versão usada no SantanderDevWeek2023, aproveitando recursos modernos da linguagem.  
- **Spring Boot 3** → produtividade máxima com autoconfiguração e suporte atualizado.  
- **Spring Data JPA** → abstração da camada de persistência, simplificando o acesso ao banco de dados.  
- **H2 Database** → banco em memória para testes rápidos, configurado em modo PostgreSQL para suportar `SEQUENCE`.  
- **OpenAPI (Swagger)** → documentação interativa dos endpoints.  
- **Railway** → deploy e monitoramento na nuvem, com suporte a bancos de dados e pipelines CI/CD.  

---

## ▶️ Como rodar o projeto (Gradle)

1. Clone o repositório:
   ```bash
   git clone https://github.com/gustavozlb/santander-dev-week-2023.git
   cd santander-dev-week-2023
2. Clone o repositório:
   ```bash
   ./gradlew bootRun

(no Windows, use gradlew.bat bootRun)
# 🎨 Link do Figma
[👉 Clique aqui para abrir o Figma](https://www.figma.com/file/0ZsjwjsYlYd3timxqMWlbj/SANTANDER---Projeto-Web%2FMobile?type=design&node-id=1421%3A432&mode=design&t=6dPQuerScEQH0zAn-1)

O Figma foi utilizado para abstração inicial do dev week.  
No meu projeto, o domínio foi expandido para refletir um e-commerce de games com carrinho, pedidos e avaliações.


# 📊 Diagrama de Classes (Domínio da API)
 ```mermaid
classDiagram
  class User {
    -String name
    -String email
    -String password
    -String accountNumber
    -Cart cart
    -Review[] reviews
    -Order[] orders
  }

  class Game {
    -String title
    -String genre
    -BigDecimal price
    -String description
    -Review[] reviews
  }

  class Cart {
    -Game[] games
    -User user
    +BigDecimal calculateTotal()
  }

  class Order {
    -Cart cart
    -User user
    -LocalDateTime createdAt
  }

  class Review {
    -Game game
    -User user
    -int note
    -String comment
    -LocalDateTime createdAt
  }

  User "1" *-- "1" Cart
  User "1" *-- "N" Order
  User "1" *-- "N" Review
  Cart "1" *-- "N" Game
  Game "1" *-- "N" Review
 ```
# 🔗 Endpoints principais
POST /users → cria um usuário

GET /users/{id} → busca usuário por ID

POST /games → cria um jogo

GET /games → lista todos os jogos

POST /carts → cria um carrinho

POST /orders → cria um pedido

POST /reviews → cria uma avaliação

# 📌 IMPORTANTE
Este projeto foi construído com foco educacional, inspirado na Santander Dev Week.
A versão oficial da DIO está disponível em:
👉 digitalinnovationone/santander-dev-week-2023-api

Lá incluímos todos os endpoints de CRUD, além de aplicar boas práticas (uso de DTOs e refinamento na documentação da OpenAPI). Sendo assim, caso queira um desafio/referência mais completa é só acessar 👊🤩


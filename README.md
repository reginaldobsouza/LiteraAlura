# LiteraAlura - Catálogo de Livros

![Java](https://img.shields.io/badge/Java-17-blue)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.5-brightgreen)
![License](https://img.shields.io/badge/License-GPLv3-blue.svg)

## 📖 Sobre o Projeto

**LiteraAlura** é uma aplicação de console desenvolvida como parte do desafio de programação do programa **Oracle Next Education (ONE) - Turma 8**, em parceria com a **Alura Latam**.

O objetivo do projeto é construir um catálogo de livros interativo que consome a API pública [Gutendex](https://gutendex.com/) para buscar informações sobre livros e autores, e persistir esses dados em um banco de dados PostgreSQL.

## ✨ Funcionalidades

A aplicação funciona via linha de comando e oferece um menu com as seguintes opções:

1.  **Buscar livro pelo título**: Consulta a API Gutendex, busca um livro pelo título e o salva no banco de dados local, incluindo informações do autor.
2.  **Listar livros registrados**: Exibe todos os livros que foram salvos no banco de dados.
3.  **Listar autores registrados**: Exibe todos os autores que foram salvos no banco de dados.
4.  **Listar autores vivos em um determinado ano**: Solicita um ano e exibe uma lista de autores que estavam vivos naquele período.
5.  **Listar livros em um determinado idioma**: Permite ao usuário escolher um idioma (Espanhol, Inglês, Francês, Português) e lista todos os livros registrados nesse idioma.
6.  **Sair**: Encerra a aplicação.

## 🛠️ Tecnologias Utilizadas

-   **Java 17**: Linguagem principal do projeto.
-   **Spring Boot**: Framework para criação da aplicação.
-   **Spring Data JPA**: Para persistência de dados e comunicação com o banco.
-   **PostgreSQL**: Sistema de gerenciamento de banco de dados relacional.
-   **Maven**: Gerenciador de dependências e build do projeto.
-   **Jackson**: Biblioteca para manipulação de JSON, utilizada para desserializar a resposta da API.
-   **API Gutendex**: Fonte externa para os dados dos livros.

## ⚙️ Instalação e Execução

### Pré-requisitos

-   Java Development Kit (JDK) 17 ou superior.
-   Apache Maven 3.8 ou superior.
-   Uma instância do PostgreSQL em execução.

### Passos

1.  **Clone o repositório:**
    ```bash
    git clone <url-do-seu-repositorio>
    cd LiteraAlura
    ```

2.  **Configure o Banco de Dados:**
    - Crie um banco de dados no PostgreSQL chamado `alura_literalura`.
    - Abra o arquivo `src/main/resources/application.properties` e ajuste as credenciais de acesso ao seu banco de dados:
      ```properties
      spring.datasource.url=jdbc:postgresql://localhost:5432/alura_literalura
      spring.datasource.username=seu_usuario_postgres
      spring.datasource.password=sua_senha_postgres
      ```

3.  **Compile e execute o projeto:**
    - Utilize o Maven para compilar e empacotar a aplicação:
      ```bash
      mvn clean install
      ```
    - Execute a aplicação:
      ```bash
      java -jar target/LiteraAlura-0.0.1-SNAPSHOT.jar
      ```

## ⚖️ Licença

Este projeto está sob a licença GNU General Public License v3.0. Veja o arquivo `LICENSE` para mais detalhes.

---
*Desenvolvido como parte do programa Alura + Oracle Next Education.*


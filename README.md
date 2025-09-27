# 📌 Stockly API

API desenvolvida para fins educativos, utilizando **Spring Boot 3**, com foco em treinar os conceitos de **CRUD**, **relacionamentos entre entidades** e **boas práticas de REST**.

## 🚀 Tecnologias

* Java 21
* Spring Boot 3+
* Spring Data JPA
* Lombok
* H2 Database (ou outra configurada)
* MySQL
* Maven

## 📖 Descrição

A API possui duas entidades principais:

* **User** 👤

  * Um usuário pode ter **muitos produtos** associados.
  * Campos principais: `id`, `name`, `email`, `status`, `createdAt`, `updatedAt`.

* **Product** 📦

  * Produto pertencente a um usuário.
  * Campos principais: `id`, `name`, `category`, `quantity`, `price`, `createdAt`, `updatedAt`.

📌 O relacionamento é **1:N (um para muitos)** → *Um User pode ter vários Products*.

## 🔗 Endpoints

A API expõe endpoints REST para **criação, listagem, atualização e exclusão** de `User` e `Product`.
Os métodos suportados são:

* `POST` → Criar
* `GET` → Buscar (todos ou por ID)
* `PATCH` → Atualizar parcialmente
* `PUT` → Atualizar parcialmente (lógica no backend)
* `DELETE` → Excluir

## 🧪 Testando a API

Para facilitar os testes, disponibilizamos uma **coleção do Postman** com todos os endpoints configurados:

👉 [Acesse a coleção aqui](https://.postman.co/workspace/My-Workspace~57d2f83c-e439-4feb-8847-4e5d1d67001c/environment/25928681-032ac400-c865-4267-a608-ce18668568c7?action=share&creator=25928681&active-environment=25928681-032ac400-c865-4267-a608-ce18668568c7)

Basta importar no Postman e executar as requisições.

## ▶️ Como rodar o projeto

1. Clone o repositório:

   ```bash
   git clone https://github.com/ViniciusDevAssis/stockly-2
   ```
2. Acesse a pasta:
3. Rode o projeto:

   ```bash
   mvn spring-boot:run
   ```
4. A API ficará disponível em:

   ```
   http://localhost:8080
   ```


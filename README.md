# Spring AI - Sugestor de Filmes Inteligente

Sistema web desenvolvido para a disciplina de POO que realiza a integração do **Spring Framework** com a Inteligência Artificial Generativa **Google Gemini**.

O objetivo é recomendar filmes baseados em um gênero informado pelo usuário, fornecendo título, sinopse e uma nota baseada na crítica popular, persistindo esse histórico em banco de dados.

## 🛠 Tecnologias Utilizadas

* **Spring Boot 3.5.8**: Estrutura principal do projeto.
* **Spring AI**: Para integração com o modelo Gemini.
* **Spring Data JPA**: Para persistência de dados.
* **H2 Database**: Banco de dados relacional em memória.
* **Thymeleaf**: Motor de template para as telas web.
* **Java 17**: Versão da linguagem.

## 🚀 Como Utilizar

Para rodar o projeto, você precisará de uma API Key do Google e do ID do seu projeto no Google Cloud.

### 1. Obter as Credenciais
1.  Acesse o **[Google AI Studio](https://aistudio.google.com)**.
2.  Clique em **"Get API key"** e crie uma nova chave.
3.  Copie a chave gerada.
4.  No cabeçalho da página (ou no console do Google Cloud), verifique o **Project ID** (geralmente é um número longo ou um nome como `gen-lang-client-...`).

### 2. Configuração

Abra o arquivo `src/main/resources/application.properties` e insira suas credenciais conforme abaixo:

```properties
spring.application.name=smart-tasks

# Configuração do Banco de Dados H2
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
spring.jpa.show-sql=true
spring.jpa.hibernate.ddl-auto=update

# --- CONFIGURAÇÃO DA IA ---

# INSIRA SUA CHAVE ABAIXO (Começa com AIza...)
spring.ai.google.genai.api-key=SUA_CHAVE_AQUI

# INSIRA A ID DO SEU PROJETO AQUI (Número ou gen-lang-client...)
spring.ai.google.genai.project-id=SEU_PROJECT_ID_AQUI

```
# Modelo escolhido
spring.ai.google.genai.chat.options.model=gemini-2.5-flash

### 3. Executando

1. Execute a classe principal `AiApplication`.
2. Acesse no navegador: [http://localhost:8080](http://localhost:8080)

## 🧩 Integração

A lógica de inteligência artificial foi implementada na classe `FilmeController`, utilizando a interface `ChatModel` do **Spring AI** para enviar prompts dinâmicos e processar a resposta textual do **Gemini**.

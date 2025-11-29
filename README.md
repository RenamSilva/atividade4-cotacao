# Atividade 04 - Sistema de Cotação de Moedas (MVC)

Este projeto implementa um sistema em Java usando arquitetura **MVC** que consome a API pública de cotação de moedas da AwesomeAPI.

API utilizada: `https://economia.awesomeapi.com.br/json/last/{MOEDA}-BRL`  
Exemplo: `https://economia.awesomeapi.com.br/json/last/USD-BRL`

## Estrutura do Projeto

- `br.com.atividade04.model`
  - `Moeda` — representa informações básicas da moeda.
  - `Cotacao` — representa os dados retornados pela API para uma cotação específica.
- `br.com.atividade04.controller`
  - `CotacaoController` — faz a requisição HTTP, trata o JSON e devolve o objeto de domínio.
- `br.com.atividade04.view`
  - `ConsoleView` — interação via console com o usuário.
  - `Main` — classe principal que inicia a aplicação.

## Requisitos

- Java 11 ou superior
- Maven 3.x
- Acesso à internet (para consumir a API de cotações)
- Dependência externa:
  - `com.google.code.gson:gson` (já configurada no `pom.xml`)

## Como compilar

Dentro da pasta do projeto:

```bash
mvn clean package
```

Isso irá gerar um arquivo `.jar` com todas as dependências em:

```text
target/cotacao-mvc-1.0-SNAPSHOT-jar-with-dependencies.jar
```

## Como executar

Após o `mvn package`, execute o comando:

```bash
java -jar target/cotacao-mvc-1.0-SNAPSHOT-jar-with-dependencies.jar
```

## Como usar

1. Ao iniciar o sistema, será solicitado o código da moeda (por exemplo: `USD`, `EUR`, `BTC`).
2. O sistema monta o par `{MOEDA}-BRL` e consulta a API da AwesomeAPI.
3. A cotação atual (campo `bid`) será exibida na tela.
4. Você pode fazer novas consultas ou sair digitando `N` quando perguntado.

## Observações

- Caso a API não esteja disponível ou o código de moeda seja inválido, uma mensagem de erro será mostrada.
- O projeto segue uma estrutura em camadas clara (MVC), separando responsabilidades entre **Model**, **Controller** e **View**.

# Sistema de Controle de Estoque Concorrente

## 1. Identificação

**Instituição:** Instituto Federal do Triângulo Mineiro (IFTM) – Campus Paracatu  
**Curso:** Análise e Desenvolvimento de Sistemas  
**Disciplina:** Programação Orientada a Objetos

**Integrantes:**
- Caleb de Jesus Braga
- Luis Philipe Braga de Oliveira
- Kawany Aparecida Cardoso Borges

**Tema:** Sistema de Controle de Estoque Concorrente.

## 2. Contexto do Sistema

O Sistema de Controle de Estoque Concorrente é uma aplicação desenvolvida em Java que permite cadastrar, consultar, atualizar e excluir produtos, além de registrar entradas e vendas de mercadorias.

A aplicação utiliza JDBC para realizar a comunicação com o PostgreSQL e Threads para executar operações de venda simultaneamente. Durante as simulações, diferentes usuários podem tentar realizar vendas do mesmo produto ao mesmo tempo. O sistema utiliza atualizações condicionais e transações no banco de dados para impedir que o estoque fique negativo e manter a consistência das informações.

## 3. Tecnologias e Pré-requisitos

- Java JDK 21.0.11.
- Maven para gerenciamento de dependências.
- PostgreSQL como banco de dados relacional.
- JDBC para comunicação com o banco.
- Git e GitHub para versionamento do projeto.

### Configuração do banco de dados

O projeto utiliza o banco de dados `estoque_db`.

O arquivo de conexão está localizado em:

`src/main/java/br/com/caleb/estoque/database/Conexao.java`

A URL de conexão utilizada é:

`jdbc:postgresql://localhost:5432/estoque_db`

O usuário e a senha são configurados por meio das variáveis de ambiente:

- `DB_USER`: usuário do PostgreSQL.
- `DB_PASSWORD`: senha do PostgreSQL.

Essas variáveis devem ser configuradas na execução do projeto, sem armazenar credenciais diretamente no código-fonte.

## 4. Como Executar

### 1. Preparar o banco de dados

- Instale e inicie o PostgreSQL.
- Crie um banco de dados chamado `estoque_db`.
- Abra o pgAdmin e acesse o Query Tool desse banco.
- Execute o script localizado em `database/schema.sql`.

O script cria as tabelas `produto` e `movimentacao`, incluindo suas chaves e restrições.

### 2. Abrir o projeto

- Abra a pasta do projeto na IntelliJ IDEA.
- Aguarde a sincronização das dependências Maven.
- Configure as variáveis de ambiente `DB_USER` e `DB_PASSWORD` na configuração de execução.

### 3. Executar a aplicação

Localize a classe:

`src/main/java/br/com/caleb/estoque/Main.java`

Execute o método `main()` para iniciar o sistema.

### 4. Utilizar o sistema

O menu principal permite:

1. Cadastrar produtos.
2. Listar produtos.
3. Atualizar produtos.
4. Excluir produtos.
5. Registrar entradas no estoque.
6. Registrar vendas.
7. Simular vendas concorrentes.
8. Consultar o histórico de movimentações.
0. Encerrar o sistema.

## 5. Organização do Projeto

O código está dividido em pacotes de acordo com suas responsabilidades:

- `dao`: acesso e operações no banco de dados.
- `database`: gerenciamento da conexão JDBC.
- `model`: representação das entidades do sistema.
- `service`: regras de negócio e movimentações de estoque.

As classes principais são `Main`, `ProdutoDAO`, `MovimentacaoDAO`, `MovimentacaoService` e `TarefaVenda`.

---

**Projeto acadêmico desenvolvido para a disciplina de Programação Orientada a Objetos – IFTM.**
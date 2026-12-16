# Sistema de Estoque

Sistema de controle de estoque em linha de comando (CLI), feito em Java, com os dados salvos em um banco MySQL. Projeto de portfólio.

## Funcionalidades

- Buscar produto por nome
- Alterar preço de um produto
- Alterar quantidade de um produto
- Adicionar quantidade ao estoque
- Remover quantidade do estoque
- Cadastrar novo produto (não permite nome repetido)
- Remover produto (com confirmação)
- Alterar nome de um produto
- Mostrar todos os produtos

Validações: valores negativos e remoção maior que o estoque são recusados, e digitar texto onde se espera um número não derruba o programa.

## Tecnologias

- Java (JDK 25)
- MySQL 8
- JDBC (MySQL Connector/J)
- VS Code, Git e GitHub

## Como rodar

Pré-requisitos: JDK, MySQL Server e o My
SQL Connector/J (https://dev.mysql.com/downloads/connector/j/).

1. Clone o repositório.
2. Crie o banco: abra o arquivo `banco.sql` no MySQL Workbench e execute.
3. Baixe o Connector/J e coloque o arquivo `.jar` na pasta `lib`.
4. Abra a pasta no VS Code (com o Extension Pack for Java) e execute o `Main.java`.
5. Ao iniciar, o programa pede a senha do banco (usuário `root`, `localhost:3306`, banco `estoque`). A senha não fica salva no código.

Os preços devem ser digitados com vírgula (ex.: 10,50).

## Evolução do projeto

- **Versão 1:** os produtos ficavam numa lista (`ArrayList`) na memória e eram perdidos ao fechar o programa. [Primeiro commit](https://github.com/AnnaJAVA/sistema-estoque-java/commit/2d89963).
- **Versão 2 (atual):** os produtos ficam num banco MySQL, acessado com JDBC. O menu usa comandos SQL (`INSERT`, `SELECT`, `UPDATE`, `DELETE`), com validação das entradas e o script `banco.sql` para recriar o banco.

## Possíveis melhorias

- Separar o `Main` em métodos, um por opção
- Fechar os recursos do banco automaticamente (`try-with-resources`)
- Esconder a senha ao digitar
## Sobre o projeto

Projeto criado para praticar conceitos de Java como estruturas de controle, coleções e orientação a objetos, com foco em encapsulamento e validação de dados dentro da própria classe `Produto`.

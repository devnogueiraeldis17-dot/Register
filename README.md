# Sistema de Cadastro CRUD em Java

Este é um **programa simples em Java** que implementa um sistema de cadastro usando **CRUD (Create, Read, Update, Delete)**. Ele permite cadastrar, listar, atualizar e remover registros de usuários com informações básicas: **nome, idade e e-mail**.

---

## Funcionalidades

- **Cadastrar** novos usuários (nome, idade, e-mail)
- **Listar** todos os usuários cadastrados
- **Atualizar** informações de um usuário existente pelo ID
- **Remover** um usuário pelo ID

---

## Tecnologias

- Java 17+  
- Estrutura de dados: `ArrayList`  
- Console para entrada e saída de dados (`Scanner`)

---

## Estrutura do Projeto


Register/ # Pasta do projeto
├── src/
│ ├── controller/ # Contém a lógica do CRUD
│ │ └── RegisterController.java
│ ├── model/ # Classe que representa o registro
│ │ └── RegisterModel.java
│ └── view/ # Classe principal que executa o programa
│ └── RegisterView.java
└── README.md # Este arquivo

## Como Executar

1. Clone o repositório: 
git clone https://github.com/devnogueiraeldis17-dot/Register.git

Entre na pasta do projeto:
cd Register

Compile os arquivos Java:

javac src/**/*.java

Execute o programa:
java -cp src view.RegisterView

Exemplo de Uso

*--------------------*
*Sistema de Cadastro*
*--------------------*
1 - Cadastrar
2 - Listar
3 - Atualizar
4 - Remover
*-------------------*
Escolha uma opção: 1

Cadastro
Name: João Silva
Age: 25
Mail: joao.silva@email.com
Cadastro realizado com sucesso!

Escolha uma opção: 2
*---Cadastros---*
Id: 1 Name: João Silva Age: 25 Mail: joao.silva@email.com
Observações
O ID é gerado automaticamente para cada cadastro.

Os e-mails são armazenados em letras minúsculas para consistência.

O sistema funciona completamente pelo console.

Autor
Eldis Nogueira

Licença
Este projeto é distribuído sob a licença MIT.


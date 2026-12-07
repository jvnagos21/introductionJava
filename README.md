# ☕ Introduction Java — Estruturas Condicionais (if / else)

Projeto de estudo em **Java** para praticar **estruturas condicionais** (`if`, `else if`, `else`) junto com **entrada de dados pelo terminal** usando a classe `Scanner`.

O programa pergunta o nome, a idade e se a pessoa é estudante, e responde com mensagens diferentes de acordo com cada resposta.

---

## 📚 Conceitos praticados

- Declaração de variáveis dos tipos `String`, `int` e `boolean`
- Leitura de dados do usuário com `Scanner` (`nextLine()`, `nextInt()`, `nextBoolean()`)
- Condicionais simples: `if` / `else`
- Condicionais encadeadas: `if` / `else if` / `else`
- Operadores de comparação: `>=`, `<=`, `<`, `==`
- Verificação de texto vazio com `String.isEmpty()`
- Fechamento do recurso com `scanner.close()`

---

## ⚙️ Como funciona

| Entrada | Condição | Mensagem |
|---|---|---|
| Nome | vazio | `You didn't enter your name! 😡` |
| Nome | preenchido | `Hello <nome>! 😁👍` |
| Idade | `>= 65` | `You are an old man!` |
| Idade | `< 0` | `You haven't been born yet!` |
| Idade | `== 0` | `You are a baby!` |
| Idade | `<= 10` | `You are a child!` |
| Idade | `< 18` | `You are a teenager!` |
| Idade | `>= 18` | `You are an adult!` |
| Estudante | `true` | `You are a student!` |
| Estudante | `false` | `You are not a student!` |

> 💡 A ordem dos `else if` importa: o Java testa as condições de cima para baixo e executa apenas o **primeiro** bloco verdadeiro.

---

## 🖥️ Exemplo de execução

```
Enter your name:
João
enter your age: 20
Are you a student (true or false
true
Hello João! 😁👍
You are an adult!
You are a student!
```

---

## 📁 Estrutura do projeto

```
introductionJava/
├── .idea/          # Configurações do IntelliJ IDEA
├── src/
│   └── Main.java   # Código-fonte do programa
├── .gitignore
└── ifJava.iml      # Arquivo do módulo do IntelliJ
```

---

## 🚀 Como executar

### Pré-requisitos
- [JDK](https://www.oracle.com/java/technologies/downloads/) 8 ou superior

### Pelo terminal

```bash
# Clone o repositório
git clone https://github.com/jvnagos21/introductionJava.git
cd introductionJava/src

# Compile
javac Main.java

# Execute
java Main
```

### Pelo IntelliJ IDEA
1. Abra a pasta do projeto no IntelliJ
2. Abra o arquivo `src/Main.java`
3. Clique em **Run ▶️** ao lado do método `main`

---

## 🛠️ Tecnologias

- Java
- IntelliJ IDEA

---

## 👨‍💻 Autor

Feito por **João Vitor Meira Vieira** durante os estudos de Java.

[![GitHub](https://img.shields.io/badge/GitHub-jvnagos21-181717?style=for-the-badge&logo=github)](https://github.com/jvnagos21)

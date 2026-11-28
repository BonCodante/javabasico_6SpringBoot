# ☕ Exercícios Java Profissional (Java 17+)

Repositório com exercícios práticos sobre manipulação moderna de arquivos (NIO.2), programação concorrente, testes unitários com JUnit 5, Maven, Logging e acesso a banco de dados com JDBC.

## 🧠 Conteúdos Praticados

- **Arquivos e Diretórios (`java.nio.file`):** `Files.writeString`, `readString`, `createDirectories`, `copy`, `move`, `list` e `walk`
- **Concorrência:** `Thread`, `AtomicInteger` e `ExecutorService`
- **Qualidade e Build:** Testes unitários com JUnit 5 e estrutura de projeto Maven (`pom.xml`)
- **Observabilidade:** Logs estruturados com `java.util.logging.Logger`
- **Banco de Dados (JDBC):** Conexão MySQL, `DatabaseMetaData`, `PreparedStatement` e mapeamento de `ResultSet`

---

## 📂 Lista de Exercícios

1. **Exercicio01:** Escrita e leitura de texto com `Files.writeString()` e `Files.readString()`.
2. **Exercicio02:** Consulta de caminho absoluto, tamanho e última modificação de arquivo.
3. **Exercicio03:** Criação de diretórios aninhados (`dados/alunos`) com `Files.createDirectories()`.
4. **Exercicio04:** Cópia de arquivo para pasta `backup` com `Files.copy()`.
5. **Exercicio05:** Listagem de arquivos do diretório atual usando `Files.list()`.
6. **Exercicio06:** Execução simultânea de duas `Threads` imprimindo seus nomes.
7. **Exercicio07:** Incremento seguro entre threads utilizando `AtomicInteger`.
8. **Exercicio08:** Teste unitário com JUnit 5 (`@Test` e `assertEquals`) para soma.
9. **Exercicio09:** Configuração mínima de projeto Maven (`pom.xml`) com Java 17.
10. **Exercicio10:** Registro de mensagens informativas com `java.util.logging.Logger`.
11. **Exercicio11:** Leitura de arquivo linha a linha e contagem de linhas não vazias.
12. **Exercicio12:** Varredura recursiva de pastas com `Files.walk()` para contar arquivos `.java`.
13. **Exercicio13:** Movimentação automatizada de arquivos `.txt` de `entrada` para `processados`.
14. **Exercicio14:** Conexão JDBC com MySQL e inspeção via `DatabaseMetaData`.
15. **Exercicio15:** Inserção segura de registros usando `PreparedStatement`.
16. **Exercicio16:** Consulta por ID e conversão de `ResultSet` para objeto `Produto`.
17. **Exercicio17:** Execução paralela de tarefas com `ExecutorService` e `awaitTermination()`.

---

## 🚀 Como Executar

1. Certifique-se de ter o **JDK 17+** e o **Maven** instalados.
2. Para rodar os testes automatizados via Maven:
   ```bash
   mvn test

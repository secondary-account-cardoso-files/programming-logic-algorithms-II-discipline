# Programming Logic & Algorithms II Discipline

![Java](https://img.shields.io/badge/Java-17-blue?logo=java)
![Maven](https://img.shields.io/badge/Maven-3.8.6-red?logo=apachemaven)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-2.7.0-brightgreen?logo=springboot)
![License](https://img.shields.io/github/license/secondary-account-cardoso-files/programming-logic-algorithms-II-discipline)

---

## 🚀 Tecnologias Utilizadas

- **Java 17** &nbsp;![Java](https://img.shields.io/badge/Java-17-blue?logo=java)
- **Maven** &nbsp;![Maven](https://img.shields.io/badge/Maven-3.8.6-red?logo=apachemaven)
- **Spring Boot** &nbsp;![Spring Boot](https://img.shields.io/badge/Spring%20Boot-2.7.0-brightgreen?logo=springboot)
- **JUnit** para testes automatizados
- **Lombok** para simplificação de código Java
- **GitHub Actions** para CI/CD

---

## 🗂️ Mapeamento de Arquivos e Classes

### `pom.xml`

Arquivo de configuração do Maven. Gerencia dependências, plugins e configurações do projeto.

- **Como usar:**
  - Adicione dependências no bloco `<dependencies>`.
  - Configure plugins no bloco `<build>`.

### `src/main/java/`

Contém o código-fonte principal da aplicação.

- **`Application.java`**  
  Classe principal. Ponto de entrada da aplicação Spring Boot.

  ```java
  public class Application {
      public static void main(String[] args) {
          SpringApplication.run(Application.class, args);
      }
  }
  ```

- **`controller/`**  
  Classes responsáveis por receber requisições HTTP e retornar respostas.

  - Exemplo: `StudentController.java`

- **`service/`**  
  Lógica de negócio da aplicação.

  - Exemplo: `StudentService.java`

- **`model/`**  
  Representação das entidades do domínio.

  - Exemplo: `Student.java`, `Course.java`

- **`repository/`**  
  Interfaces para acesso a dados (banco de dados).
  - Exemplo: `StudentRepository.java`

### `src/test/java/`

Testes automatizados utilizando JUnit.

---

## 📦 Como Clonar e Rodar Localmente

### 1. Clone o repositório

**Via SSH**

```bash
git clone git@github.com:secondary-account-cardoso-files/programming-logic-algorithms-II-discipline.git
```

**Via HTTPS**

```bash
git clone https://github.com/secondary-account-cardoso-files/programming-logic-algorithms-II-discipline.git
```

### 2. Acesse a pasta do projeto

```bash
cd programming-logic-algorithms-II-discipline
```

### 3. Compile e rode a aplicação

```bash
./mvnw spring-boot:run
```

ou

```bash
mvn spring-boot:run
```

### 4. Acesse no navegador

```
http://localhost:8080
```

---

> **Dica:**  
> Para rodar os testes, utilize:
>
> ```bash
> mvn test
> ```

---

Feito com 💡 para facilitar o ensino e aprendizado de lógica de programação!

[⬅️ Voltar ao README Principal](../README.md)

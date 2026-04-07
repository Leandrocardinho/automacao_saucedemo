# 🛒 Automação de Testes - SauceDemo (Web)

Este projeto apresenta uma solução de automação de testes para o e-commerce **SauceDemo**, focando no fluxo completo de compra de produtos. O framework foi desenvolvido utilizando as melhores práticas de mercado, como **Page Objects**, **BDD** e **Relatórios com Evidências (Screenshots)**.

---

### 🚀 Tecnologias Utilizadas

* **Linguagem:** Java 17
* **Gerenciador de Dependências:** Maven
* **Framework de Teste:** JUnit 5
* **Automação Web:** Selenium WebDriver
* **BDD (Behavior Driven Development):** Cucumber
* **Gerenciamento de Driver:** WebDriverManager
* **Injeção de Dependência:** PicoContainer
* **Relatórios:** Allure Report

---

### 🏗️ Arquitetura do Projeto

A estrutura segue o padrão **Page Object Model (POM)** para garantir fácil manutenção e reuso de código:

```plaintext
src/test/java
├── pages       # Mapeamento de elementos e ações das páginas (Encapsulamento)
├── steps       # Implementação dos passos do Cucumber e Hooks (Lógica de Teste)
├── runners     # Classe de execução centralizada (JUnit Platform Suite)
src/test/resources
└── features    # Arquivos .feature com cenários de negócio em Gherkin
```

**📊 Relatórios com Allure Report**

O projeto utiliza o Allure Report para a geração de relatórios de execução detalhados. Com ele, é possível visualizar:

Gráficos de Pass/Fail, Visão geral da saúde do projeto.

Passos do BDD: Detalhamento de cada Given/When/Then executado.

Captura de Tela (Screenshots): Em caso de falha, o framework captura automaticamente um print da tela e anexa ao relatório na seção Execution, facilitando a triagem de bugs.

Para gerar e visualizar o relatório, utilize o comando:
```
Bash
allure serve allure-results

```
🏃 Como Clonar e Executar

1. Clonar o Repositório

```
Bash
git clone [https://github.com/Leandrocardinho/automacao_saucedemo.git](https://github.com/Leandrocardinho/automacao_saucedemo.git)
cd automacao_saucedemo
```
3. Executar os Testes
```
Bash
mvn clean test -Dtest=steps.RunnerTest


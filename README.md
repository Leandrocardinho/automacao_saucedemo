***🛒 Automação de Testes - SauceDemo (Web)***

Este projeto apresenta uma solução de automação de testes para o e-commerce SauceDemo, focando no fluxo completo de compra de produtos. O framework foi desenvolvido utilizando as melhores práticas de mercado, como Page Objects, BDD e Relatórios com Evidências (Screenshots).

***🚀 Tecnologias Utilizadas***
O projeto foi construído com as seguintes ferramentas:

Linguagem: Java 15

Gerenciador de Dependências: Maven

Framework de Teste: JUnit 5

Automação Web: Selenium WebDriver (v4.25.0)

BDD (Behavior Driven Development): Cucumber (v7.20.1)

Gerenciamento de Driver: WebDriverManager

Injeção de Dependência: PicoContainer (compartilhamento de instância do driver)

Relatórios: Allure Report (com captura automática de screenshots em caso de falha)

🏗️ Arquitetura do Projeto
A estrutura segue o padrão Page Object Model (POM) para garantir fácil manutenção e reuso de código:

Plaintext
src/test/java
├── pages       # Mapeamento de elementos e ações das páginas
├── steps       # Implementação dos passos do Cucumber e Hooks
├── runners     # Classe de execução (JUnit Platform Suite)
src/test/resources
└── features    # Arquivos .feature escritos em Gherkin (Português)
🛠️ Configurações Especiais
Modo Convidado: O navegador Chrome é iniciado com --guest para evitar pop-ups de salvamento de senha que podem travar a automação.

Evidências Automáticas: O arquivo Hooks.java está configurado para capturar e anexar um screenshot ao relatório Allure sempre que um cenário falhar.

🏃 Como Executar os Testes
Pré-requisitos:

Java JDK 15 ou superior.

Maven instalado e configurado no PATH.

Allure Commandline instalado (para visualizar o relatório).

Clonar o repositório:

Bash
git clone https://github.com/Leandrocardinho/automacao_saucedemo.git
cd automacao_saucedemo
Executar os testes via terminal:

Bash
mvn clean test
Gerar e abrir o relatório de evidências:

Bash
allure serve allure-results

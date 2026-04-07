package steps;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.io.ByteArrayInputStream;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.github.bonigarcia.wdm.WebDriverManager;
import io.qameta.allure.Allure;
import pages.Base;

public class Hooks {
    Base base; // Para ter acesso ao driver compartilhado

    // Construtor que recebe a instância da classe Base
    public Hooks(Base base) {
        this.base = base;
    }   

    @Before 
    public void setUp() {
        // aqui posso colocar código de configuração antes de cada 
        WebDriverManager.chromedriver().setup();
        
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--guest"); 
        options.addArguments("--start-maximized");

        // Abre o navegador UMA vez só, já com as opções
        base.driver = new ChromeDriver(options);

    }

    @After
     public void finalizar(Scenario scenario){
        // Se o teste falhar, tira o print ANTES de fechar o navegador(ALLURE)
       if (scenario.isFailed()) {
        try {
            // Tira o print como um array de bytes
            byte[] screenshot = ((TakesScreenshot) base.driver).getScreenshotAs(OutputType.BYTES);
            
            // Especifica que é uma imagem PNG para o Allure não tratar como texto
            Allure.addAttachment("Print de Erro", "image/png", new ByteArrayInputStream(screenshot), "png");
            
            System.out.println("DEBUG: Print capturado para o cenário: " + scenario.getName());
        } catch (Exception e) {
            System.out.println("DEBUG: Erro ao capturar print: " + e.getMessage());
        }
    }

        // Fecha o navegador
        if (base.driver != null) {
            base.driver.quit();
            }
        }
     }

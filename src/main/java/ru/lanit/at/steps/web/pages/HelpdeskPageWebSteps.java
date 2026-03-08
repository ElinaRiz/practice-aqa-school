package ru.lanit.at.steps.web.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import io.cucumber.java.ru.Когда;
import ru.lanit.at.steps.web.AbstractWebSteps;
import ru.lanit.at.utils.web.pagecontext.PageManager;

import java.time.Duration;

import static ru.lanit.at.utils.VariableUtil.replaceVars;

public class HelpdeskPageWebSteps extends AbstractWebSteps {

    public HelpdeskPageWebSteps(PageManager pageManager) {
        super(pageManager);
    }

    @Когда("загрузить в поле {string} файл {string}")
    public void uploadFile(String elementName, String fileName) {
        SelenideElement element = pageManager
                .getCurrentPage()
                .getElement(elementName);
        element
                .shouldBe(Condition.exist, Duration.ofSeconds(60))
                .uploadFromClasspath(fileName);
        LOGGER.info("в элемент '{}' загружен файл '{}'", elementName, fileName);
    }

    @Когда("выбрать в списке {string} значение {string}")
    public void selectFromDropdown(String field, String value) {
        value = replaceVars(value, getStorage());
        SelenideElement fieldElement = pageManager
                .getCurrentPage()
                .getElement(field);
        fieldElement
                .shouldBe(Condition.exist, Duration.ofSeconds(60))
                .selectOptionContainingText(value);
        LOGGER.info("в списке '{}' выбрано значение '{}'", field, value);
    }
}
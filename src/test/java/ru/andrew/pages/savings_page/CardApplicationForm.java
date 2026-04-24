package ru.andrew.pages.savings_page;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.*;

public class CardApplicationForm {
    private final SelenideElement surnameField = $x("//label[normalize-space()='Фамилия']/following-sibling::input");
    private final SelenideElement nameField = $x("//label[normalize-space()='Имя']/following-sibling::input");
    private final SelenideElement patronymicsField = $x("//label[normalize-space()='Отчество']/following-sibling::input");
    private final SelenideElement maleRadioButton = $("input[type='radio'][automation-id='Sex'][title='Мужской']");
    private final SelenideElement dateOfBirthButton = $x("//label[normalize-space()='Дата рождения']/following-sibling::input");
    private final SelenideElement yearButton = $("a[automation-id='sng-primitive-year-month-pagination__year-button']");
    private final SelenideElement year2006Item = $x("//div[@automation-id='sng-primitive-year-picker__cell']/div[normalize-space()='2006']");
    private final SelenideElement nextMonthButton = $x("//span[contains(@class, 'calendar-title')]/following-sibling::sng-icon");
    private final SelenideElement monthSpan = $(".calendar-title");
    private final SelenideElement number10thButton = $x("//div[@automation-id='sng-primitive-calendar__item'][normalize-space()='10'][not(contains(@class, 'item_unavailable'))]");
    private final SelenideElement citizenshipField = $x("//label[normalize-space()='Гражданство']/following-sibling::textarea");
    private final SelenideElement citizenshipRFoption = $x("//ul[@aria-label='Список опций']/sng-select-option[normalize-space()='РФ']");
    private final SelenideElement acceptRequirementsCheckbox = $x("//span[normalize-space()='Я соглашаюсь с условиями рассмотрения заявки.']/preceding::span[contains(@class, 'psb-checkbox__box')]");
    private final SelenideElement phoneNumberField = $x("//input[@automation-id='Phone']");

    public CardApplicationForm fillInForm() {
        surnameField.sendKeys("Косолапов");
        nameField.sendKeys("Андрей");
        patronymicsField.sendKeys("Павлович");
        maleRadioButton.click();
        dateOfBirthButton.click();
        yearButton.click();
        year2006Item.click();
        while (!monthSpan.getOwnText().strip().equals("Ноябрь")) {
            nextMonthButton.click();
        }
        number10thButton.click();
        citizenshipField.click();
        citizenshipRFoption.click();
        phoneNumberField.sendKeys("+79999999999");
        acceptRequirementsCheckbox.click();
        return this;
    }

    public CardApplicationForm screenshotForm() {
        surnameField.scrollTo();
        screenshot("filled-form");
        return this;
    }
}

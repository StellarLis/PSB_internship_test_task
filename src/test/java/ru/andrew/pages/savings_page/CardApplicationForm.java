package ru.andrew.pages.savings_page;

import com.codeborne.selenide.SelenideElement;
import lombok.Builder;
import lombok.Getter;

import java.time.Month;

import static com.codeborne.selenide.Selenide.*;

public class CardApplicationForm {
    public enum Sex {
        MALE,
        FEMALE
    }

    public enum Citizenship {
        RF,
        NON_RF
    }

    @Getter
    @Builder
    public static class FormData {
        private String surname;
        private String name;
        private String patronymics;
        private Sex sex;
        private int year;
        private Month month;
        private int numberOfBirth;
        private Citizenship citizenship;
        private String phoneNumber;
    }

    private final SelenideElement surnameField = $x("//label[normalize-space()='Фамилия']/following-sibling::input");
    private final SelenideElement nameField = $x("//label[normalize-space()='Имя']/following-sibling::input");
    private final SelenideElement patronymicsField = $x("//label[normalize-space()='Отчество']/following-sibling::input");
    private final SelenideElement maleRadioButton = $("input[type='radio'][automation-id='Sex'][title='Мужской']");
    private final SelenideElement femaleRadioButton = $("input[type='radio'][automation-id='Sex'][title='Женский']");
    private final SelenideElement dateOfBirthButton = $x("//label[normalize-space()='Дата рождения']/following-sibling::input");
    private final SelenideElement yearButton = $("a[automation-id='sng-primitive-year-month-pagination__year-button']");
    private final SelenideElement nextMonthButton = $x("//span[contains(@class, 'calendar-title')]/following-sibling::sng-icon");
    private final SelenideElement previousMonthButton = $x("//span[contains(@class, 'calendar-title')]/preceding-sibling::sng-icon");
    private final SelenideElement monthSpan = $(".calendar-title");
    private final SelenideElement citizenshipField = $x("//label[normalize-space()='Гражданство']/following-sibling::textarea");
    private final SelenideElement citizenshipRFoption = $x("//ul[@aria-label='Список опций']/sng-select-option[normalize-space()='РФ']");
    private final SelenideElement citizenshipNON_RFoption = $x("//ul[@aria-label='Список опций']/sng-select-option[contains(normalize-space(),'Не РФ')]");
    private final SelenideElement acceptRequirementsCheckbox = $x("//span[normalize-space()='Я соглашаюсь с условиями рассмотрения заявки.']/preceding::span[contains(@class, 'psb-checkbox__box')]");
    private final SelenideElement phoneNumberField = $x("//input[@automation-id='Phone']");

    public CardApplicationForm fillInForm(
            FormData formData
    ) {
        surnameField.scrollTo();
        surnameField.sendKeys(formData.getSurname());
        nameField.sendKeys(formData.getName());
        patronymicsField.sendKeys(formData.getPatronymics());
        if (formData.getSex() == Sex.MALE) {
            maleRadioButton.click();
        } else {
            femaleRadioButton.click();
        }
        dateOfBirthButton.click();
        yearButton.click();
        $x(
                "//div[@automation-id='sng-primitive-year-picker__cell']/div[normalize-space()='%s']"
                .formatted(String.valueOf(formData.getYear()))
        ).click();
        Month currentMonth = parseRussianMonth(monthSpan.getOwnText().strip());
        if (formData.getMonth().getValue() < currentMonth.getValue()) {
            while (parseRussianMonth(monthSpan.getOwnText().strip()) != formData.getMonth()) {
                previousMonthButton.click();
            }
        } else if (formData.getMonth().getValue() > currentMonth.getValue()) {
            while (parseRussianMonth(monthSpan.getOwnText().strip()) != formData.getMonth()) {
                nextMonthButton.click();
            }
        }
        $x(
                "//div[@automation-id='sng-primitive-calendar__item'][normalize-space()='%s'][not(contains(@class, 'item_unavailable'))]"
                .formatted(String.valueOf(formData.getNumberOfBirth()))
        ).click();
        citizenshipField.click();
        if (formData.getCitizenship() == Citizenship.RF) {
            citizenshipRFoption.click();
        } else {
            citizenshipNON_RFoption.click();
        }
        phoneNumberField.sendKeys(formData.getPhoneNumber());
        acceptRequirementsCheckbox.click();
        return this;
    }

    public CardApplicationForm screenshotForm() {
        surnameField.scrollTo();
        screenshot("filled-form");
        return this;
    }

    private Month parseRussianMonth(String monthStr) {
        return switch (monthStr) {
            case "Январь" -> Month.JANUARY;
            case "Февраль" -> Month.FEBRUARY;
            case "Март" -> Month.MARCH;
            case "Апрель" -> Month.APRIL;
            case "Май" -> Month.MAY;
            case "Июнь" -> Month.JUNE;
            case "Июль" -> Month.JULY;
            case "Август" -> Month.AUGUST;
            case "Сентябрь" -> Month.SEPTEMBER;
            case "Октябрь" -> Month.OCTOBER;
            case "Ноябрь" -> Month.NOVEMBER;
            case "Декабрь" -> Month.DECEMBER;
            default -> throw new IllegalArgumentException("Неправильное наименование месяца");
        };
    }
}

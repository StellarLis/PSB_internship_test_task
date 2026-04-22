package ru.andrew.pages.savings_page;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.*;

public class CardApplicationForm {
    private final SelenideElement surnameField = $x("/html/body/rtl-root/rtl-dynamic-product-page/div/rtl-page-block-host[9]/rtl-dynamic-register-form/section/div/rtl-order-registration-master/rui-preloader/rtl-registration-step/rui-preloader/rtl-registration-step-form/div/div[2]/rui-preloader/form/formly-form/formly-field[2]/formly-group/formly-field/formly-group/formly-field/formly-group/formly-field[1]/rtl-formly-type-live-dadata-text/sng-select/sng-field/div[1]/input");
    private final SelenideElement nameField = $x("/html/body/rtl-root/rtl-dynamic-product-page/div/rtl-page-block-host[9]/rtl-dynamic-register-form/section/div/rtl-order-registration-master/rui-preloader/rtl-registration-step/rui-preloader/rtl-registration-step-form/div/div[2]/rui-preloader/form/formly-form/formly-field[2]/formly-group/formly-field/formly-group/formly-field/formly-group/formly-field[2]/rtl-formly-type-live-dadata-text/sng-select/sng-field/div[1]/input");
    private final SelenideElement patronymicsField = $x("/html/body/rtl-root/rtl-dynamic-product-page/div/rtl-page-block-host[9]/rtl-dynamic-register-form/section/div/rtl-order-registration-master/rui-preloader/rtl-registration-step/rui-preloader/rtl-registration-step-form/div/div[2]/rui-preloader/form/formly-form/formly-field[2]/formly-group/formly-field/formly-group/formly-field/formly-group/formly-field[3]/rtl-formly-type-live-dadata-text/sng-select/sng-field/div[1]/input");
    private final SelenideElement maleRadioButton = $x("/html/body/rtl-root/rtl-dynamic-product-page/div/rtl-page-block-host[9]/rtl-dynamic-register-form/section/div/rtl-order-registration-master/rui-preloader/rtl-registration-step/rui-preloader/rtl-registration-step-form/div/div[2]/rui-preloader/form/formly-form/formly-field[3]/formly-group/formly-field/formly-group/formly-field/formly-group/formly-field[1]/rtl-formly-field-radio/div[2]/div[1]/sng-control/div[1]/input");
    private final SelenideElement dateOfBirthButton = $x("/html/body/rtl-root/rtl-dynamic-product-page/div/rtl-page-block-host[9]/rtl-dynamic-register-form/section/div/rtl-order-registration-master/rui-preloader/rtl-registration-step/rui-preloader/rtl-registration-step-form/div/div[2]/rui-preloader/form/formly-form/formly-field[3]/formly-group/formly-field/formly-group/formly-field/formly-group/formly-field[2]/rtl-formly-field-datepicker/sng-datepicker/sng-field/div[1]/input");
    private final SelenideElement yearButton = $x("/html/body/rtl-root/rtl-dynamic-product-page/div/rtl-page-block-host[9]/rtl-dynamic-register-form/section/div/rtl-order-registration-master/rui-preloader/rtl-registration-step/rui-preloader/rtl-registration-step-form/div/div[2]/rui-preloader/form/formly-form/formly-field[3]/formly-group/formly-field/formly-group/formly-field/formly-group/formly-field[2]/rtl-formly-field-datepicker/sng-datepicker/sng-field/div[1]/div/sng-calendar/sng-primitive-year-month-pagination/sng-primitive-spin-button/span/a");
    private final SelenideElement year2006Item = $x("/html/body/rtl-root/rtl-dynamic-product-page/div/rtl-page-block-host[9]/rtl-dynamic-register-form/section/div/rtl-order-registration-master/rui-preloader/rtl-registration-step/rui-preloader/rtl-registration-step-form/div/div[2]/rui-preloader/form/formly-form/formly-field[3]/formly-group/formly-field/formly-group/formly-field/formly-group/formly-field[2]/rtl-formly-field-datepicker/sng-datepicker/sng-field/div[1]/div/sng-calendar/div/sng-primitive-year-picker/div[1]/div[4]/div");
    private final SelenideElement nextMonthButton = $x("/html/body/rtl-root/rtl-dynamic-product-page/div/rtl-page-block-host[9]/rtl-dynamic-register-form/section/div/rtl-order-registration-master/rui-preloader/rtl-registration-step/rui-preloader/rtl-registration-step-form/div/div[2]/rui-preloader/form/formly-form/formly-field[3]/formly-group/formly-field/formly-group/formly-field/formly-group/formly-field[2]/rtl-formly-field-datepicker/sng-datepicker/sng-field/div[1]/div/sng-calendar/sng-primitive-year-month-pagination/sng-primitive-spin-button/sng-icon[2]");
    private final SelenideElement monthSpan = $x("/html/body/rtl-root/rtl-dynamic-product-page/div/rtl-page-block-host[9]/rtl-dynamic-register-form/section/div/rtl-order-registration-master/rui-preloader/rtl-registration-step/rui-preloader/rtl-registration-step-form/div/div[2]/rui-preloader/form/formly-form/formly-field[3]/formly-group/formly-field/formly-group/formly-field/formly-group/formly-field[2]/rtl-formly-field-datepicker/sng-datepicker/sng-field/div[1]/div/sng-calendar/sng-primitive-year-month-pagination/sng-primitive-spin-button/span");
    private final SelenideElement number10thButton = $x("/html/body/rtl-root/rtl-dynamic-product-page/div/rtl-page-block-host[9]/rtl-dynamic-register-form/section/div/rtl-order-registration-master/rui-preloader/rtl-registration-step/rui-preloader/rtl-registration-step-form/div/div[2]/rui-preloader/form/formly-form/formly-field[3]/formly-group/formly-field/formly-group/formly-field/formly-group/formly-field[2]/rtl-formly-field-datepicker/sng-datepicker/sng-field/div[1]/div/sng-calendar/sng-primitive-calendar/div[2]/div[2]/div[5]/div");
    private final SelenideElement citizenshipField = $x("/html/body/rtl-root/rtl-dynamic-product-page/div/rtl-page-block-host[9]/rtl-dynamic-register-form/section/div/rtl-order-registration-master/rui-preloader/rtl-registration-step/rui-preloader/rtl-registration-step-form/div/div[2]/rui-preloader/form/formly-form/formly-field[4]/formly-group/formly-field/formly-group/formly-field/formly-group/formly-field[2]/rtl-formly-field-select/sng-select/sng-field/div[1]");
    private final SelenideElement citizenshipRFoption = $("ul[aria-label='Список опций'] sng-select-option:nth-child(1)");
    private final SelenideElement acceptRequirementsCheckbox = $x("/html/body/rtl-root/rtl-dynamic-product-page/div/rtl-page-block-host[9]/rtl-dynamic-register-form/section/div/rtl-order-registration-master/rui-preloader/rtl-registration-step/rui-preloader/rtl-registration-step-form/div/div[2]/rui-preloader/form/formly-form/formly-field[5]/formly-group/formly-field[1]/rtl-formly-wrapper-validation-messages/div/rtl-all-agreements/psb-checkbox/label/span[1]");
    private final SelenideElement phoneNumberField = $("input[name='Phone']");

    public CardApplicationForm fillInForm() {
        surnameField.sendKeys("Косолапов");
        nameField.sendKeys("Андрей");
        patronymicsField.sendKeys("Павлович");
        maleRadioButton.click();
        dateOfBirthButton.click();
        yearButton.click();
        year2006Item.click();
        while (!monthSpan.getOwnText().equals(" Ноябрь ")) {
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

package ru.andrew.pages.main_page;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.*;

public class SavingsMenu {
    private final SelenideElement accentOnProcent = $x("//a[contains(normalize-space(), 'Акцент на процент')]");

    public SavingsMenu clickOnAccentOnProcent() {
        accentOnProcent.click();
        return this;
    }
}

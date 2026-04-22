package ru.andrew.pages.main_page;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.*;

public class SavingsMenu {
    private final SelenideElement accentOnProcent = $("a[href='/store/products/akcent-procent-schet?LG=128&utm_source=newSitePSB_ib_nz&utm_medium=ProductCatalog&utm_campaign=akcent-procent-schet_NZ']");

    public SavingsMenu clickOnAccentOnProcent() {
        accentOnProcent.click();
        return this;
    }
}

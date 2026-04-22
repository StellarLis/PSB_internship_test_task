package ru.andrew.pages.savings_page;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import static org.assertj.core.api.Assertions.*;

import static com.codeborne.selenide.Selenide.*;

public class ProcentsTable {
    private final SelenideElement forPurchasesRate_moreThan100k = $("tbody tr:nth-child(2) td:nth-child(5)");

    public String getPurchaseRateForMoreThan100kText() {
        return forPurchasesRate_moreThan100k.getText();
    }
}

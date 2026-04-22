package ru.andrew.pages.savings_page;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.*;

public class SavingsPage {
    private final SelenideElement procentsSection = $("section.deposit-block__header");
    private final SelenideElement cardApplicationHeader = $(".registration-step-form__header");
    private final ProcentsTable procentsTable = new ProcentsTable();
    private final CardApplicationForm cardApplicationForm = new CardApplicationForm();

    public SavingsPage scrollToProcentsSection() {
        procentsSection.scrollTo();
        return this;
    }

    public SavingsPage scrollToCardAppicationHeader() {
        cardApplicationHeader.scrollTo();
        return this;
    }

    public ProcentsTable getProcentsTable() {
        return this.procentsTable;
    }

    public CardApplicationForm getCardApplicationForm() {
        return this.cardApplicationForm;
    }
}

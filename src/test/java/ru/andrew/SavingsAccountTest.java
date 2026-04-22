package ru.andrew;

import static org.assertj.core.api.Assertions.*;
import org.junit.jupiter.api.Test;
import ru.andrew.pages.main_page.MainPage;
import ru.andrew.pages.savings_page.CardApplicationForm;
import ru.andrew.pages.savings_page.ProcentsTable;
import ru.andrew.pages.savings_page.SavingsPage;

public class SavingsAccountTest {

    @Test
    void interestRateShouldBeCorrect_fillInFormAndScreenshot() {
        MainPage mainPage = new MainPage();
        mainPage
                .openPage()
                .savingsButtonClick()
                .getSavingsMenu()
                .clickOnAccentOnProcent();
        SavingsPage savingsPage = new SavingsPage();
        ProcentsTable procentsTable = savingsPage
                .scrollToProcentsSection()
                .getProcentsTable();
        String purchaseRateForMoreThan100k = procentsTable
                .getPurchaseRateForMoreThan100kText();
        assertThat(purchaseRateForMoreThan100k)
                .isEqualTo("+5,5%");

        CardApplicationForm cardApplicationForm = savingsPage
                .scrollToCardAppicationHeader()
                .getCardApplicationForm();
        cardApplicationForm
                .fillInForm()
                .screenshotForm();
    }
}

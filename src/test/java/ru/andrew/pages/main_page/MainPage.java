package ru.andrew.pages.main_page;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.*;

public class MainPage {
    private final SelenideElement savingsButton = $x("//span[normalize-space()='Накопительные счета']/ancestor::li"); // Накопительные счета
    public final SavingsMenu savingsMenu = new SavingsMenu();

    public MainPage openPage() {
        open("https://ib.psbank.ru/");
        return this;
    }

    public MainPage savingsButtonClick() {
        savingsButton.click();
        return this;
    }

    public SavingsMenu getSavingsMenu() {
        return this.savingsMenu;
    }
}

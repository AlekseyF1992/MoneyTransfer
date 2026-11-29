package ru.netology.web.page;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import ru.netology.web.data.DataHelper;

import java.time.Duration;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;

public class DashBoardPage {
    private final ElementsCollection cards = $$(".list__item div");
    private final String balanceStart = "баланс: ";
    private final String balanceFinish = " р.";
    private final SelenideElement header = $("[data-test-id=dashboard]");

    public DashBoardPage() {
        header.should(Condition.visible).should(Condition.text("Личный кабинет"));
    }

    public int getCardBalance(DataHelper.CardInfo cardInfo) {
        String text = getCard(cardInfo).text();
        return extractBalance(text);
    }

    public TransferPage selectCard(DataHelper.CardInfo cardInfo) {
        getCard(cardInfo).$("button").click();
        return new TransferPage();
    }

    public DashBoardPage shouldHaveBalance(DataHelper.CardInfo cardInfo, int expectedBalance) {
        getCard(cardInfo).shouldHave(
                Condition.text(balanceStart + expectedBalance + balanceFinish),
                Duration.ofSeconds(10));
        return this;
    }

    private SelenideElement getCard(DataHelper.CardInfo cardInfo) {
        return cards.find(Condition.attribute("data-test-id", cardInfo.getTestId()));
    }

    private int extractBalance(String text) {
        var start = text.indexOf(balanceStart);
        var finish = text.indexOf(balanceFinish);
        var value = text.substring(start + balanceStart.length(), finish);
        return Integer.parseInt(value);
    }
}
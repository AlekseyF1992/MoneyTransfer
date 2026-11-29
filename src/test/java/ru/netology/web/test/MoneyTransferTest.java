package ru.netology.web.test;

import com.codeborne.selenide.Selenide;
import org.junit.jupiter.api.Test;
import ru.netology.web.data.DataHelper;
import ru.netology.web.page.LoginPage;

class MoneyTransferTest {

    @Test
    void shouldTransferMoneyBetweenOwnCards() {
        var info = DataHelper.getAuthInfo();
        var verificationCode = DataHelper.getVerificationCodeFor(info);
        var firstCardInfo = DataHelper.getFirstCardInfo();
        var secondCardInfo = DataHelper.getSecondCardInfo();
        var amount = DataHelper.getAmount();
        int amountValue = Integer.parseInt(amount);

        var loginPage = Selenide.open("http://localhost:9999", LoginPage.class);
        var verificationPage = loginPage.validLogin(info);
        var dashBoardPage = verificationPage.validVerification(verificationCode);

        int firstBalanceBefore = dashBoardPage.getCardBalance(firstCardInfo);
        int secondBalanceBefore = dashBoardPage.getCardBalance(secondCardInfo);

        var transferPage = dashBoardPage.selectCard(secondCardInfo);
        var dashBoardPageAfter = transferPage.transfer(firstCardInfo, amount);

        dashBoardPageAfter
                .shouldHaveBalance(firstCardInfo, firstBalanceBefore - amountValue)
                .shouldHaveBalance(secondCardInfo, secondBalanceBefore + amountValue);
    }
}
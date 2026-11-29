package ru.netology.web.page;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import ru.netology.web.data.DataHelper;

import static com.codeborne.selenide.Selenide.$;

public class VerificationPage {
    private final SelenideElement codeField = $("[data-test-id=code] input");
    private final SelenideElement continueButton = $("button");

    public VerificationPage() {
        codeField.should(Condition.visible);
    }

    public DashBoardPage validVerification(DataHelper.VerificationCode code) {
        codeField.setValue(code.getCode());
        continueButton.click();
        return new DashBoardPage();
    }
}
package tests;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Feature;
import io.qameta.allure.Link;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.*;
import steps.StepsIssuesTests;

import static com.codeborne.selenide.Configuration.baseUrl;
import static com.codeborne.selenide.Selectors.withText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;
import static io.qameta.allure.Allure.step;


public class IssuesTest extends TestBase {

    private static final int ISSUE = 2;

    @Test
    void issuesSearchTestListener() {
        SelenideLogger.addListener("allure", new AllureSelenide());

        open(baseUrl);
        $("#issues-tab").click();
        $(withText("#2")).should(Condition.exist);
    }

    @Test
    void issuesSearchTestLambdaStep() {
        SelenideLogger.addListener("allure", new AllureSelenide());

        step("Открываем страницу репозитория" + baseUrl, () -> {
            open(baseUrl);
        });
        step("Открываем таб Issues", () -> {
            $("#issues-tab").click();
        });
        step("Проверяем наличие Issue с номером " + ISSUE, () -> {
            $(withText("#" + ISSUE)).should(Condition.exist);
        });
    }

    @Test
    void issuesSearchTestAnnotationStep() {
        SelenideLogger.addListener("allure", new AllureSelenide());
        StepsIssuesTests steps = new StepsIssuesTests();

        steps.openMainPage();
        steps.openIssuesTab();
        steps.shouldSeeIssueWithNumber(ISSUE);
    }

    @Test
    @Feature("Issue в репозитории")
    @Severity(SeverityLevel.BLOCKER)
    @Link(value = "Testing", url = "https://github.com/qa-guru/qa_guru_14_10")
    @DisplayName("Проверка наличия issue")
    void issuesSearchTestStaticLables() {
        SelenideLogger.addListener("allure", new AllureSelenide());

        open(baseUrl);
        $("#issues-tab").click();
        $(withText("#2")).should(Condition.exist);
    }
}

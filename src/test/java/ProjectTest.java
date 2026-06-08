import io.qameta.allure.*;
import io.qameta.allure.Description;
import org.testng.annotations.Test;
import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;

public class ProjectTest extends BaseTest{
    @Test(description = "Проверка добавления товара в корзину",
            testName = "Проверка добавления товара в корзину")
    @Description("Проверка создания проекта")
    @Severity(SeverityLevel.CRITICAL)
    @TmsLink("QITM")
    @Issue("QITM")
    @Owner("Julia Shem")
    public void checkCreateProject() {
        open("/login");
        $("[name=email]").setValue("juliashem@gmail.com");
        $("[name=password]").setValue("eUNsQUF4H7.usNW");
        $(byText("Sign in")).click();
        $(byText("Create new project")).click();
        sleep(2000);
        String projectName = "Test1";
        $("#project-name").setValue(projectName);
        $("#project-code").setValue(projectName);
        $(byText("Create project")).click();
        $(byText(projectName)).shouldBe(visible);//проверяем что создан

        $(byText("Projects")).click();
        deleteProject(projectName);
        $(byText(projectName)).shouldNot(exist);//проверяем что удален
    }
    public void deleteProject(String projectName){
        $(byText(projectName))
                .ancestor("tr")
                .find("button[aria-label='Open action menu']")
                .click();
        $("[data-testid=remove]").click();
        sleep(2000);
        $x("//span[text()='Delete project']").click();
    }
}
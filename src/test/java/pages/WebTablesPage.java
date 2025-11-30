package pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

public class WebTablesPage {

    private final SelenideElement addButton = $("#addNewRecordButton");
    private final SelenideElement firstNameInput = $("#firstName");
    private final SelenideElement lastNameInput = $("#lastName");
    private final SelenideElement emailInput = $("#userEmail");
    private final SelenideElement ageInput = $("#age");
    private final SelenideElement salaryInput = $("#salary");
    private final SelenideElement departmentInput = $("#department");

    private final SelenideElement submitButton = $("#submit");
    private final ElementsCollection tableRows = $$("div.rt-tbody div.rt-tr-group");

    private final SelenideElement editNewRecordButton = $("#edit-record-4");

    public WebTablesPage openPage() {
        open("https://demoqa.com/webtables");
        return this;
    }

    public WebTablesPage clickAddButton() {
        addButton.click();
        return this;
    }

    public WebTablesPage fillForm(String firstName, String lastName,
                                  String email, String age,
                                  String salary, String department) {

        firstNameInput.setValue(firstName);
        lastNameInput.setValue(lastName);
        emailInput.setValue(email);
        ageInput.setValue(age);
        salaryInput.setValue(salary);
        departmentInput.setValue(department);

        return this;
    }

    public WebTablesPage submitForm() {
        submitButton.click();
        return this;
    }

    public WebTablesPage assertRowContainsEmail(String email) {
        tableRows.findBy(text(email)).shouldBe(visible);
        return this;
    }

    public WebTablesPage clickEditNewRecord() {
        editNewRecordButton.click();
        return this;
    }

    public WebTablesPage clearAndSetDepartment(String newDep) {
        departmentInput.clear();
        departmentInput.setValue(newDep);
        return this;
    }

    public WebTablesPage assertRowContainsDepartment(String dep) {
        tableRows.findBy(text(dep)).shouldBe(visible);
        return this;
    }
}

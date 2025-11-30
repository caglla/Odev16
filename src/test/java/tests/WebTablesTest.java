package tests;

import org.junit.jupiter.api.Test;
import pages.WebTablesPage;

public class WebTablesTest extends BaseTest {

    @Test
    void addAndEditRecordTest() {

        String email = "testcagla@example.com";
        String department = "QA";
        String newDepartment = "Automation";

        WebTablesPage webTablesPage = new WebTablesPage();

        webTablesPage
                .openPage()
                .clickAddButton()
                .fillForm("Cagla", "Logog", email,
                        "30", "5000", department)
                .submitForm()
                .assertRowContainsEmail(email)

                .clickEditNewRecord()
                .clearAndSetDepartment(newDepartment)
                .submitForm()
                .assertRowContainsDepartment(newDepartment);
    }
}

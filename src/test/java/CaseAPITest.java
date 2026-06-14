import adapters.CaseAdapter;
import adapters.ProjectAdapter;
import models.CaseRq;
import models.CaseRs;
import models.ProjectRq;
import models.ProjectRs;
import org.testng.annotations.Test;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class CaseAPITest {

        ProjectRq projectRq = ProjectRq.builder()
                .title("ProjectToCase")
                .code("CASE1")
                .description("test")
                .group("test")
                .access("all")
                .build();

        CaseRq caseRq = CaseRq.builder()
                .title("testCase123")
                .description("test")
                .preconditions("test")
                .postconditions("test")
                .stepsType("classic")
                .severity(1)
                .priority(2)
                .build();

        @Test
        public void checkCreateCase() {
        //создаем проект для кейса
                ProjectRs projectRs = ProjectAdapter.createProject(projectRq);

                assertTrue(projectRs.status);
                assertEquals(projectRs.result.code, projectRq.getCode());
        //создаем кейс на созданом проекте
                CaseRs caseRs = CaseAdapter.createCase(projectRq.getCode(), caseRq);

                assertTrue(caseRs.status);
                assertTrue(caseRs.result.id > 0);
        //удаляем проект
                ProjectAdapter.deleteProject(projectRq.getCode());
        }
}
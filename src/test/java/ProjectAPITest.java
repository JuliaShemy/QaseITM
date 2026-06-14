import adapters.ProjectAdapter;
import com.google.gson.Gson;
import models.ProjectRq;
import models.ProjectRs;
import org.testng.annotations.Test;
import static adapters.ProjectAdapter.createProject;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class ProjectAPITest {
    Gson gson = new Gson();
    ProjectRq rq = ProjectRq.builder()
            .title("ITM3")
            .code("ITMS8")
            .description("test")
            .group("test")
            .access("all")
            .build();

    @Test
    public void checkCreateProject() {

        ProjectRs rs = createProject(rq);

        assertTrue(rs.status);
        assertEquals(rs.result.code, rq.getCode());

        rs = ProjectAdapter.getProject(rq.getCode());
        assertTrue(rs.status);
        assertEquals(rs.result.code, rq.getCode());
        assertEquals(rs.result.title, rq.getTitle());

        ProjectAdapter.deleteProject(rq.getCode());
    }
}
package devflow;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.nio.file.*;
import static org.junit.jupiter.api.Assertions.*;
class MainTest {
    @TempDir Path dir;
    @Test void reportsMissingAndPresentFiles() throws Exception {
        Files.writeString(dir.resolve("README.md"), "hello");
        var checks=Main.inspect(dir);
        assertEquals(1, checks.stream().filter(Main.Check::passed).count());
        assertTrue(Main.report(checks).contains("1/6"));
    }
    @Test void rejectsMissingDirectory() {
        assertThrows(java.io.IOException.class, () -> Main.inspect(dir.resolve("missing")));
    }
}

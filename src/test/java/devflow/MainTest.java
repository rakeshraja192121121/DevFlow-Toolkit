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
    @Test void thresholdUsesExactRatio() {
        var checks = java.util.List.of(new Main.Check("a", true), new Main.Check("b", false), new Main.Check("c", false));
        assertTrue(Main.meetsThreshold(checks, 33));
        assertFalse(Main.meetsThreshold(checks, 34));
        assertTrue(Main.meetsThreshold(checks, 0));
        assertFalse(Main.meetsThreshold(checks, 100));
        assertThrows(IllegalArgumentException.class, () -> Main.meetsThreshold(checks, -1));
        assertThrows(IllegalArgumentException.class, () -> Main.meetsThreshold(checks, 101));
        assertFalse(Main.meetsThreshold(java.util.List.of(), 0));
    }
    @Test void rejectsMissingDirectory() {
        assertThrows(java.io.IOException.class, () -> Main.inspect(dir.resolve("missing")));
    }
}

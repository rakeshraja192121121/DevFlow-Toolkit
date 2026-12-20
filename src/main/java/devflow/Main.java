package devflow;

import java.nio.file.*;
import java.io.IOException;
import java.util.concurrent.Callable;
import picocli.CommandLine;
import picocli.CommandLine.*;

@Command(name="devflow", mixinStandardHelpOptions=true, version="0.1.0", description="Inspect project conventions and generate a Markdown report.")
public class Main implements Callable<Integer> {
    @Parameters(index="0", description="Project directory") Path directory;
    @Option(names={"-o", "--output"}, description="Report path (default: devflow-report.md)") Path output=Path.of("devflow-report.md");
    public record Check(String name, boolean passed) {}
    public static java.util.List<Check> inspect(Path root) throws IOException {
        if (!Files.isDirectory(root)) throw new IOException("Not a directory: " + root);
        return java.util.List.of(
            new Check("README", Files.isRegularFile(root.resolve("README.md"))),
            new Check("License", Files.isRegularFile(root.resolve("LICENSE"))),
            new Check("Git ignore", Files.isRegularFile(root.resolve(".gitignore"))),
            new Check("CI workflow", Files.isDirectory(root.resolve(".github/workflows")) || Files.isRegularFile(root.resolve(".gitlab-ci.yml"))),
            new Check("Build manifest", Files.isRegularFile(root.resolve("pom.xml")) || Files.isRegularFile(root.resolve("build.gradle")) || Files.isRegularFile(root.resolve("build.gradle.kts"))),
            new Check("Tests directory", Files.isDirectory(root.resolve("src/test")))
        );
    }
    public static String report(java.util.List<Check> checks) {
        long passed=checks.stream().filter(Check::passed).count();
        StringBuilder b=new StringBuilder("# DevFlow project report\n\n");
        b.append("Convention score: ").append(passed).append('/').append(checks.size()).append("\n\n");
        for (Check c: checks) b.append("- [").append(c.passed()?"x":" ").append("] ").append(c.name()).append('\n');
        return b.append("\nPresence checks only; this is not a code quality assessment.\n").toString();
    }
    @Option(names="--min-score", description="Minimum convention score in percent (0-100)") Integer minScore;
    public static boolean meetsThreshold(java.util.List<Check> checks, int minimum) {
        if (minimum < 0 || minimum > 100) throw new IllegalArgumentException("Minimum score must be 0-100");
        long passed = checks.stream().filter(Check::passed).count();
        return !checks.isEmpty() && passed * 100 >= (long) minimum * checks.size();
    }
    public Integer call() {
        try {
            if (minScore != null && (minScore < 0 || minScore > 100)) { System.err.println("Minimum score must be 0-100"); return 2; }
            var checks = inspect(directory);
            Files.writeString(output, report(checks), StandardOpenOption.CREATE_NEW);
            System.out.println("Report written: " + output);
            if (minScore != null && !meetsThreshold(checks, minScore)) { System.err.println("Convention score below threshold"); return 1; }
            return 0;
        }
        catch (IOException e) { System.err.println(e.getMessage()); return 1; }
    }
    public static void main(String[] args) { System.exit(new CommandLine(new Main()).execute(args)); }
}

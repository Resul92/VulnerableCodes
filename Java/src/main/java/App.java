import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.HtmlUtils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Set;

@SpringBootApplication
@RestController
public class App {

    private static final Set<String> ALLOWED_COMMANDS = Set.of("ls", "pwd", "whoami");

    public static void main(String[] args) {
        SpringApplication.run(App.class, args);
    }

    @GetMapping("/user")
    public String getUser(@RequestParam String id) {
        if (!id.matches("\\d+")) {
            return "Invalid user ID";
        }

        String query = "SELECT * FROM users WHERE id = ?";
        // Execute query with PreparedStatement and bound parameter

        return "User data";
    }

    @GetMapping("/greet")
    public String greet(@RequestParam String name) {
        return "<h1>Hello, " + HtmlUtils.htmlEscape(name) + "</h1>";
    }

    @GetMapping("/exec")
    public String execCommand(@RequestParam String cmd) {
        if (!ALLOWED_COMMANDS.contains(cmd)) {
            return "Invalid command";
        }

        try {
            Process process = new ProcessBuilder(cmd).start();
            process.waitFor();
            return "Executed command: " + HtmlUtils.htmlEscape(cmd);
        } catch (Exception e) {
            return "Error executing command.";
        }
    }

    public Connection connectToDatabase() {
        String password = System.getenv("DB_PASSWORD");
        if (password == null || password.isBlank()) {
            throw new IllegalStateException("DB_PASSWORD environment variable is required");
        }

        try {
            return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/test",
                "root",
                password
            );
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}

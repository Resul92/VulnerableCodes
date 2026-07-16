import groovy.sql.Sql
import spark.Spark

class App {
    private static final Set<String> ALLOWED_COMMANDS = ['dir', 'whoami', 'hostname'] as Set

    static void main(String[] args) {
        def dbPassword = System.getenv('DB_PASSWORD')
        if (!dbPassword) {
            throw new IllegalStateException('DB_PASSWORD environment variable is required')
        }

        Sql sql = Sql.newInstance(
            'jdbc:mysql://localhost:3306/test',
            'root',
            dbPassword,
            'com.mysql.cj.jdbc.Driver'
        )

        Spark.get('/user', { req, res ->
            String userId = req.queryParams('id')
            if (!userId?.isInteger()) {
                res.status(400)
                return 'Invalid user ID'
            }

            String query = 'SELECT * FROM users WHERE id = ?;'
            // Execute query with bound parameter

            return 'User data'
        })

        Spark.get('/greet', { req, res ->
            String name = req.queryParams('name') ?: ''
            String escapedName = name
                .replace('&', '&amp;')
                .replace('<', '&lt;')
                .replace('>', '&gt;')
                .replace('"', '&quot;')
                .replace("'", '&#39;')
            return "<h1>Hello, ${escapedName}</h1>"
        })

        Spark.get('/exec', { req, res ->
            String command = req.queryParams('cmd')
            if (!ALLOWED_COMMANDS.contains(command)) {
                res.status(400)
                return 'Invalid command'
            }

            def process = [command].execute()
            return process.text
        })

        Spark.init()
    }
}

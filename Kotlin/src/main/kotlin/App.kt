import io.ktor.application.*
import io.ktor.http.*
import io.ktor.response.*
import io.ktor.routing.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.features.*
import io.ktor.request.*
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.transactions.transaction

fun main() {
    embeddedServer(Netty, port = 8080) {
        install(StatusPages) {
            exception<Throwable> { cause ->
                call.respond(HttpStatusCode.InternalServerError, cause.localizedMessage)
            }
        }
        Database.connect("jdbc:h2:mem:test;DB_CLOSE_DELAY=-1;", driver = "org.h2.Driver")
        transaction {
            SchemaUtils.create(Users)
        }
        routing {
            get("/user") {
                val userId = call.request.queryParameters["id"]
                if (userId.isNullOrBlank() || !userId.all { it.isDigit() }) {
                    call.respond(HttpStatusCode.BadRequest, "Invalid user ID")
                    return@get
                }

                val query = "SELECT * FROM users WHERE id = ?"
                // Execute query with bound parameter

                call.respondText("User data")
            }

            get("/greet") {
                val name = call.request.queryParameters["name"] ?: ""
                val escapedName = TextUtils.htmlEncode(name)
                call.respondText("<h1>Hello, $escapedName</h1>", ContentType.Text.Html)
            }
        }
    }.start(wait = true)
}

object Users : Table() {
    val id = integer("id").autoIncrement()
    val name = varchar("name", 50)
}

private object TextUtils {
    fun htmlEncode(value: String): String = buildString {
        value.forEach { ch ->
            when (ch) {
                '&' -> append("&amp;")
                '<' -> append("&lt;")
                '>' -> append("&gt;")
                '"' -> append("&quot;")
                '\'' -> append("&#39;")
                else -> append(ch)
            }
        }
    }
}

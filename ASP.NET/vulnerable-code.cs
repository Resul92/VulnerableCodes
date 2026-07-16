using System;
using System.Data.SqlClient;
using System.Web.Mvc;

namespace VulnerableApp.Controllers
{
    public class HomeController : Controller
    {
        private readonly string connectionString;

        public HomeController()
        {
            connectionString = Environment.GetEnvironmentVariable("DB_CONNECTION_STRING")
                ?? throw new InvalidOperationException("DB_CONNECTION_STRING environment variable is required");
        }

        public ActionResult Index()
        {
            return View();
        }

        public ActionResult GetUser(string username)
        {
            if (string.IsNullOrWhiteSpace(username))
            {
                return new HttpStatusCodeResult(400, "Username is required");
            }

            using (SqlConnection connection = new SqlConnection(connectionString))
            {
                SqlCommand command = new SqlCommand(
                    "SELECT * FROM Users WHERE Username = @username",
                    connection
                );
                command.Parameters.AddWithValue("@username", username);
                connection.Open();
                SqlDataReader reader = command.ExecuteReader();
                while (reader.Read())
                {
                    ViewBag.Message = "User found: " + reader["Username"].ToString();
                }
            }
            return View();
        }
    }
}

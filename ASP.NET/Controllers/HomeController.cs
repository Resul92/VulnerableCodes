using Microsoft.AspNetCore.Mvc;
using System.Net;

namespace VulnerableAspNetApp.Controllers
{
    public class HomeController : Controller
    {
        public IActionResult Index(string id)
        {
            if (string.IsNullOrWhiteSpace(id) || !id.All(char.IsDigit))
            {
                return BadRequest("Invalid user ID");
            }

            string query = "SELECT * FROM Users WHERE Id = @id";
            // Execute query with SqlParameter("@id", id)

            return View();
        }

        public IActionResult Greet(string name)
        {
            return View("Greet", WebUtility.HtmlEncode(name));
        }
    }
}

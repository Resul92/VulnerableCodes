using Microsoft.AspNetCore.Mvc;
using System.Diagnostics;
using System.Net;

namespace VulnerableCSharpApp.Controllers
{
    public class HomeController : Controller
    {
        private static readonly HashSet<string> AllowedCommands = new(StringComparer.Ordinal)
        {
            "dir", "whoami", "hostname"
        };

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

        public IActionResult Exec(string command)
        {
            if (string.IsNullOrWhiteSpace(command) || !AllowedCommands.Contains(command))
            {
                return BadRequest("Invalid command");
            }

            var process = new Process
            {
                StartInfo = new ProcessStartInfo
                {
                    FileName = command,
                    RedirectStandardOutput = true,
                    UseShellExecute = false,
                    CreateNoWindow = true
                }
            };
            process.Start();
            return Content(process.StandardOutput.ReadToEnd());
        }
    }
}

using System;
using System.Data.SqlClient;
using System.Diagnostics;

class Program
{
    private static readonly HashSet<string> AllowedCommands = new(StringComparer.Ordinal)
    {
        "dir", "whoami", "hostname"
    };

    static void Main()
    {
        Console.Write("Enter username: ");
        string username = Console.ReadLine() ?? string.Empty;
        if (string.IsNullOrWhiteSpace(username))
        {
            Console.WriteLine("Username is required.");
            return;
        }

        string connectionString = Environment.GetEnvironmentVariable("DB_CONNECTION_STRING")
            ?? throw new InvalidOperationException("DB_CONNECTION_STRING environment variable is required");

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
                Console.WriteLine("User found: " + reader["Username"].ToString());
            }
        }

        Console.Write("Enter command to execute: ");
        string userCommand = Console.ReadLine() ?? string.Empty;
        if (!AllowedCommands.Contains(userCommand))
        {
            Console.WriteLine("Invalid command.");
            return;
        }

        var process = new Process
        {
            StartInfo = new ProcessStartInfo
            {
                FileName = userCommand,
                UseShellExecute = false,
                CreateNoWindow = true
            }
        };
        process.Start();
        process.WaitForExit();
    }
}

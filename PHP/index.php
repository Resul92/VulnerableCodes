<?php
require 'config.php';
require 'database.php';

$dbPath = __DIR__ . '/demo.db';
$db = new PDO('sqlite:' . $dbPath);
$db->setAttribute(PDO::ATTR_ERRMODE, PDO::ERRMODE_EXCEPTION);

error_reporting(E_ALL);
ini_set('display_errors', 0);

$allowedCommands = ['ls', 'pwd', 'whoami'];

if (isset($_GET['id'])) {
    $user_id = $_GET['id'];
    if (!ctype_digit($user_id)) {
        echo "Invalid user ID.";
        exit;
    }

    $stmt = $db->prepare('SELECT * FROM users WHERE id = :id');
    $stmt->execute(['id' => (int)$user_id]);
    $users = $stmt->fetchAll(PDO::FETCH_ASSOC);

    if ($users) {
        echo "User data: " . htmlspecialchars(json_encode($users), ENT_QUOTES, 'UTF-8');
    } else {
        echo "No users found.";
    }
}

if (isset($_GET['name'])) {
    $name = $_GET['name'];
    echo "<h1>Hello, " . htmlspecialchars($name, ENT_QUOTES, 'UTF-8') . "</h1>";
}

if (isset($_GET['command'])) {
    $command = $_GET['command'];
    if (!in_array($command, $allowedCommands, true)) {
        echo "Invalid command.";
        exit;
    }

    $output = shell_exec(escapeshellcmd($command));
    echo "<pre>Command Output: " . htmlspecialchars($output ?? '', ENT_QUOTES, 'UTF-8') . "</pre>";
}
?>

<!-- HTML Form for User Interaction -->
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>User Interaction</title>
</head>
<body>
    <h1>Check User Data</h1>
    <form method="GET" action="">
        <label for="id">User ID:</label>
        <input type="text" id="id" name="id" required>
        <button type="submit">Get User Data</button>
    </form>

    <h1>Say Hello</h1>
    <form method="GET" action="">
        <label for="name">Your Name:</label>
        <input type="text" id="name" name="name" required>
        <button type="submit">Greet Me</button>
    </form>

    <h1>Execute Command</h1>
    <form method="GET" action="">
        <label for="command">Command:</label>
        <input type="text" id="command" name="command" required>
        <button type="submit">Execute</button>
    </form>
</body>
</html>

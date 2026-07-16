from flask import Flask, request
from markupsafe import escape
import sqlite3
import subprocess

app = Flask(__name__)

ALLOWED_COMMANDS = frozenset({"ls", "pwd", "whoami"})

# Database setup (for demonstration purposes)
def init_db():
    conn = sqlite3.connect('demo.db')
    c = conn.cursor()
    c.execute('CREATE TABLE IF NOT EXISTS users (id INTEGER PRIMARY KEY, username TEXT, password TEXT)')
    c.execute("INSERT OR IGNORE INTO users (username, password) VALUES ('admin', 'password123')")
    c.execute("INSERT OR IGNORE INTO users (username, password) VALUES ('user', 'userpass')")
    conn.commit()
    conn.close()

@app.route('/')
def home():
    return '''
        <h1>Welcome to the Vulnerable App</h1>
        <form action="/sqli" method="GET">
            <label for="user_id">User ID:</label>
            <input type="text" name="user_id" required>
            <button type="submit">Get User Data</button>
        </form>
        <form action="/xss" method="GET">
            <label for="name">Your Name:</label>
            <input type="text" name="name" required>
            <button type="submit">Greet Me</button>
        </form>
        <form action="/command" method="GET">
            <label for="command">Command:</label>
            <input type="text" name="command" required>
            <button type="submit">Execute</button>
        </form>
    '''

@app.route('/sqli')
def sqli():
    user_id = request.args.get('user_id')
    if not user_id or not user_id.isdigit():
        return "Invalid user ID", 400

    conn = sqlite3.connect('demo.db')
    c = conn.cursor()
    c.execute("SELECT * FROM users WHERE id = ?", (int(user_id),))
    user = c.fetchall()
    conn.close()

    return f"User data: {user}"

@app.route('/xss')
def xss():
    name = request.args.get('name', '')
    return f"<h1>Hello, {escape(name)}</h1>"

@app.route('/command')
def command_injection():
    command = request.args.get('command', '')
    if command not in ALLOWED_COMMANDS:
        return "Invalid command", 400

    result = subprocess.run([command], capture_output=True, text=True, check=False)
    output = result.stdout or result.stderr
    return f"<pre>Command Output: {escape(output)}</pre>"

if __name__ == '__main__':
    init_db()
    app.run(debug=False, host='0.0.0.0', port=6789)

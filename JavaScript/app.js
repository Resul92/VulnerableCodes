const express = require('express');
const { spawn } = require('child_process');
const { connectToDatabase } = require('./database');

const app = express();
app.use(express.json());

const ALLOWED_COMMANDS = new Set(['ls', 'pwd', 'whoami']);

function escapeHtml(value) {
    return String(value)
        .replace(/&/g, '&amp;')
        .replace(/</g, '&lt;')
        .replace(/>/g, '&gt;')
        .replace(/"/g, '&quot;')
        .replace(/'/g, '&#39;');
}

app.get('/user', (req, res) => {
    const userId = req.query.id;
    if (!/^\d+$/.test(userId)) {
        return res.status(400).send('Invalid user ID');
    }

    const query = 'SELECT * FROM users WHERE id = ?;';
    // Execute query with bound parameter: query, [userId]

    res.send('User data');
});

app.get('/greet', (req, res) => {
    const name = req.query.name || '';
    res.send(`<h1>Hello, ${escapeHtml(name)}</h1>`);
});

app.get('/exec', (req, res) => {
    const command = req.query.cmd;
    if (!ALLOWED_COMMANDS.has(command)) {
        return res.status(400).send('Invalid command');
    }

    const child = spawn(command, [], { shell: false });
    let stdout = '';
    child.stdout.on('data', (data) => { stdout += data; });
    child.on('close', () => res.send(stdout));
});

app.listen(3000, () => {
    console.log('App listening on port 3000');
    connectToDatabase();
});

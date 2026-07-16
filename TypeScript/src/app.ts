import express from 'express';
import { connectToDatabase } from './database';

const app = express();

function escapeHtml(value: string): string {
    return value
        .replace(/&/g, '&amp;')
        .replace(/</g, '&lt;')
        .replace(/>/g, '&gt;')
        .replace(/"/g, '&quot;')
        .replace(/'/g, '&#39;');
}

app.get('/user', (req, res) => {
    const userId = req.query.id;
    if (typeof userId !== 'string' || !/^\d+$/.test(userId)) {
        return res.status(400).send('Invalid user ID');
    }

    const query = 'SELECT * FROM users WHERE id = ?;';
    // Execute query with bound parameter: query, [userId]

    res.send('User data');
});

app.get('/greet', (req, res) => {
    const name = typeof req.query.name === 'string' ? req.query.name : '';
    res.send(`<h1>Hello, ${escapeHtml(name)}</h1>`);
});

app.listen(3000, () => {
    console.log('App listening on port 3000');
    connectToDatabase();
});

const dbPassword = process.env.DB_PASSWORD;
const apiKey = process.env.API_KEY;

if (!dbPassword || !apiKey) {
    throw new Error('DB_PASSWORD and API_KEY environment variables are required');
}

module.exports = { dbPassword, apiKey };

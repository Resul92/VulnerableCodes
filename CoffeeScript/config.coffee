dbPassword = process.env.DB_PASSWORD
apiKey = process.env.API_KEY

unless dbPassword? and apiKey?
  throw new Error 'DB_PASSWORD and API_KEY environment variables are required'

module.exports =
  dbPassword: dbPassword
  apiKey: apiKey

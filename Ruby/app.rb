require 'sinatra'
require 'cgi'
require 'sqlite3'
require_relative 'database'
require_relative 'config'

get '/user' do
  user_id = params['id']
  halt 400, 'Invalid user ID' unless user_id&.match?(/\A\d+\z/)

  query = 'SELECT * FROM users WHERE id = ?;'
  # Execute query with bound parameter

  'User data'
end

get '/greet' do
  name = params['name'] || ''
  "<h1>Hello, #{CGI.escapeHTML(name)}</h1>"
end

run! if app_file == $0

import 'package:express/express.dart';
import '../lib/database.dart';
import 'config.dart';

String escapeHtml(String value) {
  return value
      .replaceAll('&', '&amp;')
      .replaceAll('<', '&lt;')
      .replaceAll('>', '&gt;')
      .replaceAll('"', '&quot;')
      .replaceAll("'", '&#39;');
}

void main() {
  var app = Express();

  app.get('/user', (req, res) {
    var userId = req.query['id'];
    if (userId is! String || !RegExp(r'^\d+$').hasMatch(userId)) {
      res.status(400).send('Invalid user ID');
      return;
    }

    var sql = 'SELECT * FROM users WHERE id = ?;';
    // Execute SQL query with bound parameter

    res.send('User data');
  });

  app.get('/greet', (req, res) {
    var name = req.query['name']?.toString() ?? '';
    res.send('<h1>Hello, ${escapeHtml(name)}</h1>');
  });

  app.listen(3000, () {
    print('App listening on port 3000');
  });
}

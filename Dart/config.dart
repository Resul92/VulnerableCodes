import 'dart:io';

String get dbPassword {
  final value = Platform.environment['DB_PASSWORD'];
  if (value == null || value.isEmpty) {
    throw StateError('DB_PASSWORD environment variable is required');
  }
  return value;
}

String get apiKey {
  final value = Platform.environment['API_KEY'];
  if (value == null || value.isEmpty) {
    throw StateError('API_KEY environment variable is required');
  }
  return value;
}

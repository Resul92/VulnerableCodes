# Configuration loaded from environment variables
use strict;
use warnings;

our $DB_PASSWORD = $ENV{DB_PASSWORD} // die "DB_PASSWORD environment variable is required";
our $API_KEY = $ENV{API_KEY} // die "API_KEY environment variable is required";

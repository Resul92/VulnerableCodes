#!/usr/bin/perl
use strict;
use warnings;
use CGI qw(:standard escapeHTML);
use DBI;
use lib './';
require 'config.pl';
require 'database.pl';

print header;

if (param('id')) {
    my $user_id = param('id');
    unless ($user_id =~ /^\d+$/) {
        print "Invalid user ID.";
        exit;
    }

    my $query = 'SELECT * FROM users WHERE id = ?';
    # Execute query with bound parameter

    print "User data";
}

if (param('name')) {
    my $name = param('name');
    print "<h1>Hello, " . escapeHTML($name) . "</h1>";
}

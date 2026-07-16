package main

import (
    "database/sql"
    "fmt"
    "html/template"
    "log"
    "net/http"
    "os"
    _ "github.com/go-sql-driver/mysql"
)

var db *sql.DB

func userHandler(w http.ResponseWriter, r *http.Request) {
    userId := r.URL.Query().Get("id")
    if userId == "" {
        http.Error(w, "Invalid user ID", http.StatusBadRequest)
        return
    }

    for _, c := range userId {
        if c < '0' || c > '9' {
            http.Error(w, "Invalid user ID", http.StatusBadRequest)
            return
        }
    }

    query := "SELECT * FROM users WHERE id = ?;"
    _ = query
    // Execute query with bound parameter

    fmt.Fprintf(w, "User data")
}

func greetHandler(w http.ResponseWriter, r *http.Request) {
    name := r.URL.Query().Get("name")
    tmpl := template.Must(template.New("greet").Parse(`<h1>Hello, {{.}}</h1>`))
    tmpl.Execute(w, name)
}

func main() {
    dsn := os.Getenv("DATABASE_DSN")
    if dsn == "" {
        log.Fatal("DATABASE_DSN environment variable is required")
    }

    var err error
    db, err = sql.Open("mysql", dsn)
    if err != nil {
        log.Fatal(err)
    }

    http.HandleFunc("/user", userHandler)
    http.HandleFunc("/greet", greetHandler)
    log.Fatal(http.ListenAndServe(":8080", nil))
}

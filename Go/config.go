package main

import "os"

func getDbPassword() string {
    return os.Getenv("DB_PASSWORD")
}

func getApiKey() string {
    return os.Getenv("API_KEY")
}

#include <stdio.h>
#include <stdlib.h>
#include <string.h>

#define BUFFER_SIZE 50

void vulnerableFunction(const char *input) {
    char buffer[BUFFER_SIZE];
    if (strlen(input) >= BUFFER_SIZE) {
        fprintf(stderr, "Input too long\n");
        return;
    }
    strncpy(buffer, input, BUFFER_SIZE - 1);
    buffer[BUFFER_SIZE - 1] = '\0';
    printf("Buffer content: %s\n", buffer);
}

void sqlInjectionExample(const char *userInput) {
    char query[256];
    snprintf(query, sizeof(query), "SELECT * FROM users WHERE username = ?;");
    printf("SQL Query template: %s\n", query);
    printf("Bind parameter: %s\n", userInput);
}

int main(int argc, char *argv[]) {
    if (argc < 2) {
        printf("Usage: %s <input>\n", argv[0]);
        return 1;
    }

    vulnerableFunction(argv[1]);
    sqlInjectionExample(argv[1]);

    return 0;
}

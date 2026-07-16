#include <iostream>
#include <string>
#include <cstring>

using namespace std;

constexpr size_t BUFFER_SIZE = 50;

void vulnerableFunction(const char *input) {
    char buffer[BUFFER_SIZE];
    if (strlen(input) >= BUFFER_SIZE) {
        cerr << "Input too long" << endl;
        return;
    }
    strncpy(buffer, input, BUFFER_SIZE - 1);
    buffer[BUFFER_SIZE - 1] = '\0';
    cout << "Buffer content: " << buffer << endl;
}

void commandInjectionExample(const char *userInput) {
    cout << "Echo output: " << userInput << endl;
}

int main(int argc, char *argv[]) {
    if (argc < 2) {
        cout << "Usage: " << argv[0] << " <input>" << endl;
        return 1;
    }

    vulnerableFunction(argv[1]);
    commandInjectionExample(argv[1]);

    return 0;
}

# Ray Chatbot v1.5.1

A simple Java-based chatbot that interacts with users through the console.  
It responds to basic greetings, pulls random replies from an external text file, and tracks persistent prompt tokens via JSON.

---

## Features

- Console-based chatbot with a `run.bat` launcher
- Customizable random responses loaded from `data/answers.txt`
- Persistent token system (`data/tokens.json`) that subtracts 1 token per prompt
- Recognizes basic greetings (`hello`, `hi`)
- Built-in server commands that do not consume tokens
- Handles blank input without wasting tokens

---

## Built With

- Java 25 (Eclipse Temurin)
- `Scanner` (for user input)
- `Random` (for generating responses)
- `java.nio.file` (for reading `answers.txt` and saving `tokens.json`)

---

## Project Structure

```text
RayBot-AI/
├── data/
│   ├── answers.txt    # List of possible AI responses (one per line)
│   └── tokens.json    # Stores remaining prompt tokens
├── src/
│   └── main/
│       └── Main.java
└── run.bat            # Compiles and runs the chatbot on Windows
```

---

## How It Works

1. The chatbot loads responses from `data/answers.txt` and checks your remaining balance in `data/tokens.json`.
2. The user enters a message or a `/` command.
3. The chatbot:
   - Responds to greetings (`hello`, `hi`) and deducts 1 token
   - Picks a random response from `answers.txt` for other prompts and deducts 1 token
   - Executes server commands without spending a token
   - Ignores blank inputs without spending a token
4. The updated token balance is saved automatically to `data/tokens.json` after every chat.
5. The program ends when tokens reach `0` or when `/exit` is entered.

---

## Commands

| Command | Description |
|--------|------------|
| `/exit` | Ends the chatbot session |
| `/tokens` *(or your `key2`)* | Displays your remaining token balance |
| `/cost` *(or your `key2a`)* | Displays the token cost per prompt |
| `/source` *(or your `key3`)* | Displays source code information |

---

## Author

Ray Valiente

---

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

Copyright (c) 2026 Pizeltray Studios
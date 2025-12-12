# Study Planner Eva — Telegram Bot

Study Planner Eva is a simple Telegram bot that helps students keep track of their study tasks.  
The bot works via chat commands and maintains an in-memory list of tasks that can be added, listed, marked as done, or removed.

## Features

- `/start` – welcome message and short instructions  
- `/help` – list of available commands  
- `/add <task>` – add a new study task  
- `/list` – show all current tasks with their status  
- `/done <id>` – mark a task as completed  
- `/delete <id>` – delete a task by its id  
- `/clear` – remove all tasks from the list  

Each task has an id, text, and a completion flag. For now, tasks are stored in memory for a single bot session.

## Tech stack

- **Language:** Kotlin  
- **Framework:** Spring Boot  
- **Build tool:** Gradle  
- **API:** Telegram Bot API (`org.telegram:telegrambots`)

## Architecture (short overview)

- `Task` – data class that represents a single study task.  
- `StudyPlannerBot` – main bot class extending `TelegramLongPollingBot`; parses commands and updates the task list.  
- `TelegramBotInitializer` – Spring component that registers the bot in `TelegramBotsApi` on application startup.  
- `application.yml` – configuration file with bot name and token (not committed to Git; only an example file is stored in the repo).

## Configuration

Create a file `src/main/resources/application.yml` based on the provided example:

```yaml
telegram:
  botName: study_planner_eva_bot
  token: XXXXXX-YYYYYY-ZZZZZZ

## How to run
gradlew.bat bootRun



# Task Tracker CLI

A lightweight command-line application built in Java to manage tasks and track progress directly from the terminal. Tasks are persisted locally in a `tasks.json` file.

## Project Reference
Built as a solution for the Task Tracker CLI project on roadmap.sh:
https://roadmap.sh/projects/task-tracker

## Features
- **Add** new tasks with automatic ID **assignment** and timestamps
- **Update** existing task **descriptions**
- **Delete** tasks by ID
- **Track status**: mark tasks as `to-do`, `in-progress`, or `done`
- **List** all tasks or filter them by status
- **Local JSON persistence** using `java.nio.file`

## Requirements
- Java 17 or higher (uses text blocks)

## Setup & Usage

1. **Clone the repository:**
   ```bash
   git clone [https://github.com/Aditya04s/Task-Tracker-CLI.git](https://github.com/Aditya04s/Task-Tracker-CLI.git)
   cd Task-Tracker-CLI

```

2. **Compile the project:**
```bash
javac *.java

```


3. **Run commands:**
```bash
# Add a task
java task_cli add "Buy groceries"

# Update a task
java task_cli update 1 "Buy groceries and cook dinner"

# Mark status
java task_cli mark-in-progress 1
java task_cli mark-done 1

# List tasks (all or filtered)
java task_cli list
java task_cli list to-do
java task_cli list in-progress
java task_cli list done

# Delete a task
java task_cli delete 1

# Show help menu
java task_cli help

```



## Project Structure

* `task_cli.java` — CLI entry point and command routing
* `Task.java` — Task model (ID, description, status, timestamps)
* `FileReader.java` — Loads existing tasks from `tasks.json`
* `TaskFileWriter.java` — Saves tasks back to `tasks.json`
* `tasks.json` — Local storage file (ignored by Git)
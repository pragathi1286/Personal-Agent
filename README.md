
# ◈ RecallSpace

**Personal Memory Workspace**

RecallSpace is a personal memory workspace designed to store, retrieve, and organize information through a centralized web interface. It allows users to save memories, ask questions about previously stored information, and trace retrieved results back to their original sources.

## Overview

RecallSpace simplifies personal information retrieval by bringing memory storage and question-based recall into a single workspace.

Users can save information such as learning goals, personal notes, project details, and career preparation activities, then retrieve relevant memories through the Ask Agent interface.

## Key Features

- **Memory Dashboard** — A centralized interface for navigating the workspace.
- **Save Memory** — Store information with a title and description.
- **Ask Agent** — Retrieve relevant saved memories using natural-language questions.
- **Memory Vault** — Browse and manage stored memories.
- **Local Retrieval** — Match questions against saved memory content.
- **Source Traceability** — Display the original memory, date, and memory ID alongside retrieved results.

## Technology Stack

| Component | Technology |
|---|---|
| Frontend | HTML, CSS, JavaScript |
| Backend | Java 21, Spring Boot |
| Persistence | Spring Data JPA |
| Database | H2 |
| AI Service | Python, FastAPI |
| Build Tool | Maven |

## Project Structure

```text
memory-agent/
├── java/
│   ├── src/
│   │   └── main/
│   │       ├── java/app/
│   │       └── resources/
│   │           ├── static/
│   │           └── application.properties
│   └── pom.xml
├── ai/
│   ├── main.py
│   └── requirements.txt
├── .gitignore
└── README.md
```

## How It Works

1. The user saves information through the workspace.
2. The backend stores the memory.
3. The user submits a question through Ask Agent.
4. The retrieval mechanism searches for matching memories.
5. Relevant results and their original sources are displayed.

## Example

**Saved Memory**

> I am learning Java and Spring Boot for my placements.

**User Question**

> What am I learning for placements?

**Retrieved Memory**

> I am learning Java and Spring Boot for my placements.

The workspace displays the matching memory along with its date and memory ID.

## Getting Started

### Prerequisites

- Java 21
- Maven
- Python
- Git

### Run the Backend

```bash
cd java
mvn clean spring-boot:run
```

Open the workspace at:

http://localhost:8080

### Run the Python Service

From the project root, open a separate terminal:

```powershell
cd ai
py -m venv .venv
.\.venv\Scripts\python.exe -m pip install -r requirements.txt
.\.venv\Scripts\python.exe -m uvicorn main:app --host 127.0.0.1 --port 8000
```

## Environment Configuration

The Python service supports the following environment variable for Groq API access:

```text
GROQ_API_KEY
```

API keys and local database files should be excluded from version control.

## Workspace Modules

| Module | Purpose |
|---|---|
| Dashboard | Workspace navigation |
| Save Memory | Store information |
| Ask Agent | Retrieve relevant memories |
| Memory Vault | Browse saved information |
| Original Sources | Trace results to stored memories |

## Project Objective

RecallSpace explores persistent personal memory, information retrieval, and source-aware responses through a modular web application.

The architecture separates the Java backend, web interface, and Python service to support independent application components.

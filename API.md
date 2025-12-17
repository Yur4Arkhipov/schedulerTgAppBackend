# Task Planner API Documentation

## Base URL
```
/api
```

## Endpoints

### Users

#### Initialize User
```
POST /api/users/init
```
Creates or updates a user.

**Request Body:**
```json
{
  "telegramId": 123456789,
  "firstName": "John",
  "lastName": "Doe",
  "username": "johndoe",
  "languageCode": "en"
}
```

**Response:**
```json
{
  "telegramId": 123456789,
  "firstName": "John",
  "lastName": "Doe",
  "username": "johndoe",
  "createdAt": "2024-01-15T10:30:00"
}
```

---

### Tasks

#### Get All Tasks
```
GET /api/users/{telegramId}/tasks
```

**Response:**
```json
[
  {
    "id": 1,
    "title": "Buy groceries",
    "description": "Milk, bread, eggs",
    "dueDate": "2024-01-20",
    "priority": "HIGH",
    "completed": false,
    "createdAt": "2024-01-15T10:30:00",
    "updatedAt": "2024-01-15T10:30:00",
    "completedAt": null
  }
]
```

#### Get Single Task
```
GET /api/users/{telegramId}/tasks/{taskId}
```

#### Create Task
```
POST /api/users/{telegramId}/tasks
```

**Request Body:**
```json
{
  "title": "Buy groceries",
  "description": "Milk, bread, eggs",
  "dueDate": "2024-01-20",
  "priority": "HIGH"
}
```

**Priority values:** `LOW`, `MEDIUM`, `HIGH`

#### Update Task
```
PUT /api/users/{telegramId}/tasks/{taskId}
```

**Request Body:**
```json
{
  "title": "Buy groceries updated",
  "description": "Milk, bread, eggs, butter",
  "dueDate": "2024-01-21",
  "priority": "MEDIUM",
  "completed": false
}
```

#### Toggle Task Completion
```
PATCH /api/users/{telegramId}/tasks/{taskId}/toggle
```

#### Delete Task
```
DELETE /api/users/{telegramId}/tasks/{taskId}
```

#### Get Task Statistics
```
GET /api/users/{telegramId}/tasks/stats
```

**Response:**
```json
{
  "total": 10,
  "completed": 3,
  "pending": 7
}
```

---

### Settings

#### Get User Settings
```
GET /api/users/{telegramId}/settings
```

**Response:**
```json
{
  "theme": "DARK",
  "language": "ru",
  "notificationsEnabled": true
}
```

#### Update Settings
```
PUT /api/users/{telegramId}/settings
```

**Request Body:**
```json
{
  "theme": "LIGHT",
  "language": "en",
  "notificationsEnabled": false
}
```

**Theme values:** `LIGHT`, `DARK`

---

## Database Schema

### Users Table
| Column | Type | Description |
|--------|------|-------------|
| telegram_id | BIGINT (PK) | Telegram user ID |
| first_name | VARCHAR | User's first name |
| last_name | VARCHAR | User's last name |
| username | VARCHAR | Telegram username |
| language_code | VARCHAR | User's language |
| created_at | TIMESTAMP | Registration date |
| last_active_at | TIMESTAMP | Last activity |

### Tasks Table
| Column | Type | Description |
|--------|------|-------------|
| id | BIGINT (PK) | Auto-generated ID |
| title | VARCHAR | Task title |
| description | TEXT | Task description |
| due_date | DATE | Due date |
| priority | ENUM | LOW, MEDIUM, HIGH |
| completed | BOOLEAN | Completion status |
| user_id | BIGINT (FK) | Reference to user |
| created_at | TIMESTAMP | Creation date |
| updated_at | TIMESTAMP | Last update |
| completed_at | TIMESTAMP | Completion date |

### User Settings Table
| Column | Type | Description |
|--------|------|-------------|
| user_id | BIGINT (PK, FK) | Reference to user |
| theme | ENUM | LIGHT, DARK |
| language | VARCHAR | Language code |
| notifications_enabled | BOOLEAN | Notifications flag |

---

## Running the Application

1. Start PostgreSQL:
```bash
docker compose up -d
```

2. Run Spring Boot:
```bash
./mvnw spring-boot:run
```

3. Access the app:
- Frontend: http://localhost:8080
- API: http://localhost:8080/api

4. For Telegram Mini App:
```bash
ngrok http 8080
```

or

```bash
cloudflared tunnel --url http://localhost:8080
```
Then configure the URL in BotFather.


# 🚀 AI SQL Query Generator & Optimizer

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=openjdk" />
  <img src="https://img.shields.io/badge/Spring%20Boot-4.2.0-brightgreen?style=for-the-badge&logo=springboot" />
  <img src="https://img.shields.io/badge/Gemini-AI-blue?style=for-the-badge&logo=googlegemini" />
  <img src="https://img.shields.io/badge/Maven-Build-red?style=for-the-badge&logo=apachemaven" />
</p>

## 💡 About the Project

AI SQL Query Generator & Optimizer is an AI-powered backend application that converts natural-language questions into SQL queries using Google's Gemini AI.

It also analyzes existing SQL queries and suggests optimized alternatives, performance improvements, and index recommendations.

## ✨ Key Features

- 🤖 AI-powered SQL query generation
- ⚡ SQL query optimization
- 🔐 SQL validation and unsafe statement rejection
- 🛡️ Request validation
- 🚨 Global exception handling
- 🧠 AI-generated query explanations
- 📊 Performance suggestions
- 🗂️ Index recommendations

## 🛠️ Tech Stack

| Technology | Purpose |
|---|---|
| Java 21 | Backend |
| Spring Boot | REST API development |
| Gemini AI | AI integration |
| Maven | Build management |
| JUnit 5 | Testing |
| Postman | API testing |

## 🏗️ Application Workflow

```text
     User Question
           |
           v
    Spring Boot API
           |
           v
    Request Validation
           |
           v
       Gemini AI
           |
           v
      SQL Validation
           |
           v
 Generated SQL + Explanation
```

## 🔗 API Endpoints

### 1. Generate SQL

`POST /api/sql/generate`

**Request:**

```json
{
  "question": "Find employees earning more than 50000",
  "tableSchema": "employees(id, name, salary, department)"
}
```

### 2. Optimize SQL

`POST /api/sql/optimize`

**Request:**

```json
{
  "sqlQuery": "SELECT * FROM employees WHERE salary > 50000",
  "tableSchema": "employees(id, name, salary, department)"
}
```

**Response includes:**
- Optimized SQL
- Explanation
- Performance suggestions
- Index recommendations

## ⚙️ Installation & Setup

**1. Clone the repository**

```bash
git clone https://github.com/Megha-mahajan27/AI-SQL-Query-Generator-.git
```

**2. Navigate to project**

```bash
cd AI-SQL-Query-Generator-
```

**3. Configure Gemini API key**

Set the `GEMINI_API_KEY` environment variable.

In `application.properties`:

```properties
server.port=8084
gemini.api.key=${GEMINI_API_KEY}
```

**4. Run the application**

```cmd
mvnw.cmd spring-boot:run
```

## 🧪 API Testing

Use Postman to test:

- SQL generation
- SQL optimization
- Empty input validation
- Unsafe SQL rejection
- Error handling

**Base URL:** `http://localhost:8084`

## 🔮 Future Enhancements

- Multiple SQL dialect support
- Database execution-plan analysis
- Query performance benchmarking
- Advanced SQL parser validation
- Query history and analytics

---

<p align="center">
  ⭐ AI SQL Query Generator & Optimizer
</p>

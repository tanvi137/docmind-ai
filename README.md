# 📄 DocMind AI

An AI-powered document chat application that lets users upload PDF documents, generate summaries, and ask natural language questions using Retrieval-Augmented Generation (RAG).

## 🚀 Features

- 📄 Upload PDF documents
- 🤖 AI-powered document question answering
- 📝 Automatic document summarization
- 💬 Chat with uploaded documents
- 🧠 Retrieval-Augmented Generation (RAG)
- 🔍 Semantic search using PGVector
- ⚡ Fast React frontend
- 🌐 RESTful Spring Boot backend

---

## 🛠️ Tech Stack

### Frontend
- React
- Vite
- CSS
- Axios

### Backend
- Java 21
- Spring Boot 3
- Spring AI
- Maven

### Database
- PostgreSQL
- PGVector

### AI
- OpenRouter API
- Gemini 2.5 Flash

---

## 📂 Project Structure

```
DOCMIND-AI/
│
├── backend/
│   ├── src/
│   ├── pom.xml
│   └── ...
│
├── frontend/
│   ├── src/
│   ├── package.json
│   └── ...
│
└── README.md
```

---

## ⚙️ Installation

### Clone the repository

```bash
git clone https://github.com/tanvi137/docmind-ai.git
cd docmind-ai
```

---

### Backend

```bash
cd backend
./mvnw spring-boot:run
```

Backend runs on:

```
http://localhost:8080
```

---

### Frontend

```bash
cd frontend
npm install
npm run dev
```

Frontend runs on:

```
http://localhost:5173
```

---

## 🔑 Environment Variables

Create an environment variable before running the backend:

```
OPENROUTER_API_KEY=your_openrouter_api_key
```

The API key is **not stored** in the repository.

---

## 📸 Screenshots

Add screenshots of:

- Home Page
- PDF Upload
- Chat Interface
- AI Responses

---

## 🔮 Future Improvements

- Multiple document support
- Authentication
- Chat history
- Voice input
- Streaming AI responses
- Cloud deployment

---

## 👩‍💻 Author

**Tanvi Gupta**

GitHub: https://github.com/tanvi137

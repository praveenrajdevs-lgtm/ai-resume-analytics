# 🧠 AI-Powered Resume Analyzer

An intelligent microservice-based Java application that evaluates resumes against job descriptions using AI.  
It extracts text, analyzes skill matches, and generates actionable insights to help recruiters identify the best-fit candidates.

---

## 🚀 Project Overview

The system consists of **two microservices**:

1. **Resume Service**  
   - Handles resume uploads (PDF/DOC)  
   - Extracts text using **Apache Tika**  
   - Sends extracted text to **OpenAI API** for skill and job-fit analysis  
   - Stores results (match score, AI feedback) in **PostgreSQL**

2. **Analytics Service**  
   - Reads analyzed resumes from the database  
   - Computes aggregate insights such as:
     - Average match score  
     - Total resumes analyzed  
     - Common missing skills  
   - Exposes analytics data through REST endpoints

---

## 🧩 Tech Stack

| Layer | Technology |
|-------|-------------|
| **Backend** | Java 25, Spring Boot, Spring Data JPA |
| **AI Integration** | OpenAI API |
| **Database** | PostgreSQL |
| **Libraries** | Apache Tika, Lombok |
| **Testing** | Postman |
| **Future Integrations** | Kafka, Docker, AWS, Grafana |

---

## ⚙️ How It Works

### 🧾 Resume Service Flow
1. User uploads a resume and provides a job description  
2. Service extracts text from the file (Apache Tika)  
3. Sends data to OpenAI for analysis  
4. Stores AI feedback and score in PostgreSQL  
5. Returns response with match score and recommendations

### Author
**PRAVEEN RAJ**

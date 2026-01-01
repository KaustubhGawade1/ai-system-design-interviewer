🧠 AI-Powered System Design Interview Simulator (FAANG-Grade)

An AI-assisted backend system that simulates real FAANG system design interviews with adaptive multi-round questioning, deterministic scoring rubrics, AI-augmented evaluation, and Redis-backed interview memory.

This is not a “ChatGPT asks questions” app.
It mimics Google / Amazon / Meta interviewer behavior.

🚀 Key Features
🎤 Interview Realism

Multi-round interview flow

Topic-based system design questions

Weakness-driven follow-up questions

Automatic difficulty progression (Easy → Medium → Hard)

🧮 FAANG-Style Evaluation

Deterministic scoring rubric

Dimension-wise evaluation:

Scalability

Availability

Latency

Data Modeling

Trade-offs

Explainable feedback

🤖 AI-Augmented Reasoning (Safe by Design)

Spring AI used only as an evaluator

Strict structured JSON output

Weighted hybrid scoring:

Final Score = 0.7 × AI Score + 0.3 × Rule-Based Score


Deterministic fallback if AI fails

🧱 Production-Grade Architecture

Stateless REST controllers

Redis-backed session persistence

TTL-based session cleanup

Horizontal scaling ready

Secure Spring Boot setup

🏗 High-Level Architecture
[ Client / Postman ]
         ↓
[ InterviewController ]
         ↓
[ InterviewSessionManager ]
         ↓
[ QuestionEngine ] ──────────────┐
         ↓                       │
[ EvaluationEngine ]             │
├─ Rule-Based Evaluator          │
└─ Spring AI Reasoner (opt-in)   │
         ↓                       │
[ WeaknessDetector ]             │
         ↓                       │
[ FollowUpLogicEngine ]<─────────┘
         ↓
[ Redis Interview Memory ]

🛠 Tech Stack

| Layer     | Technology             |
| --------- | ---------------------- |
| Language  | Java 17                |
| Framework | Spring Boot            |
| AI        | Spring AI (OpenAI)     |
| Database  | Redis (session memory) |
| Security  | Spring Security        |
| Build     | Maven                  |
| Container | Docker                 |
| Runtime   | JVM                    |

📂 Module Breakdown

interview/
├── controller      → REST APIs
├── session         → Interview lifecycle & state
├── question        → Topic & difficulty-based questions
├── evaluation      → FAANG scoring rubric
├── followup        → Weakness-based probing
├── memory          → Redis persistence
ai/
├── PromptBuilder
├── SpringAIReasoner
├── StructuredAIResponse
config/
├── SecurityConfig
├── RedisConfig
├── AIConfig

🔁 Interview Flow

Start interview

Receive system design question

Submit answer

System evaluates answer

Weakest dimension identified

Targeted follow-up question generated

Difficulty adjusted dynamically

Repeat until completion

🔐 AI Safety & Reliability

AI is never trusted blindly

Strict JSON parsing

Profile-based AI enablement

Dummy API keys for tests

Rule-based fallback always available

AI enhances evaluation — it does not control the system.

🧪 API Endpoints
Start Interview
POST /interview/start

Submit Answer
POST /interview/answer?sessionId={id}
Content-Type: text/plain

Interview Status
GET /interview/status?sessionId={id}

🧠 Example Adaptive Follow-Up

Weak Area Detected: Latency
Follow-Up Question:

“Where are your latency bottlenecks and how do you optimize them?”

This mirrors real FAANG interviewer pressure.

🧵 Redis Session Memory

Session stored with TTL (1 hour)

Enables:

Interview replay

Crash recovery

Horizontal scaling

Stateless application nodes

🚦 Running the Project
1️⃣ Start Redis (Docker)
docker run -d --name redis-interviewer -p 6379:6379 redis:7

2️⃣ Run Application (without AI)
./mvnw spring-boot:run

3️⃣ Run with AI Enabled
export OPENAI_API_KEY=your_key_here
./mvnw spring-boot:run -Dspring.profiles.active=ai
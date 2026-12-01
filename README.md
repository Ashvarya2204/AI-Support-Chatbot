# 🤖 E-Commerce AI Support Chatbot

<p align="center">
  <strong>An Intelligent AI-Powered Customer Support System</strong><br/>
  Combining Retrieval-Augmented Generation, Tool Calling, and AI Evaluation.
</p>

---

## 🌟 About The Project

The **E-Commerce AI Support Chatbot** is an intelligent customer support application designed to automate customer queries using Generative AI.

Traditional customer support systems often rely on predefined responses and static FAQs. This project takes a more intelligent approach by combining Retrieval-Augmented Generation (RAG) with AI Tool Calling.

The chatbot can understand customer questions, retrieve relevant company policies, fetch live order information through tools, and generate context-aware responses.

It also incorporates an AI evaluation framework to assess response quality, retrieval accuracy, tool selection, and answer reliability.

### 🎯 Project Objectives

- Build an intelligent customer support chatbot.
- Implement RAG for company-policy-based question answering.
- Integrate AI Tool Calling for live order-related information.
- Combine multiple information sources when answering complex queries.
- Evaluate AI responses using structured evaluation techniques.
- Improve answer reliability and reduce hallucinations.

---

## ✨ Key Features

### 🧠 1. Retrieval-Augmented Generation (RAG)

- Answer questions using company knowledge documents.
- Retrieve relevant information based on customer queries.
- Generate context-aware responses using Gemini.
- Ground responses in retrieved company policies.
- Avoid relying entirely on the LLM's general knowledge.

### 🔧 2. AI Tool Calling

- Integrate tools with the AI chatbot.
- Fetch live order-related information.
- Allow the LLM to decide when a tool is required.
- Use tool outputs to generate accurate customer responses.

### 🔄 3. Hybrid RAG + Tool Calling

One of the important capabilities of this project is combining document retrieval and tool execution.

For example:

- Return policy questions → RAG retrieval.
- Order status questions → Order information tool.
- Questions requiring both policy and order information → RAG + Tool Calling.

### 📊 4. AI Evaluation Framework

- Golden Dataset for testing predefined questions.
- Deterministic Evaluations for predictable checks.
- LLM-as-a-Judge for evaluating generated responses.
- Retrieval accuracy evaluation.
- Tool selection and argument evaluation.
- Response relevance and correctness assessment.

### 🔍 5. Execution Tracing

- Trace AI execution workflows.
- Understand retrieval and tool execution.
- Inspect the chatbot's internal processing.
- Debug unexpected AI responses.

---

## 🛠️ Tech Stack

| Technology | Usage |
|---|---|
| Java 21 | Backend programming |
| Spring Boot | Application framework |
| Spring AI | AI integration and orchestration |
| Gemini 2.5 Flash | LLM response generation |
| Gemini Embeddings | Vector embedding generation |
| RAG | Knowledge-based question answering |
| Vector Store | Semantic document retrieval |
| Tool Calling | Live order information |
| Maven | Dependency management |
| Git & GitHub | Version control |

---

## 🏗️ System Architecture

The chatbot follows a hybrid AI architecture that combines document retrieval, tool execution, and LLM-based response generation.

### High-Level Architecture

```mermaid
flowchart TD
    A[Customer Query] --> B[Spring Boot Backend]
    B --> C[AI Support Agent]

    C --> D{Query Classification}

    D -->|Company Policy| E[RAG Pipeline]
    D -->|Order Information| F[Order Tools]
    D -->|Combined Query| G[RAG + Tools]

    E --> H[Vector Retrieval]
    H --> I[Relevant Documents]

    F --> J[Live Order Data]

    G --> H
    G --> F

    I --> K[Context Builder]
    J --> K

    K --> L[Gemini LLM]
    L --> M[Final Response]
    M --> N[Customer]
```

### 🔄 RAG Pipeline

```mermaid
flowchart TD
    A[Knowledge Documents] --> B[Document Processing]
    B --> C[Text Chunking]
    C --> D[Embedding Generation]
    D --> E[(Vector Store)]

    F[Customer Question] --> G[Query Embedding]
    G --> H[Semantic Retrieval]
    E --> H

    H --> I[Relevant Context]
    I --> J[Prompt Construction]
    J --> K[Gemini LLM]
    K --> L[Generated Answer]
```

---

## 🔬 AI Evaluation Framework

A chatbot should not only generate answers; its responses should also be evaluated for quality and reliability.

This project incorporates a structured evaluation approach using a Golden Dataset.

### 1️⃣ Golden Dataset

A predefined collection of questions and expected outcomes used to evaluate chatbot behavior.

### 2️⃣ Deterministic Evaluations

Used to validate predictable aspects of chatbot execution.

Examples:

- Whether the correct RAG document was retrieved.
- Whether the correct tool was selected.
- Whether the tool arguments were correct.
- Whether a response was generated.

### 3️⃣ LLM-as-a-Judge

An LLM-based evaluation approach used to assess generated answers.

Evaluation dimensions include:

| Evaluation Metric | Purpose |
|---|---|
| Relevance | Is the answer related to the question? |
| Correctness | Is the answer factually correct? |
| Faithfulness | Is the answer supported by retrieved context? |
| Helpfulness | Does the answer solve the customer's problem? |
| Hallucination | Does the answer contain unsupported information? |

### 4️⃣ Execution Tracing

Tracing helps understand the internal execution of the AI workflow, including retrieval, tool selection, and response generation.

---

## 🔁 Project Workflow

**Step 1 – Customer Query**

The customer submits a question through the chatbot.

**Step 2 – AI Agent Processing**

The AI agent analyzes the question and determines the required information source.

**Step 3 – Information Retrieval**

The system retrieves relevant company-policy documents through RAG or fetches order information through tools.

**Step 4 – Context Preparation**

Relevant retrieved information and tool results are prepared for the LLM.

**Step 5 – Response Generation**

Gemini generates a natural-language response using the available context.

**Step 6 – Evaluation**

The evaluation framework checks retrieval behavior, tool execution, and response quality using the Golden Dataset.

---

## 🧪 Testing & Evaluation

The project includes a Golden Dataset-based evaluation workflow.

Example evaluation scenarios:

| Test Scenario | Expected Behavior |
|---|---|
| Return policy question | Retrieve return-policy document |
| Order status question | Select the order information tool |
| Invalid order request | Handle unavailable information appropriately |
| Combined policy and order question | Use relevant retrieval and tools |
| Unsupported question | Avoid generating unsupported facts |

---

## ⚙️ Installation & Setup

### 1️⃣ Clone Repository

```bash
git clone https://github.com/Ashvarya2204/AI-Support-Chatbot.git
```

### 2️⃣ Open Project

```bash
cd coder_army_fde_e_commerce_charboat
```

Use the actual cloned directory name if it differs.

### 3️⃣ Configure Gemini API

Obtain your Gemini API key and configure it through an environment variable.

PowerShell:

```powershell
$env:GEMINI_API_KEY="your-api-key"
```

Use the exact environment variable expected by your application configuration.

### 4️⃣ Configure Application Properties

Configure the required model settings, vector store, and other application dependencies according to your local environment.

Never commit API keys or database credentials.

### 5️⃣ Build Project

```powershell
.\mvnw.cmd clean install
```

### 6️⃣ Run Application

```powershell
.\mvnw.cmd spring-boot:run
```

### 7️⃣ Run Evaluation Tests

```powershell
.\mvnw.cmd -Dtest=SupportAgentEvalTest#runGoldenDataset test
```

---

## 🚀 Future Enhancements

- 🌐 Multi-language customer support.
- 🧠 Advanced conversational memory.
- 📈 More comprehensive evaluation datasets.
- ⚡ Improved retrieval performance.
- 🔐 Customer authentication and authorization.
- 📊 Advanced monitoring and analytics.
- ☁️ Cloud deployment and scalability improvements.

---

## 📚 What I Learned

Through this project, I gained practical experience in:

- Building AI applications using Java and Spring Boot.
- Understanding Spring AI architecture.
- Implementing Retrieval-Augmented Generation.
- Working with Gemini LLMs.
- Understanding semantic search and vector embeddings.
- Implementing AI Tool Calling.
- Combining RAG and tools in a single workflow.
- Designing Golden Dataset-based evaluations.
- Understanding Deterministic Evals and LLM-as-a-Judge.
- Debugging AI workflows using execution traces.
- Evaluating response faithfulness and hallucination.

---

## 💡 Why This Project Matters

Modern customer support systems need more than predefined answers.

This project demonstrates how Generative AI can be combined with external tools and enterprise knowledge to build intelligent customer support systems.

By combining RAG, Tool Calling, and AI Evaluation, the chatbot moves beyond simple question answering toward more reliable and context-aware customer assistance.

---

## 👨‍💻 Developer

**Ashvarya Patil**

---

## 🤝 Contributions

Suggestions, improvements, and contributions are welcome!

1. Fork the repository.
2. Create a feature branch.
3. Commit your changes.
4. Push your branch.
5. Open a Pull Request.

---

## ⭐ Support

If you find this project interesting:

- Give the repository a ⭐ Star.
- Share your feedback.
- Suggest improvements.

<p align="center">
  ❤️ Built with Java, Spring AI, and Gemini ❤️
  <br/>
  <strong>Making Customer Support Smarter with Generative AI!</strong>
</p>

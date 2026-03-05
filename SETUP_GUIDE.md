# AlgoVault - Algorithm Progress Tracker

## Project Overview

AlgoVault is a comprehensive backend-focused analytics platform designed to track algorithmic progress and learning metrics. It enables users to log algorithm submissions, monitor their learning journey, and gain insights through real-time analytics.

## Tech Stack

### Backend
- **Framework**: Spring Boot 3.1.0
- **Language**: Java 17
- **Database**: MySQL 8.0
- **Build Tool**: Maven
- **Architecture**: RESTful API with layered architecture

### Frontend
- **Framework**: React 18.2.0
- **Styling**: Tailwind CSS 3.3.2
- **Routing**: React Router DOM 6.11.0
- **HTTP Client**: Axios 1.4.0

## Project Structure

```
algo-vault-backend/
├── src/
│   ├── main/
│   │   ├── java/com/algovault/
│   │   │   ├── AlgoVaultApplication.java
│   │   │   ├── controller/
│   │   │   │   ├── AnalyticsController.java
│   │   │   │   ├── SubmissionController.java
│   │   │   │   └── AlgorithmController.java
│   │   │   ├── service/
│   │   │   │   ├── AnalyticsService.java
│   │   │   │   └── SubmissionService.java
│   │   │   ├── entity/
│   │   │   │   ├── User.java
│   │   │   │   ├── Algorithm.java
│   │   │   │   └── Submission.java
│   │   │   ├── repository/
│   │   │   │   ├── UserRepository.java
│   │   │   │   ├── AlgorithmRepository.java
│   │   │   │   └── SubmissionRepository.java
│   │   │   ├── dto/
│   │   │   │   ├── UserDTO.java
│   │   │   │   ├── SubmissionDTO.java
│   │   │   │   └── ProgressAnalyticsDTO.java
│   │   │   ├── config/
│   │   │   ├── exception/
│   │   │   └── util/
│   │   └── resources/
│   │       └── application.yml
│   └── test/
└── pom.xml

algo-vault-frontend/
├── src/
│   ├── components/
│   │   ├── AnalyticsCard.jsx
│   │   ├── AlgorithmList.jsx
│   │   └── AlgorithmCard.jsx
│   ├── pages/
│   │   └── Dashboard.jsx
│   ├── services/
│   │   └── api.js
│   ├── styles/
│   │   └── index.css
│   ├── App.jsx
│   └── index.jsx
├── public/
│   └── index.html
├── package.json
├── tailwind.config.js
└── postcss.config.js
```

## Backend Features

### 1. Secure Submission Logging
- Submit algorithm solutions with complexity analysis
- Track submission status (PENDING, ACCEPTED, REJECTED, REVIEWING)
- Store solution code and implementation notes

### 2. Progress Computation
- Calculate completion rates and success metrics
- Track problems solved by difficulty level
- Monitor submission history and trends

### 3. Analytics Engine
- Real-time completion rate calculations
- Difficulty distribution analysis
- Category-wise breakdown of solved problems
- Performance metrics and insights

### 4. Database Optimization
- Indexed columns for fast queries (email, username, difficulty)
- Composite indexes on frequently queried combinations
- Optimized query performance for analytics operations

### 5. Modular Architecture
- Service-based business logic
- Repository pattern for data access
- DTO pattern for API communication
- Easy expansion for microservices

## Frontend Features

### 1. Dashboard
- Real-time progress visualization
- Analytics card showing key metrics
- Algorithm problem listing by difficulty

### 2. UI Components
- Responsive design with Tailwind CSS
- Card-based layout system
- Difficulty color coding
- Hover effects and transitions

### 3. API Integration
- Axios interceptors for authentication
- Error handling and loading states
- RESTful API consumption

## API Endpoints

### Analytics
- `GET /api/analytics/progress/{userId}` - Get user progress analytics

### Submissions
- `POST /api/submissions/submit` - Submit a solution
- `GET /api/submissions/{submissionId}` - Get submission details
- `GET /api/submissions/user/{userId}` - Get user submissions
- `PUT /api/submissions/{submissionId}/status` - Update submission status

### Algorithms
- `GET /api/algorithms` - Get all algorithms
- `GET /api/algorithms/{id}` - Get algorithm by ID
- `GET /api/algorithms/category/{category}` - Get algorithms by category
- `GET /api/algorithms/difficulty/{difficulty}` - Get algorithms by difficulty
- `GET /api/algorithms/search?query={query}` - Search algorithms
- `POST /api/algorithms` - Create new algorithm

## Setup Instructions

### Backend Setup

1. **Install Java 17**
   ```bash
   java -version
   ```

2. **Install MySQL**
   ```bash
   mysql --version
   ```

3. **Build Backend**
   ```bash
   cd algo-vault-backend
   mvn clean install
   ```

4. **Configure Database** (in application.yml)
   ```yaml
   spring.datasource.url=jdbc:mysql://localhost:3306/algo_vault_db
   spring.datasource.username=root
   spring.datasource.password=root
   ```

5. **Run Backend**
   ```bash
   mvn spring-boot:run
   ```
   Server starts on: `http://localhost:8080`

### Frontend Setup

1. **Install Node.js**
   ```bash
   node --version
   npm --version
   ```

2. **Install Dependencies**
   ```bash
   cd algo-vault-frontend
   npm install
   ```

3. **Run Development Server**
   ```bash
   npm start
   ```
   Application opens on: `http://localhost:3000`

## Database Schema

### users table
- id (PK)
- email (unique)
- username (unique)
- fullName
- password (hashed)
- created_at
- updated_at

### algorithms table
- id (PK)
- name (unique)
- description
- difficulty (EASY, MEDIUM, HARD, EXPERT)
- category
- created_at

### submissions table
- id (PK)
- user_id (FK)
- algorithm_id (FK)
- status (PENDING, ACCEPTED, REJECTED, REVIEWING)
- solutionCode
- notes
- timeComplexity
- spaceComplexity
- submitted_date
- updated_date

## Key Design Patterns

1. **Repository Pattern**: Abstracts data access logic
2. **Service Layer**: Encapsulates business logic
3. **DTO Pattern**: Separates internal and external representations
4. **MVC Architecture**: Clear separation of concerns
5. **Component-Based UI**: Reusable React components

## Performance Optimizations

1. **Database Indexes**: Indexed queries for O(log n) lookups
2. **Eager Loading**: Optimized relationship loading in JPA
3. **Query Optimization**: Custom JPQL and native queries
4. **Lazy Loading**: Frontend pagination and data fetching
5. **Caching Ready**: Prepared for Redis integration

## Future Enhancements

1. User authentication and authorization (JWT)
2. Real-time notifications
3. Discussion forums and comments
4. Code editor integration
5. Leaderboards and competitions
6. Mobile application
7. Advanced analytics and charts
8. Mentor-mentee system
9. Algorithm recommendations
10. Microservices architecture migration

## Contributing

Fork the repository and submit pull requests with improvements and features.

## License

MIT License - Feel free to use this project for learning and development.

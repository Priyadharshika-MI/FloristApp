# Florist Application

A comprehensive florist management system built with Spring Boot backend and React frontend.

## Backend Setup (Spring Boot)

### Prerequisites
- Java 17 or higher
- Maven 3.6+
- Spring Boot 3.1.5

### Running the Backend
1. Navigate to the backend directory:
   ```bash
   cd florist-app-backend
   ```

2. Install dependencies and run:
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

3. The backend will start on `http://localhost:8080`

### API Endpoints
- **POST** `/api/florists/addFlorist` - Add a new florist application
- **GET** `/api/florists/getAllFlorists` - Get all florist applications
- **GET** `/api/florists/{id}` - Get florist by ID
- **PUT** `/api/florists/{id}` - Update florist
- **DELETE** `/api/florists/{id}` - Delete florist

### Database
- **H2 In-Memory Database** (for development)
- **Console**: `http://localhost:8080/h2-console`
- **JDBC URL**: `jdbc:h2:mem:floristdb`
- **Username**: `sa`
- **Password**: (empty)

## Frontend Setup (React)

### Prerequisites
- Node.js 16+
- npm or yarn

### Running the Frontend
1. Navigate to the frontend directory:
   ```bash
   cd florist-app-frontend
   ```

2. Install dependencies:
   ```bash
   npm install
   ```

3. Start the development server:
   ```bash
   npm start
   ```

4. The frontend will start on `http://localhost:3000`

## Features

### Backend Features
- RESTful API with Spring Boot
- JPA/Hibernate ORM
- Input validation with custom validators
- Global exception handling
- CORS enabled for frontend communication
- H2 in-memory database with sample data

### Frontend Features
- React.js with functional components
- Form validation matching backend rules
- Responsive design
- Real-time validation feedback
- Error handling and user feedback

## Validation Rules

### Phone Number Format
- Must start with `+91`
- Must be exactly 13 characters
- Format: `+91XXXXXXXXXX` (where X is a digit)

### Other Validations
- **Name**: Required, 2-50 characters
- **Flower Specialties**: Required, non-empty string
- **Experience**: Required, positive integer
- **Store Location**: Required

## Testing

### Backend Tests
```bash
mvn test
```

### Frontend Tests
```bash
npm test
```

## Deployment

### Backend Deployment
- Supports cloud deployment (AWS, Azure)
- Database-agnostic JPA configuration
- Environment-specific properties

### Frontend Deployment
- Build for production:
  ```bash
  npm run build
  ```
- Deploy `build/` folder to any static hosting service

## Project Structure

```
florist-app/
├── florist-app-backend/
│   ├── src/main/java/com/florist/
│   │   ├── entity/
│   │   ├── repository/
│   │   ├── service/
│   │   ├── controller/
│   │   └── exception/
│   └── resources/
├── florist-app-frontend/
│   ├── src/
│   │   ├── components/
│   │   ├── services/
│   │   └── App.js
│   └── public/
└── README.md
```

## Support
For issues or questions, please check the documentation or create an issue in the repository.

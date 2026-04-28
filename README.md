# Farming Awareness Spring Boot Backend

## Compatible frontend APIs
This backend matches the frontend calls for:
- POST `/api/auth/signup`
- POST `/api/auth/login`
- GET `/api/auth/me`
- GET `/api/questions`
- POST `/api/questions`
- PUT `/api/questions/{id}/answer`
- DELETE `/api/questions/{id}`
- GET `/api/questions/stats`
- GET `/api/users`
- DELETE `/api/users/{id}`

## Import in Spring Tool Suite
1. Open Spring Tool Suite.
2. Click `File -> Import -> Existing Maven Projects`.
3. Select this project folder.
4. Wait for Maven dependencies to download.
5. Create or start MySQL.
6. Update MySQL username/password in `src/main/resources/application.properties`.
7. Run `FarmingAwarenessApplication.java`.

## Database
Database name:
- `farming_awareness_db`

## Default behavior
- Farmers can post questions.
- Experts and admins can answer questions.
- Admins can delete users and questions.
- Public users can view questions and stats.

## Frontend URL allowed by CORS
- `http://localhost:5173`
- `http://localhost:3000`

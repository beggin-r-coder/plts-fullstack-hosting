# PLTS Backend - Product Lifecycle Traceability System

## Overview

This is the Spring Boot backend for the Product Lifecycle Traceability System (PLTS). It provides REST APIs for managing organizations, stakeholders, orders, quality assurance, packaging, transport, retail, defect tracking, and product recalls across the entire product lifecycle.

## Technology Stack

- **Java**: 21
- **Spring Boot**: 3.3.0
- **Spring Security**: JWT-based authentication
- **Spring Data JPA**: Hibernate ORM
- **Database**: H2 (development), PostgreSQL (production)
- **Spring Mail**: OTP and notification emails
- **WebSocket**: Real-time notifications
- **Export**: Apache POI (Excel), OpenPDF (PDF)
- **QR Code**: ZXing
- **API Documentation**: Springdoc OpenAPI (Swagger)
- **Build Tool**: Maven

## Local Development

### Prerequisites

- Java 21 or higher
- Maven 3.8+ (or use the included Maven wrapper)

### Running the Application

1. **Navigate to the backend directory:**
   ```bash
   cd backend/plts
   ```

2. **Configure local environment (optional):**
   Create a `.env` file in the `backend/plts` directory for local SMTP settings:
   ```properties
   SPRING_MAIL_HOST=smtp.gmail.com
   SPRING_MAIL_PORT=587
   SPRING_MAIL_USERNAME=your-email@gmail.com
   SPRING_MAIL_PASSWORD=your-app-password
   MAIL_FROM=your-email@gmail.com
   JWT_SECRET=your-local-jwt-secret-key-minimum-32-characters
   ```

3. **Run the application:**
   ```bash
   ./mvnw spring-boot:run
   ```
   Or using Maven directly:
   ```bash
   mvn spring-boot:run
   ```

4. **Access the application:**
   - API Base URL: `http://localhost:8085`
   - Health Check: `http://localhost:8085/api/health`
   - H2 Console: `http://localhost:8085/h2-console`
   - Swagger UI: `http://localhost:8085/swagger-ui.html`

### Local Database

The application uses H2 in-memory database for local development:
- **URL**: `jdbc:h2:mem:pltsdb`
- **Username**: `sa`
- **Password**: `password`

### Build and Test

```bash
# Clean build
./mvnw clean install

# Run tests
./mvnw test

# Package without tests
./mvnw clean package -DskipTests
```

## Railway Deployment

### Prerequisites

- Railway account
- GitHub repository with this backend code
- PostgreSQL database on Railway

### Step-by-Step Deployment

#### 1. Create Railway Project

1. Log in to [Railway](https://railway.app)
2. Click "New Project" → "Deploy from GitHub repo"
3. Select your repository
4. Railway will detect the Java project

#### 2. Add PostgreSQL Database

1. In your Railway project, click "New Service"
2. Select "Database" → "PostgreSQL"
3. Railway will create a PostgreSQL instance

#### 3. Configure Backend Service

1. Click "New Service" → "GitHub Repo"
2. Select the same repository
3. Set the **Root Directory** to: `backend/plts`
4. Railway will automatically detect the Dockerfile

#### 4. Set Environment Variables

Configure the following environment variables in your Railway backend service:

| Variable | Description | Example | Required |
|----------|-------------|---------|----------|
| `SPRING_PROFILES_ACTIVE` | Active Spring profile | `prod` | Yes |
| `PORT` | Application port (Railway sets this automatically) | Auto-assigned | No |
| `PGHOST` | PostgreSQL host | Railway assigns | Yes |
| `PGPORT` | PostgreSQL port | Railway assigns | Yes |
| `PGDATABASE` | Database name | Railway assigns | Yes |
| `PGUSER` | Database username | Railway assigns | Yes |
| `PGPASSWORD` | Database password | Railway assigns | Yes |
| `SPRING_MAIL_HOST` | SMTP server host | `smtp.gmail.com` | Yes |
| `SPRING_MAIL_PORT` | SMTP server port | `587` | Yes |
| `SPRING_MAIL_USERNAME` | SMTP username | `your-email@gmail.com` | Yes |
| `SPRING_MAIL_PASSWORD` | SMTP password/app password | `your-app-password` | Yes |
| `MAIL_FROM` | From email address | `your-email@gmail.com` | Yes |
| `JWT_SECRET` | JWT signing secret (min 32 chars) | `your-secure-secret-key-32-chars-min` | Yes |
| `FRONTEND_URL` | Vercel frontend URL | `https://your-project.vercel.app` | Yes |

**Important Notes:**
- Railway automatically sets `PGHOST`, `PGPORT`, `PGDATABASE`, `PGUSER`, `PGPASSWORD` for PostgreSQL services
- Use app-specific passwords for Gmail (not your regular password)
- Generate a strong, random JWT_SECRET for production
- Set FRONTEND_URL to your Vercel deployment URL

#### 5. Deploy

1. Click "Deploy" on your backend service
2. Railway will build the Docker image and deploy
3. Monitor the deployment logs for any errors

#### 6. Verify Deployment

1. Once deployed, Railway will provide a public URL
2. Test the health endpoint:
   ```bash
   curl https://your-backend-url.railway.app/api/health
   ```
3. Expected response:
   ```json
   {
     "success": true,
     "message": "Service is healthy",
     "data": {
       "status": "UP",
       "service": "PLTS Backend",
       "timestamp": "2026-08-18T12:00:00",
       "version": "1.0.0"
     }
   }
   ```

#### 7. Configure Vercel Frontend

Update your Angular frontend environment variables to point to the Railway backend:

**Environment Variables for Vercel:**
```bash
API_BASE_URL=https://your-backend-url.railway.app
```

Update your Angular `environment.prod.ts`:
```typescript
export const environment = {
  production: true,
  apiUrl: 'https://your-backend-url.railway.app'
};
```

#### 8. Test Complete Workflow

1. **Test Authentication:**
   - Register an organization
   - Verify OTP
   - Login with OTP
   - Create stakeholders

2. **Test Email OTP:**
   - Ensure emails are received
   - Verify OTP functionality

3. **Test Lifecycle Workflow:**
   - Create an order
   - Assign manufacturer
   - Complete manufacturing
   - Assign QA
   - Complete QA
   - Assign packaging
   - Complete packaging
   - Assign retailer
   - Complete delivery

4. **Test Notifications:**
   - Verify in-app notifications
   - Verify email notifications
   - Test WebSocket connections

## API Documentation

Once the application is running, access the Swagger UI:

- **Local**: `http://localhost:8085/swagger-ui.html`
- **Railway**: `https://your-backend-url.railway.app/swagger-ui.html`

### Main API Endpoints

- **Authentication**: `/api/v1/auth/**`
- **Health**: `/api/health`
- **Orders**: `/api/v1/orders/**`
- **Stakeholders**: `/api/v1/organizations/{orgId}/stakeholders`
- **Analytics**: `/api/v1/analytics/**`
- **Defect Cases**: `/api/v1/defect-cases/**`
- **Recall Cases**: `/api/v1/recall-cases/**`
- **Public Traceability**: `/api/v1/public/**`
- **Notifications**: `/api/v1/notifications/**`

## Database Schema

### Main Entities

- **users**: User accounts and authentication
- **organizations**: Organization profiles
- **stakeholders**: Manufacturer, QA, Packaging, Retailer profiles
- **orders**: Product orders and lifecycle tracking
- **lifecycle_stages**: Order lifecycle stage history
- **otp_tokens**: OTP tokens for authentication
- **notifications**: In-app notifications
- **audit_logs**: System audit trail
- **defect_cases**: Defect tracking and management
- **recall_cases**: Product recall management
- **recall_actions**: Recall action tracking
- **product_batches**: Product batch information

## Security Features

- **JWT Authentication**: Secure token-based authentication
- **BCrypt Password Hashing**: Secure password storage
- **OTP-based Login**: One-time password for stakeholder authentication
- **Role-based Access Control**: ORGANIZATION, MANUFACTURER, QA, PACKAGING_TRANSPORT, RETAILER
- **CORS Configuration**: Restricted to allowed origins
- **Input Validation**: Jakarta Validation annotations
- **SQL Injection Prevention**: JPA/Hibernate parameterized queries

## WebSocket Configuration

The application uses WebSocket for real-time notifications:

- **WebSocket Endpoint**: `/ws`
- **Message Broker**: `/topic`
- **Application Prefix**: `/app`

## File Storage Limitations

**Important**: The current implementation stores file references (URLs) in the database but does not implement persistent file storage. Railway instances are ephemeral and should not be used for permanent file storage.

**Current Implementation:**
- Document URLs are stored as string references
- PDF/Excel exports are generated in-memory
- No persistent file storage implemented

**Future Enhancement Required:**
- Implement S3-compatible storage (AWS S3, Railway Volume, etc.)
- Migrate file storage logic to use cloud storage
- Update document upload/download endpoints

## Logging

The application uses production-safe logging:

- **Application startup**: Logged at INFO level
- **Authentication events**: Logged without sensitive credentials
- **Business operations**: Order creation, lifecycle transitions
- **Errors**: Logged at ERROR level with stack traces
- **Security events**: Authentication failures, access denied

**Never logged:**
- Passwords
- JWT tokens
- OTP values
- JWT secrets
- Database credentials
- Email passwords

## Troubleshooting

### Common Issues

1. **Database Connection Issues:**
   - Verify Railway PostgreSQL environment variables
   - Check that `SPRING_PROFILES_ACTIVE=prod`
   - Review Railway logs for connection errors

2. **Email Delivery Issues:**
   - Verify SMTP credentials
   - Use app-specific passwords for Gmail
   - Check SMTP port and TLS settings
   - Review EmailService logs

3. **CORS Issues:**
   - Verify `FRONTEND_URL` environment variable
   - Check that Vercel URL is correctly configured
   - Review SecurityConfig CORS settings

4. **JWT Authentication Issues:**
   - Verify `JWT_SECRET` is set and ≥32 characters
   - Check token expiration time
   - Review JwtUtils logs for validation errors

5. **WebSocket Connection Issues:**
   - Verify frontend URL in WebSocketConfig
   - Check that CORS allows WebSocket connections
   - Review browser console for WebSocket errors

## Development Profiles

### Development Profile (`application-dev.yml`)

- **Database**: H2 in-memory
- **H2 Console**: Enabled at `/h2-console`
- **DDL Auto**: Update schema automatically
- **Port**: 8085 (default)

### Production Profile (`application-prod.yml`)

- **Database**: PostgreSQL
- **H2 Console**: Disabled
- **DDL Auto**: Update schema automatically
- **Port**: Railway-provided PORT variable

## Testing

### Run Tests

```bash
./mvnw test
```

### Test Coverage

Key test areas:
- Authentication flow (organization registration, OTP, login)
- Stakeholder creation and management
- Order lifecycle transitions
- JWT token generation and validation
- Email service integration
- Database operations
- API endpoint validation

## Monitoring

### Health Check

- **Endpoint**: `/api/health`
- **Actuator**: `/actuator/health` (if enabled)
- **Response**: JSON with service status

### Application Logs

Access logs through:
- Railway dashboard (deployment logs)
- Application logging (configured for production safety)

## Support

For issues or questions:
- Check Railway deployment logs
- Review application logs
- Verify environment variables
- Test API endpoints via Swagger UI
- Check CORS and security configuration

## License

Enterprise License - See project documentation for details.

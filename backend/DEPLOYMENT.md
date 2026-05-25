# Deployment Guide

## Local Development

### Backend
```bash
mvn clean install -DskipTests
mvn spring-boot:run
```

### Frontend
```bash
cd frontend
npm install
npm run dev
```

## Docker Deployment

### Build and Run
```bash
docker-compose up --build
```

### Access
- Frontend: http://localhost:3000
- Backend: http://localhost:8080/api

## Production Deployment

### Backend JAR
```bash
mvn clean package -DskipTests
java -jar target/rule-engine-1.0.0.jar
```

### Frontend Build
```bash
cd frontend
npm run build
# Deploy dist/ folder to your web server
```

## Environment Variables

### Backend (application.properties)
```properties
server.port=8080
spring.datasource.url=jdbc:postgresql://localhost:5432/ruleenginedb
spring.datasource.username=ruleengine
spring.datasource.password=your-password
```

### Frontend (.env)
```
VITE_API_URL=http://localhost:8080/api
```

## AWS Deployment

### Elastic Beanstalk
```bash
eb init
eb create production
eb deploy
```

### RDS Setup
- Engine: PostgreSQL
- Version: 15.x
- Instance: db.t3.micro

## Kubernetes

```bash
kubectl apply -f deployment.yaml
kubectl apply -f service.yaml
kubectl apply -f postgres-pvc.yaml
```

## CI/CD Pipeline

GitHub Actions workflow included in `.github/workflows/ci-cd.yml`

## Monitoring

- Application Insights
- CloudWatch (AWS)
- New Relic
- DataDog

## Database Backups

```bash
# PostgreSQL backup
pg_dump -U ruleengine ruleenginedb > backup.sql

# Restore
psql -U ruleengine ruleenginedb < backup.sql
```

## SSL/TLS Configuration

### Let's Encrypt with Nginx
```bash
sudo certbot certonly --standalone -d yourdomain.com
```

Update nginx.conf with SSL certificates.

## Performance Optimization

1. Enable query caching
2. Add database indexes
3. Implement Redis for session storage
4. CDN for static assets
5. Gzip compression

## Troubleshooting

### Port Already in Use
```bash
# Find process using port
lsof -i :8080
# Kill process
kill -9 <PID>
```

### Database Connection Issues
```bash
# Test connection
psql -h localhost -U ruleengine -d ruleenginedb
```

### Frontend Build Issues
```bash
rm -rf node_modules package-lock.json
npm install
npm run build
```

## Support

For deployment issues, check logs:
- Backend: `mvn clean install -DskipTests && mvn spring-boot:run`
- Frontend: `npm run dev`
- Docker: `docker-compose logs -f`

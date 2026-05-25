# Contributing Guide

## Getting Started

1. Fork the repository
2. Clone your fork: `git clone https://github.com/YOUR_USERNAME/rule-engine-vue.git`
3. Create a feature branch: `git checkout -b feature/your-feature`
4. Make your changes
5. Push to your fork: `git push origin feature/your-feature`
6. Create a Pull Request

## Development Setup

### Prerequisites
- Java 17+
- Maven 3.6+
- Node.js 18+
- npm 9+

### Local Setup
```bash
# Clone repository
git clone https://github.com/YOUR_USERNAME/rule-engine-vue.git
cd rule-engine-vue

# Backend setup
mvn clean install -DskipTests

# Frontend setup
cd frontend
npm install
```

## Development Workflow

### Backend Development
```bash
# Build
mvn clean package -DskipTests

# Run tests
mvn test

# Run application
mvn spring-boot:run
```

### Frontend Development
```bash
cd frontend

# Start dev server with hot reload
npm run dev

# Build for production
npm run build

# Preview production build
npm run preview
```

## Code Style

### Java
- Follow Google Java Style Guide
- Use meaningful variable names
- Add JavaDoc comments for public methods
- Keep methods focused and concise

### Vue.js
- Use Composition API with `<script setup>`
- Follow Vue 3 best practices
- Add comments for complex logic
- Use TypeScript or JSDoc for type hints

### CSS
- Use Tailwind CSS utilities
- Follow mobile-first approach
- Maintain consistency with existing styles

## Commit Messages

Format: `<type>(<scope>): <subject>`

Types:
- `feat`: New feature
- `fix`: Bug fix
- `docs`: Documentation
- `style`: Style changes
- `refactor`: Code refactoring
- `test`: Test additions
- `chore`: Maintenance

Examples:
```
feat(rules): add batch evaluation endpoint
fix(service): handle null values in expression
docs(api): update SpEL examples
test(controller): add integration tests
```

## Testing

### Backend
```bash
mvn test
mvn test -Dtest=RuleServiceTest
```

### Frontend
Manual testing in browser at http://localhost:5173

### API Testing
```bash
curl http://localhost:8080/api/rules/health
curl -X GET http://localhost:8080/api/rules
```

## Pull Request Process

1. Update README.md with any new features
2. Ensure all tests pass
3. Add tests for new functionality
4. Update documentation
5. Follow commit message format
6. Create PR with clear description
7. Link related issues

## Code Review Checklist

- [ ] Code follows style guidelines
- [ ] Tests added/updated
- [ ] Documentation updated
- [ ] No breaking changes
- [ ] Performance impact considered
- [ ] Security implications reviewed

## Release Process

1. Update version in pom.xml
2. Update version in frontend/package.json
3. Update CHANGELOG.md
4. Create release branch
5. Tag release: `git tag v1.0.0`
6. Create GitHub release

## Reporting Issues

Include:
- Clear description
- Steps to reproduce
- Expected vs actual behavior
- Environment details
- Error logs/screenshots

## Questions?

Open an issue or contact maintainers.

## License

By contributing, you agree your contributions are licensed under MIT License.

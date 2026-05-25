# API Examples

Complete API documentation with examples using curl.

## Base URL
```
http://localhost:8080/api/rules
```

## Authentication
Currently no authentication required. (Add in future versions)

## Response Format
All responses are JSON format with standard HTTP status codes.

## Endpoints

### 1. Get All Rules
```bash
curl -X GET http://localhost:8080/api/rules \
  -H "Content-Type: application/json"
```

**Response:**
```json
[
  {
    "id": 1,
    "name": "High Value Order",
    "description": "Apply discount for orders > 10000",
    "condition": "#orderAmount > 10000",
    "action": "\"Apply 20% discount\"",
    "priority": 1,
    "status": "ACTIVE",
    "executionCount": 5,
    "createdAt": "2024-01-15T10:30:00",
    "updatedAt": "2024-01-15T10:30:00"
  }
]
```

### 2. Create Rule
```bash
curl -X POST http://localhost:8080/api/rules \
  -H "Content-Type: application/json" \
  -d '{
    "name": "High Value Order",
    "description": "Apply discount for orders > 10000",
    "condition": "#orderAmount > 10000",
    "action": "\"Apply 20% discount\"",
    "priority": 1,
    "status": "ACTIVE"
  }'
```

### 3. Get Rule by ID
```bash
curl -X GET http://localhost:8080/api/rules/1 \
  -H "Content-Type: application/json"
```

### 4. Update Rule
```bash
curl -X PUT http://localhost:8080/api/rules/1 \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Updated Rule",
    "description": "Updated description",
    "condition": "#orderAmount > 5000",
    "action": "\"Apply 15% discount\"",
    "priority": 2,
    "status": "ACTIVE"
  }'
```

### 5. Delete Rule
```bash
curl -X DELETE http://localhost:8080/api/rules/1 \
  -H "Content-Type: application/json"
```

### 6. Get Active Rules
```bash
curl -X GET http://localhost:8080/api/rules/active \
  -H "Content-Type: application/json"
```

### 7. Get Rules by Status
```bash
curl -X GET http://localhost:8080/api/rules/status/ACTIVE \
  -H "Content-Type: application/json"
```

### 8. Search Rules
```bash
curl -X GET "http://localhost:8080/api/rules/search?keyword=discount" \
  -H "Content-Type: application/json"
```

### 9. Toggle Rule Status
```bash
curl -X PATCH http://localhost:8080/api/rules/1/toggle \
  -H "Content-Type: application/json"
```

### 10. Evaluate Single Rule
```bash
curl -X POST http://localhost:8080/api/rules/evaluate \
  -H "Content-Type: application/json" \
  -d '{
    "ruleId": 1,
    "context": {
      "orderAmount": 15000,
      "customerType": "premium"
    }
  }'
```

**Response:**
```json
{
  "ruleId": 1,
  "ruleName": "High Value Order",
  "conditionMet": true,
  "actionResult": "Apply 20% discount",
  "executionTimeMs": 5,
  "success": true
}
```

### 11. Evaluate All Rules
```bash
curl -X POST http://localhost:8080/api/rules/evaluate-all \
  -H "Content-Type: application/json" \
  -d '{
    "context": {
      "orderAmount": 15000,
      "customerType": "premium",
      "isNewCustomer": false
    }
  }'
```

### 12. Health Check
```bash
curl -X GET http://localhost:8080/api/rules/health \
  -H "Content-Type: application/json"
```

## SpEL Examples

### Conditions

```spel
# Numeric comparison
#amount > 1000
#quantity >= 5
#price < 100

# String comparison
#status == 'ACTIVE'
#name.contains('discount')
#description.startsWith('High')

# Boolean logic
#amount > 1000 AND #verified == true
#status == 'ACTIVE' OR #status == 'PENDING'

# List operations
#items.size() > 3
#tags.contains('urgent')

# Null checks
#email != null
#phone == null

# Complex expressions
(#amount > 1000 AND #customerType == 'premium') OR (#newCustomer == true AND #amount > 500)
```

### Actions

```spel
# String values
'Apply 20% discount'
'Email customer notification'

# Math operations
#amount * 0.8
#price + #tax

# String concatenation
'Customer: ' + #customerName
'Order #' + #orderId + ' processed'

# Ternary operator
#amount > 1000 ? 'Premium' : 'Standard'

# List operations
T(java.util.Arrays).asList('tag1', 'tag2')
```

## Error Responses

### 400 Bad Request
```json
{
  "status": 400,
  "message": "Validation error",
  "errors": {
    "name": "Rule name is required"
  }
}
```

### 404 Not Found
```json
{
  "status": 404,
  "message": "Rule not found with ID: 999"
}
```

### 500 Internal Server Error
```json
{
  "status": 500,
  "message": "Internal server error",
  "details": "Error details..."
}
```

## Rate Limiting
Currently no rate limiting. (To be added in future versions)

## Pagination
Currently not supported. (To be added in future versions)

## Versioning
Current API version: 1.0.0
No versioning in URL yet.

## Tips

1. Use `-v` flag to see response headers
   ```bash
   curl -v http://localhost:8080/api/rules
   ```

2. Use `jq` for pretty JSON output
   ```bash
   curl http://localhost:8080/api/rules | jq
   ```

3. Use environment variables for URLs
   ```bash
   API_URL="http://localhost:8080/api/rules"
   curl $API_URL
   ```

4. Test expressions before creating rules
   Use the Rule Evaluator UI or test endpoint

## Postman Collection

Import this collection into Postman:
```json
{
  "info": {
    "name": "Rule Engine API",
    "version": "1.0.0"
  },
  "item": [
    {
      "name": "Get All Rules",
      "request": {
        "method": "GET",
        "url": "http://localhost:8080/api/rules"
      }
    }
  ]
}
```

## Support
For API questions, refer to README.md and inline code documentation.

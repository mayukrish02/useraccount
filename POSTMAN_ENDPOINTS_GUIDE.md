# Postman API Endpoints Guide

## Base URL
```
http://localhost:8080
```

---

## POST Endpoints

### 1. Create User Account
**Endpoint:** `POST /api/users`

**Headers:**
```
Content-Type: application/json
```

**JSON Body:**
```json
{
  "username": "john_doe",
  "email": "john.doe@example.com"
}
```

**Example Response (200 OK):**
```json
{
  "id": 1,
  "username": "john_doe",
  "email": "john.doe@example.com"
}
```

---

### 2. Create Profile
**Endpoint:** `POST /api/profiles`

**Headers:**
```
Content-Type: application/json
```

**JSON Body:**
```json
{
  "name": "John Doe",
  "firstName": "John",
  "lastName": "Doe",
  "address": "123 Main Street, City, State",
  "dob": "1990-01-15",
  "gender": "Male"
}
```

**Example Response (201 Created):**
```json
{
  "id": 1,
  "name": "John Doe",
  "firstName": "John",
  "lastName": "Doe",
  "address": "123 Main Street, City, State",
  "dob": "1990-01-15",
  "gender": "Male"
}
```

---

### 3. Create Role
**Endpoint:** `POST /api/roles`

**Headers:**
```
Content-Type: application/json
```

**JSON Body:**
```json
{
  "name": "Admin",
  "roleName": "Admin"
}
```

**OR (both name and roleName should be same or one can be used):**
```json
{
  "name": "Manager"
}
```

**Example Response (201 Created):**
```json
{
  "id": 1,
  "name": "Admin",
  "roleName": "Admin"
}
```

---

### 4. Create User Role Mapping
**Endpoint:** `POST /api/userRoleMappings`

**Headers:**
```
Content-Type: application/json
```

**JSON Body:**
```json
{
  "userId": 1,
  "roleId": 1
}
```

**OR (using nested objects):**
```json
{
  "user": {
    "id": 1
  },
  "role": {
    "id": 1
  }
}
```

**Example Response (201 Created):**
```json
{
  "id": 1,
  "userId": 1,
  "roleId": 1
}
```

---

## PUT Endpoints

### 1. Update Profile
**Endpoint:** `PUT /api/profiles/{id}`

**Example:** `PUT /api/profiles/1`

**Headers:**
```
Content-Type: application/json
```

**JSON Body:**
```json
{
  "name": "Jane Doe",
  "firstName": "Jane",
  "lastName": "Doe",
  "address": "456 Oak Avenue, New City, State",
  "dob": "1992-05-20",
  "gender": "Female"
}
```

**Example Response (200 OK):**
```json
{
  "id": 1,
  "name": "Jane Doe",
  "firstName": "Jane",
  "lastName": "Doe",
  "address": "456 Oak Avenue, New City, State",
  "dob": "1992-05-20",
  "gender": "Female"
}
```

**Note:** If profile with given ID doesn't exist, returns 404 Not Found

---

### 2. Update Role
**Endpoint:** `PUT /api/roles/{id}`

**Example:** `PUT /api/roles/1`

**Headers:**
```
Content-Type: application/json
```

**JSON Body:**
```json
{
  "name": "Super Admin",
  "roleName": "Super Admin"
}
```

**OR:**
```json
{
  "name": "Editor"
}
```

**Example Response (200 OK):**
```json
{
  "id": 1,
  "name": "Super Admin",
  "roleName": "Super Admin"
}
```

**Note:** If role with given ID doesn't exist, returns 404 Not Found

---

### 3. Update User Role Mapping
**Endpoint:** `PUT /api/userRoleMappings/{id}`

**Example:** `PUT /api/userRoleMappings/1`

**Headers:**
```
Content-Type: application/json
```

**JSON Body:**
```json
{
  "userId": 2,
  "roleId": 2
}
```

**OR (using nested objects):**
```json
{
  "user": {
    "id": 2
  },
  "role": {
    "id": 2
  }
}
```

**Example Response (200 OK):**
```json
{
  "id": 1,
  "userId": 2,
  "roleId": 2
}
```

**Note:** If mapping with given ID doesn't exist, returns 404 Not Found

---

## Additional GET Endpoints (for testing)

### Profiles
- `GET /api/profiles` - Get all profiles
- `GET /api/profiles/{id}` - Get profile by ID
- `GET /api/profiles/name/{name}` - Get profile by name
- `GET /api/profiles/search/{name}/{address}` - Search profiles

### Roles
- `GET /api/roles` - Get all roles (paginated, default 5 per page)
- `GET /api/roles/{id}` - Get role by ID
- `GET /api/roles/page/{page}/{size}?sortBy=name` - Get paginated roles

### User Role Mappings
- `GET /api/userRoleMappings` - Get all mappings
- `GET /api/userRoleMappings/{id}` - Get mapping by ID
- `GET /api/userRoleMappings/user/{userId}` - Get mappings by user ID
- `GET /api/userRoleMappings/user/{userId}/role/{roleId}` - Get specific mapping

---

## Testing Workflow

### Recommended Testing Order:

1. **Create a User Account**
   ```
   POST /api/users
   ```
   Save the returned `id` for later use.

2. **Create a Role**
   ```
   POST /api/roles
   ```
   Save the returned `id` for later use.

3. **Create a Profile**
   ```
   POST /api/profiles
   ```
   Save the returned `id` for later use.

4. **Create a User Role Mapping**
   ```
   POST /api/userRoleMappings
   ```
   Use the `userId` and `roleId` from steps 1 and 2.
   Save the returned `id` for later use.

5. **Update the Profile**
   ```
   PUT /api/profiles/{id}
   ```
   Use the `id` from step 3.

6. **Update the Role**
   ```
   PUT /api/roles/{id}
   ```
   Use the `id` from step 2.

7. **Update the User Role Mapping**
   ```
   PUT /api/userRoleMappings/{id}
   ```
   Use the `id` from step 4.

---

## Common Issues

1. **404 Not Found**: Make sure the ID exists in the database before updating
2. **Database Connection**: Ensure MySQL is running on localhost with:
   - Database: `appdb`
   - Username: `root`
   - Password: `examly`
3. **Port Already in Use**: Change `server.port` in `application.properties` if 8080 is occupied




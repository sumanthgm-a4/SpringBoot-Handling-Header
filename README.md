# 📩 Handling HTTP Headers in Spring Boot

This section demonstrates different ways to **read, validate, and set HTTP headers** in Spring Boot controllers.

---

## 1️⃣ Reading a Specific Header (Most Common Way)

**Endpoint:** `/method1`

- Uses `@RequestHeader`
- Reads a specific header: `User-Agent-X`
- Injects the header value directly into a method parameter
- Returns the header value in the response

👉 Best practice for simple header extraction.

---

## 2️⃣ Optional Header & Default Value

**Endpoint:** `/method2`

- Reads header: `X-Request-Id`
- `required = false` → If header is missing, value becomes `null`
- `defaultValue = "N/A"` → If header is missing, default value is used instead

👉 Useful when headers are optional but may still be needed.

---

## 3️⃣ Reading All Headers

**Endpoint:** `/method3`

- Injects all request headers at once
- Gives access to the complete headers collection
- Returns all headers as a string

👉 Good for debugging or logging incoming requests.

---

## 4️⃣ Low-Level Header Access

**Endpoint:** `/method4`

- Uses `HttpServletRequest`
- Manually retrieves a header (e.g., `Authorization`)
- More control, but more verbose

👉 Used when deeper servlet-level access is required.

---

## 5️⃣ Adding Headers in the Response

**Endpoint:** `/method5`

- Uses `ResponseEntity`
- Adds a custom response header: `Custom-Header`
- Sends a response body along with the header

👉 Clean way to modify response headers.

---

## 6️⃣ Restricting Endpoint Based on Header

**Endpoint:** `/method6`

- Uses a header condition in the mapping
- Endpoint only works if:
  
  `X-API-VERSION=1`

- If header is missing or value doesn’t match → request is rejected

👉 Useful for API versioning and feature gating.

---

## ✅ Summary

| Method   | Purpose |
|-----------|----------|
| method1 | Read a required header |
| method2 | Optional or default header |
| method3 | Access all headers |
| method4 | Low-level manual access |
| method5 | Add response headers |
| method6 | Restrict endpoint by header |

---

Spring Boot makes header handling clean, flexible, and powerful — from simple extraction to full request validation.
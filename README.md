# FilaVirtual API (Kotlin + Spring Boot + PostgreSQL)

API REST desarrollada con **Kotlin + Spring Boot** y persistencia en **PostgreSQL** usando **Docker Compose**.

---

## ✅ 1) Levantar la Base de Datos (Docker Compose)

En la raíz del proyecto ejecutar:

```bash
docker compose up -d

Verificar que el contenedor esté corriendo:
docker ps


2) Ejecutar la aplicación
En la raíz del proyecto ejecutar:
./gradlew bootRun
La API corre en:
✅ http://localhost:4000


3) Endpoints principales (para probar rápido)
📌 Products
POST http://localhost:4000/api/products
GET http://localhost:4000/api/products

📌 Orders (CRUD)
POST http://localhost:4000/api/orders
GET http://localhost:4000/api/orders
GET http://localhost:4000/api/orders/{id}
PUT http://localhost:4000/api/orders/{id}
DELETE http://localhost:4000/api/orders/{id}

📌 Relaciones (mínimo 2)
POST http://localhost:4000/api/orders/{orderId}/items
GET http://localhost:4000/api/orders/{orderId}/items


4) Correr tests
Ejecutar:
./gradlew test


5) Ver coverage (JaCoCo)
Generar el reporte:
./gradlew jacocoTestReport

Abrir el reporte en el navegador:
build/reports/jacoco/test/html/index.html


6) Postman Collection (cómo importar y probar endpoints)
La colección está incluida en el repositorio en:
📌 postman/postman_collection.json

✅ Importar en Postman
Abrir Postman
Click en Import
Seleccionar el archivo: postman/postman_collection.json
Ejecutar los endpoints desde la colección

Base URL usada en los requests:
✅ http://localhost:4000

⚠️ Importante: los endpoints están bajo /api/...
Ejemplo: http://localhost:4000/api/orders
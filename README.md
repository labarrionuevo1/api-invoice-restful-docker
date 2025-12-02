# Invoice API – RESTful Service with Spring Boot & Docker

Este proyecto implementa una API RESTful para la gestión de facturas (Invoice) utilizando **Java 17**, **Spring Boot**, **MySQL 8** y **Docker**, cumpliendo con los lineamientos solicitados del proyecto académico: CRUD completo, contenedorización profesional, pruebas con Postman, publicación en Docker Hub y control de versiones en GitHub.

---

## 1. Tecnologías Utilizadas
- Java 17
- Spring Boot 3
- Maven
- MySQL 8 (Docker)
- Docker Engine
- Postman
- Git & GitHub

---

## 2. Estructura del Proyecto

```
invoice-api/
├── Dockerfile
├── pom.xml
├── README.md
├── postman/
│   └── Invoice API.postman_collection.json
└── src/
    ├── main/
    │   ├── java/com/espe/invoice/
    │   │   ├── controller/
    │   │   ├── model/
    │   │   ├── repository/
    │   │   ├── service/
    │   │   └── exception/
    │   └── resources/
    │       └── application.properties
    └── test/
```

---

## 3. Ejecución Local (sin Docker)

### 3.1 Compilar y empaquetar
```
mvn clean
mvn package
```

### 3.2 Ejecutar la API localmente
```
mvn spring-boot:run
```

**URL base local:**
```
http://localhost:8080
```

---

## 4. Base de Datos MySQL en Docker

### 4.1 Crear contenedor MySQL
```
docker run -d --name mysql-invoice   -e MYSQL_ROOT_PASSWORD=admin123   -e MYSQL_DATABASE=invoicedb   -e MYSQL_USER=AppRoot   -e MYSQL_PASSWORD=abcd   -p 3307:3306   mysql:8.0
```

### 4.2 Verificar estado
```
docker ps
docker logs -f mysql-invoice
```

---

## 5. Contenerización de la API

### 5.1 Dockerfile utilizado
```dockerfile
FROM openjdk:17.0.2
WORKDIR /app
COPY target/*.jar invoice-api.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "invoice-api.jar"]
```

### 5.2 Construir la imagen Docker
```
mvn clean package
docker build -t invoice-api:1.0 .
```

### 5.3 Crear red Docker
```
docker network create invoice-net
```

### 5.4 Conectar MySQL a la red
```
docker network connect invoice-net mysql-invoice
```

### 5.5 Ejecutar la API en contenedor Docker
```
docker run -d --name invoice-api   --network invoice-net   -p 8002:8080   -e SPRING_DATASOURCE_URL=jdbc:mysql://mysql-invoice:3306/invoicedb   -e SPRING_DATASOURCE_USERNAME=AppRoot   -e SPRING_DATASOURCE_PASSWORD=abcd   invoice-api:1.0
```

### 5.6 Ver logs del contenedor
```
docker logs -f invoice-api
```

---

## 6. Endpoints REST

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | /api/invoices | Listar todas las facturas |
| GET | /api/invoices/{id} | Obtener factura por ID |
| POST | /api/invoices | Crear factura |
| PUT | /api/invoices/{id} | Actualizar factura |
| DELETE | /api/invoices/{id} | Eliminar factura |

---

## 7. Pruebas con Postman

La colección se encuentra en:
```
postman/Invoice API.postman_collection.json
```

Ejemplo de factura válida:

```json
{
  "invoiceNumber": "FAC-001",
  "date": "2025-12-01",
  "customerName": "Cliente Dockerizado",
  "totalAmount": 150.75,
  "status": "PENDING"
}
```

---

## 8. Publicación en Docker Hub

### 8.1 Iniciar sesión
```
docker login
```

### 8.2 Etiquetar la imagen
```
docker image tag invoice-api:1.0 leninb21/invoice-api:1.0
```

### 8.3 Subir la imagen
```
docker push leninb21/invoice-api:1.0
```

---

## 9. Versionamiento con Git y GitHub

### 9.1 Inicializar Git
```
git init
```

### 9.2 Agregar todos los archivos
```
git add .
```

### 9.3 Commit inicial
```
git commit -m "Initial commit: Invoice API RESTful + Docker"
```

### 9.4 Enlazar con GitHub
```
git remote add origin https://github.com/labarrionuevo1/api-invoice-restful-docker.git
git branch -M main
git push -u origin main
```

---

## 10. Futuras Mejoras
- Swagger/OpenAPI  
- JWT Authentication  
- Validaciones avanzadas  
- Manejo de excepciones personalizado  
- CI/CD  

---

## 11. Información del Proyecto
Autor: **Lenin Barrionuevo**  
GitHub: https://github.com/labarrionuevo1/api-invoice-restful-docker  
Docker Hub: https://hub.docker.com/r/leninb21/invoice-api  


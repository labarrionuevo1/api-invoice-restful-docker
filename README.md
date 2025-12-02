# API Invoice RESTful – Spring Boot + Docker

Este proyecto implementa una API RESTful para la entidad Invoice, utilizando Java 17, Spring Boot y MySQL desplegado en Docker.

## Pasos básicos

1. Compilar el proyecto:
   mvn clean package

2. Construir la imagen Docker:
   docker build -t invoice-api:1.0 .

3. Ejecutar el contenedor (ejemplo):
   docker run -d --name invoice-api -p 8080:8080 invoice-api:1.0

La API expone los endpoints bajo el prefijo /api/invoices.

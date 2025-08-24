# Prueba Tecnica Sofka — Microservicios (Clientes/Personas) & (Cuentas/Movimientos)

Arquitectura **Hexagonal**, 2 microservicios, comunicacion **asincrona** via RabbitMQ, BD relacional PostgreSQL, Docker, Swagger, pruebas unitarias e integracion. Cumple F1–F7 del enunciado.
Requisitos tomados del PDF: endpoints `/clientes`, `/cuentas`, `/movimientos`, reporte `/reportes` con rango de fechas y cliente; mensajes de error “**Saldo no disponible**”; Postman v9.13.2; despliegue en Docker; pruebas minimas.  

## Como levantar todo
```
docker compose build --no-cache
docker compose up -d
```
- **ms-clientes** → `http://localhost:8081` (Swagger: `/swagger-ui.html`)
- **ms-cuentas** → `http://localhost:8082` (Swagger: `/swagger-ui.html`)
- RabbitMQ UI: `http://localhost:15672` (user: guest/guest)
- PostgreSQL: `localhost:5432` (dbs: `clientesdb` y `cuentasdb`, user/pass: `sofka/sofka`)

## Postman (v9.13.2)
Importar `Sofka-Microservicios.postman_collection.json`.

## Scripts
- `BaseDatos.sql`: Esquema guia solicitado.


## Acerca de pruebas incluidas
- Se incluyo prueba unitaria de endpoint **/cuentas** en `CuentaControllerTest.java` para cumplir con minimo 2 pruebas.
- Se incluyo prueba de integracion.

## Acerca del archivo readme
- No se utilizaron tildes o simbolos especiales para evitar vista ilegible del archivo en el repositorio con simbolos raros.

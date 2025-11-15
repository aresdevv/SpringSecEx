# SpringSecEx - Docker Setup

Este proyecto usa Docker Compose solo para la base de datos PostgreSQL.

## Prerrequisitos
- Docker y Docker Compose instalados

## Comandos

### Iniciar la base de datos
```bash
docker-compose up -d
```

### Verificar que está corriendo
```bash
docker-compose ps
```

### Ver logs de la base de datos
```bash
docker-compose logs -f
```

### Parar la base de datos
```bash
docker-compose down
```

### Parar y eliminar los datos (CUIDADO: borra todo)
```bash
docker-compose down -v
```

### Conectarse manualmente a PostgreSQL
```bash
docker-compose exec postgres psql -U postgres -d springsecex_db
```

## Ejecutar la aplicación

La aplicación se ejecuta FUERA de Docker:

```bash
./mvnw spring-boot:run
```

La aplicación se conectará automáticamente a PostgreSQL en `localhost:5432`.

## Configuración

- **Base de datos**: springsecex_db
- **Usuario**: postgres
- **Contraseña**: postgres
- **Puerto**: 5432
- **Datos persistentes**: Los datos se guardan en el volumen `postgres-data`

# SpringSecEx - Docker Setup

Este proyecto usa Docker Compose para la base de datos PostgreSQL con **inicio automático**.

## 🚀 Inicio Rápido (Automático)

Gracias a `spring-boot-docker-compose`, simplemente ejecuta:

```bash
./mvnw spring-boot:run
```

**¡Eso es todo!** Spring Boot automáticamente:
- ✅ Detecta el archivo `docker-compose.yml`
- ✅ Inicia el contenedor de PostgreSQL
- ✅ Espera a que la base de datos esté lista (healthcheck)
- ✅ Se conecta a la base de datos
- ✅ Detiene el contenedor cuando cierras la aplicación

## Prerrequisitos
- Docker y Docker Compose instalados
- Maven (o usar el wrapper `./mvnw`)

## 🔧 Modo Manual (Opcional)

Si prefieres controlar Docker manualmente, puedes deshabilitar el inicio automático:

### Deshabilitar inicio automático
Agrega esto a `application.properties`:
```properties
spring.docker.compose.enabled=false
```

### Iniciar la base de datos manualmente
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

## ⚙️ Configuración de la Base de Datos

- **Base de datos**: springsecex_db
- **Usuario**: postgres
- **Contraseña**: postgres
- **Puerto**: 5432 (expuesto en localhost)
- **Imagen**: PostgreSQL 15
- **Datos persistentes**: Volumen `postgres-data`

## 🎯 Comportamiento del Inicio Automático

### Al ejecutar `./mvnw spring-boot:run`:
1. Spring Boot busca `docker-compose.yml` en la raíz del proyecto
2. Ejecuta `docker compose up -d` automáticamente
3. Espera a que el healthcheck de PostgreSQL pase
4. Configura la conexión automáticamente usando las credenciales del compose
5. Inicia la aplicación conectada a la base de datos

### Al detener la aplicación (Ctrl+C):
- Por defecto, los contenedores **permanecen ejecutándose**
- Esto es útil para no perder datos entre reinicios

### Para detener contenedores automáticamente al cerrar:
Agrega a `application.properties`:
```properties
spring.docker.compose.lifecycle-management=start-and-stop
```

Opciones disponibles:
- `start-only` (por defecto) - Solo inicia, no detiene
- `start-and-stop` - Inicia y detiene los contenedores
- `none` - No hace nada (equivale a `spring.docker.compose.enabled=false`)

## 🐛 Solución de Problemas

### Error: "Cannot connect to Docker daemon"
- Asegúrate de que Docker Desktop esté ejecutándose
- En Windows: Verifica que Docker Desktop esté iniciado

### Error: "Port 5432 is already allocated"
- Ya tienes PostgreSQL corriendo (local o en Docker)
- Detén el otro PostgreSQL o cambia el puerto en `docker-compose.yml`

### Ver qué está pasando con Docker
```bash
docker ps
docker-compose logs
```

### Limpiar todo y empezar de nuevo
```bash
docker-compose down -v
./mvnw clean spring-boot:run
```

## 📝 Notas

- Los datos de PostgreSQL persisten en el volumen `postgres-data` incluso si detienes los contenedores
- Para desarrollo, el modo automático es más conveniente
- Para producción, usa configuraciones explícitas y no dependas del docker-compose local
- El módulo `spring-boot-docker-compose` solo se activa en desarrollo (scope runtime, optional)
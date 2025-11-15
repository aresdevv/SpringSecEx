# SpringSecEx - Spring Security Example

Proyecto de ejemplo para aprender Spring Security con autenticación basada en base de datos PostgreSQL.

## Tecnologías

- Spring Boot 3.5.7
- Spring Security
- Spring Data JPA
- PostgreSQL
- BCrypt (cifrado de contraseñas)
- Java 21

## Configuración

### 1. Base de Datos

Asegúrate de tener PostgreSQL corriendo y ejecuta:

```bash
psql -U postgres -h localhost -f database-setup.sql
```

### 2. Insertar Usuarios de Prueba

```bash
psql -U postgres -h localhost -f insert-test-users.sql
```

### 3. Ejecutar la Aplicación

```bash
./mvnw spring-boot:run
```

## Usuarios de Prueba

| Username | Password | Contraseña Cifrada (BCrypt) |
|----------|----------|----------------------------|
| ares | ares123 | $2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy |
| juan | password | $2a$10$8cjz47bjbR4Mn8GMg9IZx.vyjhLXR/SKKMSZ9.mP0E1eWdw3Vkp4q |
| maria | maria123 | $2a$10$DOwGGHRtQVvGGpHyNlr3k.hBN0.wvXgzXgwxLtHIpPv7aY4H.cLBG |

## Endpoints

- `GET /` - Página principal (requiere autenticación)
- `GET /students` - Lista de estudiantes (requiere autenticación)

## Probar la Aplicación

### Con Form Login (Navegador)

1. Abre tu navegador en `http://localhost:8080`
2. Te redirigirá a `/login`
3. Ingresa usuario: `ares` y contraseña: `ares123`
4. Accederás a la página principal

### Con HTTP Basic (cURL o Postman)

```bash
# Probar endpoint raíz
curl -u ares:ares123 http://localhost:8080/

# Probar endpoint de estudiantes
curl -u juan:password http://localhost:8080/students
```

## Arquitectura de Seguridad

### Flujo de Autenticación

```
1. Usuario envía credenciales (username/password)
         ↓
2. SecurityFilterChain intercepta la petición
         ↓
3. AuthenticationProvider (DaoAuthenticationProvider)
         ↓
4. UserDetailsService (MyUserDetailsService) → Busca en PostgreSQL
         ↓
5. PasswordEncoder (BCrypt) → Compara contraseñas
         ↓
6. Si coincide → Usuario autenticado ✓
   Si no → BadCredentialsException ✗
```

### Componentes Principales

#### 1. SecurityConfig (`config/SecurityConfig.java`)
- Configura la cadena de filtros de seguridad
- Define las reglas de autorización
- Configura Form Login y HTTP Basic
- Registra el AuthenticationProvider

#### 2. MyUserDetailsService (`service/MyUserDetailsService.java`)
- Implementa `UserDetailsService`
- Carga usuarios desde PostgreSQL
- Retorna `UserPrincipal` (adaptador a `UserDetails`)

#### 3. UserPrincipal (`model/UserPrincipal.java`)
- Adaptador entre entidad `User` y `UserDetails` de Spring Security
- Define autoridades/roles del usuario
- Implementa validaciones de cuenta (expirada, bloqueada, etc.)

#### 4. AuthenticationProvider Bean
```java
@Bean
public AuthenticationProvider authenticationProvider() {
    DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
    provider.setUserDetailsService(userDetailsService);
    provider.setPasswordEncoder(passwordEncoder());
    return provider;
}
```

### Configuración de Base de Datos

En `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/springsecex_db
spring.datasource.username=postgres
spring.datasource.password=postgres
spring.jpa.hibernate.ddl-auto=update
```

## Generar Nuevas Contraseñas BCrypt

Si necesitas crear nuevos usuarios, genera contraseñas cifradas:

```java
BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
String encoded = encoder.encode("tucontraseña");
System.out.println(encoded);
```

Luego inserta en la BD:

```sql
INSERT INTO users (username, password) 
VALUES ('nuevousuario', '$2a$10$...');
```

## Notas Importantes

1. **CSRF deshabilitado**: Para facilitar pruebas con APIs REST
2. **Form Login + HTTP Basic**: Soporta ambos métodos de autenticación
3. **BCrypt**: Las contraseñas DEBEN estar cifradas en la BD
4. **Todas las rutas protegidas**: `.anyRequest().authenticated()`

## Troubleshooting

### Error: "Bad credentials"
- Verifica que el usuario exista en la BD
- Verifica que la contraseña esté cifrada con BCrypt
- Confirma que escribiste bien las credenciales

### Error: "Connection refused"
- Verifica que PostgreSQL esté corriendo: `sudo systemctl status postgresql`
- Verifica la configuración en `application.properties`

### Error al iniciar: "Bean creation exception"
- Revisa que todos los beans estén correctamente inyectados
- Verifica que `MyUserDetailsService` esté anotado con `@Service`

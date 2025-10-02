# MicroServicio_Evaluacion

Aplicación Spring Boot simple que expone "Hola mundo".

## 1. Requisitos previos
- Java 17 (si vas a ejecutar sin Docker)
- Maven (o usar wrapper `mvnw` / `mvnw.cmd`)
- Docker instalado y en ejecución

## 2. Ejecutar solo con Maven (sin Docker)
```bash
# Windows PowerShell / CMD (ajusta la ruta si cambia)
cd C:\Users\RonalGonzalez\Music\MicroServicio_Evaluacion
mvn clean package -DskipTests
java -jar target\demoApi-0.0.1-SNAPSHOT.jar
```
Abrir: http://localhost:8080/hola

## 3. Ejecutar con Docker (usando jar ya construido)
```bash
cd C:\Users\RonalGonzalez\Music\MicroServicio_Evaluacion
mvn clean package -DskipTests
# Construir imagen
docker build -t demoapi:latest .
# Levantar contenedor
docker run -d -p 8080:8080 --name demoapi demoapi:latest
```
Probar:
```bash
curl http://localhost:8080/hola
# o en navegador
http://localhost:8080/hola
```
Detener: (Ctrl+C si está en foreground) o:
```bash
docker stop demoapi
```

## 4. Reconstruir después de cambios en el código
```bash
mvn clean package -DskipTests
docker build -t demoapi:local .
docker run --rm -p 8080:8080 --name demoapi demoapi:local
```
Si el contenedor estaba corriendo sin `--rm`:
```bash
docker rm -f demoapi
```

## 5. Ver logs en otra terminal
```bash
docker logs -f demoapi
```

## 6. Endpoints
- GET `/hola` -> Hola mundo
- GET `/` -> Hola mundo

## 7. Puerto expuesto
- Interno contenedor: 8080
- Host (mapeado): 8080

## 8. Problemas comunes
| Problema | Causa | Solución |
|----------|-------|----------|
| `mvn` no reconocido | Maven no instalado | Usar `mvnw.cmd clean package -DskipTests` |
| Puerto en uso | Otro proceso en 8080 | Cambiar: `docker run -p 9090:8080 ...` |
| No build jar | Falló compilación | Revisar errores en consola |

## 9. Alternativa (multi-stage Dockerfile) (OPCIONAL)
Si quieres que Docker construya el jar sin ejecutar Maven manualmente, se puede adaptar el Dockerfile. Pide el cambio si lo necesitas.

---
Listo. Si necesitas agregar instrucciones para ECR / EKS / pipelines avisa.


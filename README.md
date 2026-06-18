# API Elecciones Regionales

API REST desarrollada en Spring Boot para la gestión de candidatos, partidos políticos y registro de votos en el marco de las elecciones regionales.

## Tecnologías
- Java 25
- Spring Boot 4.0.7
- PostgreSQL 15
- Docker / Docker Compose

## Requisitos previos
- Docker
- Docker Compose

## Configuración y ejecución con Docker

1. Clonar el repositorio:
```bash
git clone https://github.com/icheld123/prueba_ud_elecciones.git
cd prueba_ud_elecciones
```

2. Levantar los contenedores:
```bash
docker-compose up --build
```

Esto levanta automáticamente:
- La base de datos PostgreSQL en el puerto 5433
- La aplicación Spring Boot en el puerto 8080

3. Detener los contenedores:
```bash
docker-compose down
```

4. Detener y eliminar los datos de la base de datos:
```bash
docker-compose down -v
```

## Ejecución local sin Docker

1. Tener PostgreSQL corriendo localmente

2. Exportar las variables de entorno:
```bash
export DB_URL=jdbc:postgresql://localhost:5432/elecciones_db
export DB_USERNAME=tu_usuario
export DB_PASSWORD=tu_contraseña
```

3. Ejecutar el proyecto:
```bash
./mvnw spring-boot:run
```

## Documentación
La documentación interactiva de la API está disponible en:
```
http://localhost:8080/swagger-ui/index.html
```

## Estructura del proyecto
```
src/main/java/com/proyecto/elecciones/ud/ProyectoEleccionesUD/
├── controller/        # Endpoints REST
├── service/           # Lógica de negocio
├── repository/        # Implementación de gateways
├── dominio/
│   ├── gateway/       # Interfaces de acceso a datos
│   ├── mapper/        # Conversión entre entidades y modelos
│   ├── model/         # Modelos de dominio
│   └── dto/           # Objetos de transferencia de datos
├── persistence/
│   ├── entity/        # Entidades JPA
│   └── crud/          # Repositorios de Spring Data
├── exception/         # Manejo global de excepciones
└── config/            # Configuración de Swagger
```

## Endpoints

### Candidatos
| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/elecciones2026/candidatos` | Listar todos los candidatos |
| GET | `/elecciones2026/candidatos/{documento}` | Buscar candidato por documento |
| POST | `/elecciones2026/candidatos` | Registrar nuevo candidato |
| PUT | `/elecciones2026/candidatos/{id}` | Actualizar candidato |
| DELETE | `/elecciones2026/candidatos/{id}` | Eliminar candidato |

### Partidos
| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/elecciones2026/partidos` | Listar todos los partidos |
| GET | `/elecciones2026/partidos/{id}` | Buscar partido por ID |
| POST | `/elecciones2026/partidos` | Registrar nuevo partido |
| PUT | `/elecciones2026/partidos/{id}` | Actualizar partido |
| DELETE | `/elecciones2026/partidos/{id}` | Eliminar partido |

### Votos
| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/elecciones2026/votos` | Listar todos los votos |
| GET | `/elecciones2026/votos/{candidatoId}` | Listar votos por candidato |
| GET | `/elecciones2026/votos/conteo` | Conteo total de votos |
| GET | `/elecciones2026/votos/candidato/{candidatoId}/conteo` | Conteo de votos por candidato |
| GET | `/elecciones2026/votos/conteo/partido` | Conteo de votos agrupado por partido |
| POST | `/elecciones2026/votos` | Registrar voto |

## Reglas de negocio
- Un candidato solo puede tener filiación a un partido político
- El cargo determina el ámbito de postulación del candidato:
  - Alcalde → ámbito municipal
  - Gobernador → ámbito departamental
  - Presidente, Senador → ámbito nacional
- Solo se pueden registrar votos para candidatos activos
- No se pueden registrar dos candidatos con el mismo número de documento

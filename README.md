# Final_Construccion
Proyecto académico desarrollado en Java con Spring Boot que modela el sistema de batallas del Castillo Infinito. Incluye arquitectura limpia, controladores REST, servicios, entidades y lógica de combate.

Sistema de Coordinación Estratégica - Castillo Infinito
Descripción
Sistema de API REST para la coordinación de los Pilares durante la batalla final contra Muzan Kibutsuji en el Castillo Infinito. Desarrollado en Java con Spring Boot y MySQL.

Cómo Ejecutar el Proyecto
Prerrequisitos
Java 17 o superior
Maven 3.6+
MySQL 8.0+
IDE (VS Code)
Ext VS Code “Spring Boot Dashboard”
 


Pasos de Instalación
Clonar el repositorio

bash
git clone https://github.com/Alejohgherrera/Final_Construccion.git
cd infinite_castle


Compilar y ejecutar
opcion1 
instalar extencion de Spring Boot dashboard en Vs code y correr la aplicacion

opcion 2

en la terminal escribir lo siguiente

./mvnw spring-boot:run




http://localhost:8080
Scripts SQL y Migraciones
Estructura de Base de Datos

sql
-- Tabla Pilares
CREATE TABLE pilares (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL,
    posx INT NOT NULL,
    posy INT NOT NULL,
    estado VARCHAR(50),
    ultima_actualizacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

 Tabla Mensajes Tácticos
CREATE TABLE mensajes_tacticos (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    pilar_id BIGINT NOT NULL,
    contenido_fragmentado TEXT NOT NULL,
    contenido_reconstruido TEXT,
    timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (pilar_id) REFERENCES pilares(id) ON DELETE CASCADE
);

Datos Iniciales sql

INSERT INTO pilares (id, nombre, posx, posy, estado) VALUES 
(1, 'Giyu Tomioka', -500, -200, 'Combatiendo'),
(2, 'Sanemi Shinazugawa', 100, -100, 'Combatiendo'),
(3, 'Mitsuri Kanroji', 500, 100, 'Combatiendo');

INSERT INTO mensajes_tacticos (pilar_id, contenido_fragmentado, contenido_reconstruido) VALUES
(1, 'Muz... mov... norte...', 'Muzan se mueve hacia el norte'),
(2, 'Luna... superior... este...', 'Luna Superior detectada en sector este'),
(3, 'Naka... cambia... espacio...', NULL);

Endpoints del API

1. GET /api/pilares/{id}
Propósito: Consultar información completa de un Pilar

Ejemplo:

http
GET http://localhost:8080/api/pilares/1
Response (200 OK):




json
{
    "id": 1,
    "nombre": "Giyu Tomioka",
    "posX": -500,
    "posY": -200,
    "estado": "Combatiendo"
}

2. GET /api/inteligencia/triangulacion
Propósito: Obtener proyección de la ubicación de Muzan

Ejemplo:

http
GET http://localhost:8080/api/inteligencia/triangulacion
Response (200 OK):

json
{
    "posiblePosicionMuzan": {
        "x": 0,
        "y": -50
    },
    "nivelConfianza": 0.78,
    "descripcion": "Probabilidad alta de presencia demoníaca"
}


3. POST /api/pilares/actualizar-posicion
Propósito: Actualizar posición y estado de un Pilar

Ejemplo:

http
POST http://localhost:8080/api/pilares/actualizar-posicion
Content-Type: application/json

{
    "pilarId": 1,
    "posX": -480,
    "posY": -210,
    "estado": "Herido"
}
Response (201 CREATED):

json
{
    "mensaje": "Posición actualizada exitosamente.",
    "pilar": {
        "id": 1,
        "nombre": "Giyu Tomioka",
        "posX": -480,
        "posY": -210,
        "estado": "Herido"
    }
}
4. POST /api/mensajes
Propósito: Registrar mensaje táctico fragmentado

Ejemplo:

http
POST http://localhost:8080/api/mensajes
Content-Type: application/json

{
    "pilarId": 1,
    "contenidoFragmentado": "Muz... mov... norte... ata..."
}
Response (201 CREATED):

json
{
    "id": 14,
    "pilar": {
        "id": 1,
        "nombre": "Giyu Tomioka"
    },
    "contenidoFragmentado": "Muz... mov... norte... ata...",
    "contenidoReconstruido": null,
    "timestamp": "2025-11-21T10:15:30"
}
5. PUT /api/mensajes/{id}/reconstruir
Propósito: Reconstruir mensaje distorsionado

Ejemplo:

http
PUT http://localhost:8080/api/mensajes/14/reconstruir
Content-Type: application/json

{
    "contenidoReconstruido": "Muzan se mueve hacia el norte. Preparar ataque."
}
Response (200 OK):

json
{
    "id": 14,
    "pilar": {
        "id": 1,
        "nombre": "Giyu Tomioka"
    },
    "contenidoFragmentado": "Muz... mov... norte... ata...",
    "contenidoReconstruido": "Muzan se mueve hacia el norte. Preparar ataque.",
    "timestamp": "2025-11-21T10:15:30"
}

 Resumen de Endpoints
Método	Endpoint	Propósito
GET	/api/pilares/{id}	Consultar información de Pilar
GET	/api/inteligencia/triangulacion	Triangulación de enemigos
POST	/api/pilares/actualizar-posicion	Actualizar posición de Pilar
POST	/api/mensajes	Registrar mensaje fragmentado
PUT	/api/mensajes/{id}/reconstruir	Reconstruir mensaje táctico
🛠️ Tecnologías Utilizadas
Java 17
Spring Boot 
Spring Data JPA
MySQL 8.0
Maven

Notas importantes

La aplicación crea automáticamente las tablas en la base de datos
Los datos iniciales se cargan automáticamente al iniciar
El puerto por defecto es 8080
La triangulación usa un algoritmo simple de promediado de posiciones


Endpoints Principales
1. CONSULTAR PILAR

GET /api/pilares/{id}
•	Qué hace: Obtiene la información de un Pilar específico
•	Ejemplo: GET /api/pilares/1 → Devuelve datos de Giyu Tomioka
•	Respuesta: Posición, estado y nombre del Pilar

2. TRIANGULAR ENEMIGOS

GET /api/inteligencia/triangulacion
•	Qué hace: Calcula la posible ubicación de Muzan
•	Ejemplo: GET /api/inteligencia/triangulacion
•	Respuesta: Coordenadas estimadas y nivel de confianza

3. ACTUALIZAR POSICIÓN

POST /api/pilares/actualizar-posicion
•	Qué hace: Actualiza la posición y estado de un Pilar
•	Ejemplo: POST con JSON de nueva posición
•	Respuesta: Confirma la actualización

4. ENVIAR MENSAJE

POST /api/mensajes
•	Qué hace: Registra mensajes fragmentados de los Pilares
•	Ejemplo: POST con mensaje distorsionado como "Muz... nor... ata..."
•	Respuesta: Mensaje guardado con ID

5. RECONSTRUIR MENSAJE

PUT /api/mensajes/{id}/reconstruir
•	Qué hace: Convierte mensaje fragmentado en texto completo
•	Ejemplo: PUT /api/mensajes/1/reconstruir con texto reconstruido
•	Respuesta: Mensaje con versión completa

Flujo de Batalla
1.	Pilar manda posición → Endpoint 3
2.	Pilar manda mensaje → Endpoint 4
3.	Cuartel consulta → Endpoint 1
4.	Cuartel triangula → Endpoint 2
5.	Cuartel reconstruye → Endpoint 5



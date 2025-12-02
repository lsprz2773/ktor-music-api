# Music API

API REST para gestión de música (artistas, álbumes y canciones) desarrollada con **Ktor**, **Exposed ORM** y **PostgreSQL**.

## Tecnologías

- **Kotlin**
- **Ktor**
- **Exposed**
- **PostgreSQL**
- **HikariCP**
- **Kotlinx Serialization**

## Configuración previa

### 1. Base de Datos PostgreSQL

Crea la base de datos y las tablas ejecutando:

-- Crear base de datos
CREATE DATABASE musicdb;

-- Conectarse a musicdb y crear las tablas
CREATE TABLE artists (
id UUID PRIMARY KEY,
name VARCHAR(255) NOT NULL,
genre VARCHAR(100) NOT NULL,
created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE albums (
id UUID PRIMARY KEY,
title VARCHAR(255) NOT NULL,
release_year INTEGER NOT NULL,
artist_id UUID NOT NULL,
created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
FOREIGN KEY (artist_id) REFERENCES artists(id) ON DELETE CASCADE
);

CREATE TABLE tracks (
id UUID PRIMARY KEY,
title VARCHAR(255) NOT NULL,
duration INTEGER NOT NULL,
album_id UUID NOT NULL,
created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
FOREIGN KEY (album_id) REFERENCES albums(id) ON DELETE CASCADE
);

-- Índices para mejorar performance
CREATE INDEX idx_albums_artist_id ON albums(artist_id);
CREATE INDEX idx_tracks_album_id ON tracks(album_id);


### 2. Configuración de la Aplicación

Edita `src/main/resources/application.conf`:

ktor {
deployment {
port = 8080
}
application {
modules = [ com.luisperez.ApplicationKt.module ]
}
}

database {
url = "jdbc:postgresql://localhost:5432/musicdb"
user = "postgres"
password = "tu_password"
}

### 3. Ejecutar la Aplicación

./gradlew run

La API estará disponible en: `http://localhost:8080`

##  Endpoints de la API

###  Artists (Artistas)

#### 1. Crear Artista
POST /artists
Content-Type: application/json

{
"name": "The Beatles",
"genre": "Rock"
}

**Response (201 Created):**
{
"id": "550e8400-e29b-41d4-a716-446655440000",
"name": "The Beatles",
"genre": "Rock",
"createdAt": "2025-12-01T23:30:00Z",
"updatedAt": "2025-12-01T23:30:00Z"
}

#### 2. Obtener Todos los Artistas
GET /artists

**Response (200 OK):**
[
{
"id": "550e8400-e29b-41d4-a716-446655440000",
"name": "The Beatles",
"genre": "Rock",
"createdAt": "2025-12-01T23:30:00Z",
"updatedAt": "2025-12-01T23:30:00Z"
}
]

#### 3. Obtener Artista por ID
GET /artists/550e8400-e29b-41d4-a716-446655440000

**Response (200 OK):**
{
"id": "550e8400-e29b-41d4-a716-446655440000",
"name": "The Beatles",
"genre": "Rock",
"createdAt": "2025-12-01T23:30:00Z",
"updatedAt": "2025-12-01T23:30:00Z"
}

#### 4. Actualizar Artista
PUT /artists/550e8400-e29b-41d4-a716-446655440000
Content-Type: application/json

{
"name": "The Beatles (Remastered)",
"genre": "Classic Rock"
}

**Response (200 OK):**
{
"id": "550e8400-e29b-41d4-a716-446655440000",
"name": "The Beatles (Remastered)",
"genre": "Classic Rock",
"createdAt": "2025-12-01T23:30:00Z",
"updatedAt": "2025-12-01T23:35:00Z"
}

#### 5. Eliminar Artista
DELETE /artists/550e8400-e29b-41d4-a716-446655440000

**Response (200 OK):**
{
"message": "Artista eliminado exitosamente"
}

---

###  Albums (Álbumes)

#### 1. Crear Álbum
POST /albums
Content-Type: application/json

{
"title": "Abbey Road",
"releaseYear": 1969,
"artistId": "550e8400-e29b-41d4-a716-446655440000"
}

**Response (201 Created):**
{
"id": "660e8400-e29b-41d4-a716-446655440001",
"title": "Abbey Road",
"releaseYear": 1969,
"artistId": "550e8400-e29b-41d4-a716-446655440000",
"createdAt": "2025-12-01T23:31:00Z",
"updatedAt": "2025-12-01T23:31:00Z"
}

#### 2. Obtener Todos los Álbumes
GET /albums

**Response (200 OK):**
[
{
"id": "660e8400-e29b-41d4-a716-446655440001",
"title": "Abbey Road",
"releaseYear": 1969,
"artistId": "550e8400-e29b-41d4-a716-446655440000",
"createdAt": "2025-12-01T23:31:00Z",
"updatedAt": "2025-12-01T23:31:00Z"
}
]

#### 3. Obtener Álbum por ID
GET /albums/660e8400-e29b-41d4-a716-446655440001

**Response (200 OK):**
{
"id": "660e8400-e29b-41d4-a716-446655440001",
"title": "Abbey Road",
"releaseYear": 1969,
"artistId": "550e8400-e29b-41d4-a716-446655440000",
"createdAt": "2025-12-01T23:31:00Z",
"updatedAt": "2025-12-01T23:31:00Z"
}

#### 4. Actualizar Álbum
PUT /albums/660e8400-e29b-41d4-a716-446655440001
Content-Type: application/json

{
"title": "Abbey Road (Remastered)",
"releaseYear": 1969,
"artistId": "550e8400-e29b-41d4-a716-446655440000"
}

**Response (200 OK):**
{
"id": "660e8400-e29b-41d4-a716-446655440001",
"title": "Abbey Road (Remastered)",
"releaseYear": 1969,
"artistId": "550e8400-e29b-41d4-a716-446655440000",
"createdAt": "2025-12-01T23:31:00Z",
"updatedAt": "2025-12-01T23:36:00Z"
}

#### 5. Eliminar Álbum
DELETE /albums/660e8400-e29b-41d4-a716-446655440001

**Response (200 OK):**
{
"message": "Álbum eliminado exitosamente"
}

---

### Tracks (Canciones)

#### 1. Crear Canción
POST /tracks
Content-Type: application/json

{
"title": "Come Together",
"duration": 259,
"albumId": "660e8400-e29b-41d4-a716-446655440001"
}


**Response (201 Created):**
{
"id": "770e8400-e29b-41d4-a716-446655440002",
"title": "Come Together",
"duration": 259,
"albumId": "660e8400-e29b-41d4-a716-446655440001",
"createdAt": "2025-12-01T23:32:00Z",
"updatedAt": "2025-12-01T23:32:00Z"
}

#### 2. Obtener Todas las Canciones
GET /tracks

**Response (200 OK):**
[
{
"id": "770e8400-e29b-41d4-a716-446655440002",
"title": "Come Together",
"duration": 259,
"albumId": "660e8400-e29b-41d4-a716-446655440001",
"createdAt": "2025-12-01T23:32:00Z",
"updatedAt": "2025-12-01T23:32:00Z"
}
]

#### 3. Obtener Canción por ID
GET /tracks/770e8400-e29b-41d4-a716-446655440002

**Response (200 OK):**
{
"id": "770e8400-e29b-41d4-a716-446655440002",
"title": "Come Together",
"duration": 259,
"albumId": "660e8400-e29b-41d4-a716-446655440001",
"createdAt": "2025-12-01T23:32:00Z",
"updatedAt": "2025-12-01T23:32:00Z"
}

#### 4. Actualizar Canción
PUT /tracks/770e8400-e29b-41d4-a716-446655440002
Content-Type: application/json

{
"title": "Come Together (Remastered)",
"duration": 261,
"albumId": "660e8400-e29b-41d4-a716-446655440001"
}

**Response (200 OK):**
{
"id": "770e8400-e29b-41d4-a716-446655440002",
"title": "Come Together (Remastered)",
"duration": 261,
"albumId": "660e8400-e29b-41d4-a716-446655440001",
"createdAt": "2025-12-01T23:32:00Z",
"updatedAt": "2025-12-01T23:37:00Z"
}

#### 5. Eliminar Canción
DELETE /tracks/770e8400-e29b-41d4-a716-446655440002

**Response (200 OK):**
{
"message": "Canción eliminada exitosamente"
}
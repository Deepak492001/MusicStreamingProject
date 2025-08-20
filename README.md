Music Streaming Backend API
Overview
A robust Spring Boot backend for a music streaming application featuring user authentication, song management, playlist functionality, and playback simulation. Built with Java 21, Spring Boot 3.5.4, MySQL, and JWT authentication.

Features
User authentication and authorization with JWT

Role-based access control (Admin/User)

Song management with metadata storage

Playlist creation and management

Playback session simulation

RESTful API design with proper error handling

File upload support for audio files

Comprehensive search functionality

Technology Stack
Backend Framework: Spring Boot 3.5.4

Java Version: 21

Database: MySQL

Authentication: JWT with Spring Security

Build Tool: Maven

Validation: Bean Validation API

Object Mapping: ModelMapper

API Documentation: This document

Installation & Setup
Prerequisites
Java 21 or later

MySQL 8.0 or later

Maven 3.6 or later

Database Configuration
properties
spring.datasource.url=jdbc:mysql://localhost:3306/music_db
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
JWT Configuration
properties
jwt.secret=your-super-secure-secret-key-at-least-512-bits-long
jwt.expirationMs=86400000
Build and Run
bash
# Clone the repository
git clone <repository-url>
cd music-app

# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
API Documentation
Base URL
text
http://localhost:8080/api
Authentication Endpoints
Register User
URL: /auth/register

Method: POST

Authorization: None

Request Body:

json
{
  "username": "john_doe",
  "email": "john@example.com",
  "password": "Password123"
}
Response:

json
{
  "data": "jwt_token",
  "message": "User registered successfully",
  "success": true
}
Login User
URL: /auth/login

Method: POST

Authorization: None

Request Body:

json
{
  "email": "john@example.com",
  "password": "Password123"
}
Response:

json
{
  "data": "jwt_token",
  "message": "Login successful",
  "success": true
}
Get Current User Profile
URL: /users/me

Method: GET

Authorization: Bearer Token

Response:

json
{
  "data": {
    "id": 1,
    "username": "john_doe",
    "email": "john@example.com",
    "createdAt": "2023-05-20T10:30:00",
    "role": "ROLE_USER",
    "totalPlaylists": 3,
    "totalPlaybackSessions": 15
  },
  "message": "User profile retrieved successfully",
  "success": true
}
Songs Endpoints
Get All Songs
URL: /songs

Method: GET

Authorization: None

Response:

json
{
  "data": [
    {
      "id": 1,
      "title": "Bohemian Rhapsody",
      "artist": "Queen",
      "album": "A Night at the Opera",
      "genre": "Rock",
      "durationSeconds": 355,
      "filePath": "/music/queen/bohemian_rhapsody.mp3",
      "createdAt": "2023-05-20T10:30:00",
      "uploadedByUsername": "admin"
    }
  ],
  "message": "Songs retrieved successfully",
  "success": true
}
Search Songs
URL: /songs/search?query=rock

Method: GET

Authorization: None

Get Songs by Title
URL: /songs/byTitle?title=Bohemian

Method: GET

Authorization: None

Get Songs by Artist
URL: /songs/byArtist?artist=Queen

Method: GET

Authorization: None

Get Songs by Genre
URL: /songs/byGenre?genre=Rock

Method: GET

Authorization: None

Add Song (Admin Only)
URL: /songs

Method: POST

Authorization: Bearer Token (Admin role)

Content-Type: multipart/form-data

Request Body (form-data):

song: {"title":"New Song","artist":"New Artist","album":"New Album","genre":"Pop","durationSeconds":240}

file: [audio file]

Response:

json
{
  "data": {
    "id": 5,
    "title": "New Song",
    "artist": "New Artist",
    "album": "New Album",
    "genre": "Pop",
    "durationSeconds": 240,
    "filePath": "/uploads/songs/1234567890_song.mp3",
    "createdAt": "2023-05-20T10:30:00",
    "uploadedByUsername": "admin"
  },
  "message": "Song added successfully",
  "success": true
}
Playback Endpoints
Play Song
URL: /playback/play/{songId}

Method: POST

Authorization: Bearer Token

Response:

json
{
  "id": 1,
  "user": { "id": 1, "username": "john_doe" },
  "currentSong": {
    "id": 1,
    "title": "Bohemian Rhapsody",
    "artist": "Queen"
  },
  "status": "PLAYING",
  "startTime": "2023-05-20T10:30:00",
  "currentPositionSeconds": 0
}
Pause Song
URL: /playback/pause

Method: POST

Authorization: Bearer Token

Resume Song
URL: /playback/resume

Method: POST

Authorization: Bearer Token

Stop Song
URL: /playback/stop

Method: POST

Authorization: Bearer Token

Get Current Playback
URL: /playback/current

Method: GET

Authorization: Bearer Token

Playlists Endpoints
Get User Playlists
URL: /playlists

Method: GET

Authorization: Bearer Token

Response:

json
{
  "data": [
    {
      "id": 1,
      "name": "My Favorites",
      "description": "My favorite songs collection",
      "createdAt": "2023-05-20T10:30:00",
      "createdByUsername": "john_doe",
      "songs": [
        {
          "id": 1,
          "title": "Bohemian Rhapsody",
          "artist": "Queen",
          "durationSeconds": 355
        }
      ],
      "totalSongs": 1,
      "totalDuration": 355
    }
  ],
  "message": "Playlists retrieved successfully",
  "success": true
}
Create Playlist
URL: /playlists

Method: POST

Authorization: Bearer Token

Request Body:

json
{
  "name": "Workout Mix",
  "description": "Songs for workout sessions"
}
Response:

json
{
  "data": {
    "id": 2,
    "name": "Workout Mix",
    "description": "Songs for workout sessions",
    "createdAt": "2023-05-20T10:30:00",
    "createdByUsername": "john_doe",
    "songs": [],
    "totalSongs": 0,
    "totalDuration": 0
  },
  "message": "Playlist created successfully",
  "success": true
}
Add Song to Playlist
URL: /playlists/{playlistId}/songs/{songId}

Method: POST

Authorization: Bearer Token

Remove Song from Playlist
URL: /playlists/{playlistId}/songs/{songId}

Method: DELETE

Authorization: Bearer Token

Error Handling
All endpoints return consistent error responses:

json
{
  "data": null,
  "message": "Error description",
  "success": false
}


Security
JWT-based authentication

Role-based authorization (ROLE_ADMIN, ROLE_USER)

Password encryption with BCrypt

Secure token validation

CORS configuration

CSRF protection disabled for API endpoints

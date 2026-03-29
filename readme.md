# 🎓 Student API - Spring Boot

## 📌 Description

Ce projet est une API REST développée avec **Spring Boot** permettant de gérer des étudiants.
Elle permet d’effectuer les opérations CRUD (Create, Read, Update, Delete) sur une base de données MySQL.

---

## ⚙️ Technologies utilisées

* Java 17
* Spring Boot
* Spring Web
* Spring Data JPA
* MySQL
* Swagger / OpenAPI
* Maven

---

## 🗂️ Architecture du projet

```
ma.fst.studentapi
│
├── controller      → gestion des requêtes HTTP
├── service         → logique métier
├── repository      → accès à la base de données
├── entity          → entité JPA (Student)
├── dto             → objets d’échange (Request / Response)
├── mapper          → conversion DTO ↔ Entity
├── exception       → gestion des erreurs
└── StudentApiApplication
```

---

## 🧪 Fonctionnalités

* Ajouter un étudiant
* Afficher tous les étudiants
* Rechercher un étudiant par ID
* Modifier un étudiant
* Supprimer un étudiant

---

## 🛠️ Configuration

### 1. Base de données MySQL

Créer la base :

```sql
CREATE DATABASE student_db;
```

---

### 2. application.properties

```properties
spring.application.name=studentapi

server.port=8080

spring.datasource.url=jdbc:mysql://localhost:3306/student_db?useSSL=false&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.database-platform=org.hibernate.dialect.MySQL8Dialect
```

---

## ▶️ Lancer le projet

```bash
mvn spring-boot:run
```

---

## 📖 Swagger (Test API)

Accéder à l’interface Swagger :

```
http://localhost:8080/swagger-ui/index.html
```

---

## 🔁 Endpoints

| Méthode | URL                |
| ------- | ------------------ |
| POST    | /api/students      |
| GET     | /api/students      |
| GET     | /api/students/{id} |
| PUT     | /api/students/{id} |
| DELETE  | /api/students/{id} |

---

## 🧪 Exemple JSON

### POST / PUT

```json
{
  "firstName": "Sara",
  "lastName": "El Amrani",
  "email": "sara@example.com",
  "major": "Informatique",
  "age": 21
}
```

---

## ❗ Gestion des erreurs

* 404 → étudiant introuvable
* 400 → erreur de validation
* 500 → erreur serveur

---

## 📸 Résultats

![img.png](img.png)
![img_1.png](img_1.png)
![img_2.png](img_2.png)
![img_3.png](img_3.png)
![img_4.png](img_4.png)
![img_5.png](img_5.png)
![img_6.png](img_6.png)
![img_7.png](img_7.png)
![img_8.png](img_8.png)
![img_9.png](img_9.png)
![img_10.png](img_10.png)

---

## 👨‍💻 Auteur
abderrahmane souaiki

Projet réalisé dans le cadre d’un TP Spring Boot.

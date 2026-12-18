# Batería de Pruebas CRUD - Postman

Guía paso a paso para validar todos los endpoints y reglas de negocio de la API de Usuarios (`spring-boot-clean-architecture`) desde **Postman**.

* **Base URL:** `http://localhost:8080`
* **Header global requerido para peticiones con Body (`POST` / `PUT`):**
  * `Content-Type`: `application/json`

> **Nota:** Ejecuta las pruebas en el orden indicado (del **1 al 9**), ya que varias validaciones dependen de los datos creados o eliminados en los pasos anteriores.

---

## 1. Crear Usuario Válido (`POST /user`)
* **Método:** `POST`
* **URL:** `http://localhost:8080/user`
* **Body (`raw` -> `JSON`):**
  {
    "login": "roberto",
    "password": "password123"
  }
* **Resultado esperado:**
  * **Status:** `200 OK`
  * **Response Body:**
    {
      "login": "roberto",
      "creationTime": "2026-12-17T22:15:00.123456"
    }

---

## 2. Intentar Crear Usuario Duplicado (`POST /user`)
Valida la regla de negocio del caso de uso (no permitir dos usuarios con el mismo `login`).

* **Método:** `POST`
* **URL:** `http://localhost:8080/user`
* **Body (`raw` -> `JSON`):**
  {
    "login": "roberto",
    "password": "otraPassword123"
  }
* **Resultado esperado:**
  * **Status:** `409 Conflict`
  * **Mensaje:** `"User already exists."`

---

## 3. Intentar Crear Usuario con Contraseña Inválida (`POST /user`)
Valida la regla de dominio de la entidad `User` (la contraseña debe tener más de 5 caracteres).

* **Método:** `POST`
* **URL:** `http://localhost:8080/user`
* **Body (`raw` -> `JSON`):**
  {
    "login": "usuario_corto",
    "password": "123"
  }
* **Resultado esperado:**
  * **Status:** `409 Conflict`
  * **Mensaje:** `"User password must have more than 5 characters."`

---

## 4. Listar Todos los Usuarios (`GET /user`)
* **Método:** `GET`
* **URL:** `http://localhost:8080/user`
* **Body:** *Ninguno*
* **Resultado esperado:**
  * **Status:** `200 OK`
  * **Response Body:**
    {
      "users": [
        {
          "login": "roberto",
          "creationTime": "2026-12-17T22:15:00.123456"
        }
      ]
    }

---

## 5. Buscar Usuario Existente por Login (`GET /user/{login}`)
* **Método:** `GET`
* **URL:** `http://localhost:8080/user/roberto`
* **Body:** *Ninguno*
* **Resultado esperado:**
  * **Status:** `200 OK`
  * **Response Body:**
    {
      "login": "roberto",
      "creationTime": "2026-12-17T22:15:00.123456"
    }

---

## 6. Buscar Usuario Inexistente (`GET /user/{login}`)
* **Método:** `GET`
* **URL:** `http://localhost:8080/user/fantasma`
* **Body:** *Ninguno*
* **Resultado esperado:**
  * **Status:** `409 Conflict`
  * **Mensaje:** `"User not found."`

---

## 7. Actualizar Contraseña Válida (`PUT /user/{login}`)
Actualiza la contraseña conservando la fecha de creación original (`creationTime`).

* **Método:** `PUT`
* **URL:** `http://localhost:8080/user/roberto`
* **Body (`raw` -> `JSON`):**
  {
    "password": "nuevaPasswordSegura99"
  }
* **Resultado esperado:**
  * **Status:** `200 OK`
  * **Response Body:**
    {
      "login": "roberto",
      "creationTime": "2026-12-17T22:15:00.123456"
    }

---

## 8. Intentar Actualizar con Contraseña Inválida (`PUT /user/{login}`)
* **Método:** `PUT`
* **URL:** `http://localhost:8080/user/roberto`
* **Body (`raw` -> `JSON`):**
  {
    "password": "12345"
  }
* **Resultado esperado:**
  * **Status:** `409 Conflict`
  * **Mensaje:** `"User password must have more than 5 characters."`

---

## 9. Eliminar Usuario y Verificar Borrado (`DELETE /user/{login}`)

### 9.1. Eliminar usuario existente
* **Método:** `DELETE`
* **URL:** `http://localhost:8080/user/roberto`
* **Body:** *Ninguno*
* **Resultado esperado:**
  * **Status:** `200 OK` (devuelve los datos del usuario eliminado).

### 9.2. Verificar que ya no existe (repetir petición)
* **Método:** `DELETE`
* **URL:** `http://localhost:8080/user/roberto`
* **Resultado esperado:**
  * **Status:** `409 Conflict`
  * **Mensaje:** `"User not found."`

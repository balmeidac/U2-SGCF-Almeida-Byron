<div align="center">

  <a name="inicio"></a>

  # 🏭 API REST de Gestión de Bodegas

  **Universidad Técnica Estatal de Quevedo (UTEQ)**

  [![Java](https://img.shields.io/badge/Java-21-orange)](https://openjdk.org/projects/jdk/21/)
  [![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.1.3-green)](https://spring.io/projects/spring-boot)
  [![Maven](https://img.shields.io/badge/Maven-3.x-red)](https://maven.apache.org/)
  [![License](https://img.shields.io/badge/License-Educational-blue)](https://github.com/balmeidac/U2-SGCF-Almeida-Byron)

  **Bases de la Programación Web · Unidad 2 · Sistema Comercial y de Facturación**

  [Autor](#autor) · [Tecnologías](#tecnologias) · [Instalación](#instalacion) · [Endpoints](#endpoints) · [Pruebas](#pruebas)

</div>

---

## 📋 Descripción

API REST desarrollada con **Spring Boot 4.1.3** y **Java 21** para la gestión de bodegas en un Sistema Comercial y de Facturación. Implementa operaciones CRUD completas, validaciones de negocio, manejo global de excepciones, un filtro y un interceptor registrados en consola, una vista web con Thymeleaf y almacenamiento temporal en memoria dentro de la capa de servicio.

**Endpoint principal:** `/api/bodegas`  
**Vista web (Thymeleaf):** `/bodegas`

## 📊 Modelo de Datos

### Entidad: Bodega

| Atributo | Tipo | Restricciones |
|----------|------|--------------|
| `id` | Long | Autogenerado por el servicio |
| `codigo` | String | Obligatorio, único (case-insensitive) |
| `nombre` | String | Obligatorio |
| `descripcion` | String | Opcional |
| `direccion` | String | Opcional |
| `ciudad` | String | Opcional |
| `responsable` | String | Opcional |
| `telefono` | String | Opcional |
| `capacidadM2` | Double | Opcional |
| `estado` | String | Valores: "ACTIVA", "INACTIVA" |
| `principal` | Boolean | `true` = Bodega principal, `false` = Bodega normal |

### ⚙️ Reglas de Negocio

- **Unicidad de código:** No permite códigos duplicados (retorna HTTP 409 Conflict)
- **Bodega principal única:** Solo puede existir una bodega principal activa (HTTP 409 Conflict)
- **Validación de estado:** La regla de bodega principal única solo aplica cuando `principal=true` y `estado="ACTIVA"`

## 🏗️ Arquitectura del Proyecto

### Diagrama de Arquitectura

![Diagrama de Arquitectura](images/diagrama-arquitectura.png)

> *Diagrama visual de la arquitectura por capas del proyecto*

### Estructura de Paquetes

- **`model`** - Entidades de dominio (Bodega)
- **`service`** - Interfaz `BodegaService` e implementación `BodegaServiceImpl`: lógica de negocio, validaciones y colección `LinkedHashMap` en memoria (no hay repositorios)
- **`controller`** - Endpoints REST (BodegaRestController) y Web (BodegaWebController)
- **`dto`** - Objetos de transferencia de datos (Request/Response)
- **`exception`** - Excepciones personalizadas de negocio
- **`config`** - `AuditoriaFilter` (filtro), `TiempoInterceptor` (interceptor) y `WebConfig`

### Patrones de Diseño

- **Inyección de dependencias** por constructor
- **Separación de responsabilidades** por capas
- **DTO Pattern** para separación de entrada/salida de datos
- **Manejo de excepciones** centralizado

<a id="tecnologias"></a>
## 🛠️ Tecnologías Utilizadas

| Tecnología | Versión | Uso |
|------------|---------|-----|
| Java | 21 | Lenguaje de programación |
| Spring Boot | 4.1.3 | Framework principal |
| Spring Web MVC | - | API REST y controladores web |
| Spring Validation | - | Validación de beans |
| Thymeleaf | - | Motor de plantillas para la vista `/bodegas` |
| Maven | 3.x | Gestión de dependencias |

## 📦 Requisitos Previos

- **JDK 21** instalado y configurado
- **Maven 3.9 o superior** instalado y disponible en el PATH (`mvn -version`)
- **Postman** (opcional, para probar la colección)
- Conexión a internet (primera ejecución para descargar dependencias)

<a id="instalacion"></a>
## 🚀 Instalación y Ejecución

### Clonar el repositorio

```bash
git clone https://github.com/balmeidac/U2-SGCF-Almeida-Byron.git
cd U2-SGCF-Almeida-Byron
```

### Compilar y ejecutar

```bash
mvn clean verify
mvn spring-boot:run
```

También puede abrirse en IntelliJ IDEA y ejecutarse la clase `SgcfBackendApplication`.

### Acceso a la API

La API estará disponible en: **http://localhost:8080**

La vista con la tabla de bodegas está en: **http://localhost:8080/bodegas**

> ⚠️ **Nota:** Los datos se guardan en una colección en memoria dentro del servicio (sin base de datos ni repositorios), por lo que se pierden al detener la aplicación.

<a id="endpoints"></a>
## 🔌 Endpoints de la API

### Operaciones CRUD

| Método | Endpoint | Descripción | Códigos HTTP |
|--------|----------|-------------|--------------|
| `GET` | `/api/bodegas` | Listar todas las bodegas | 200 |
| `GET` | `/api/bodegas/{id}` | Obtener bodega por ID | 200, 404 |
| `POST` | `/api/bodegas` | Crear nueva bodega | 201, 400, 409 |
| `PUT` | `/api/bodegas/{id}` | Actualizar bodega existente | 200, 400, 404, 409 |
| `DELETE` | `/api/bodegas/{id}` | Eliminar bodega | 204, 404 |

### Diagrama de Endpoints

![Diagrama de Endpoints](images/diagrama-endpoints.png)

> *Diagrama visual de todos los endpoints de la API organizados por método HTTP*

### Ejemplos de Uso

#### Crear bodega (POST)

```json
{
  "codigo": "BOD-001",
  "nombre": "Bodega Central",
  "descripcion": "Bodega principal de almacenamiento",
  "direccion": "Av. Principal 123",
  "ciudad": "Quevedo",
  "responsable": "Juan Pérez",
  "telefono": "0991234567",
  "capacidadM2": 500.0,
  "estado": "ACTIVA",
  "principal": true
}
```

#### Actualizar bodega (PUT)

```json
{
  "codigo": "BOD-001",
  "nombre": "Bodega Central Actualizada",
  "descripcion": "Descripción modificada",
  "direccion": "Av. Principal 456",
  "ciudad": "Quevedo",
  "responsable": "María Gómez",
  "telefono": "0999876543",
  "capacidadM2": 600.0,
  "estado": "ACTIVA",
  "principal": false
}
```

### Filtro e interceptor

- **`AuditoriaFilter`** (nivel Servlet): imprime en consola el método HTTP y la URL de cada solicitud.
- **`TiempoInterceptor`** (Spring MVC): imprime en consola el tiempo de procesamiento de la solicitud.

### Códigos de Estado HTTP

- **200 OK** - Solicitud exitosa
- **201 Created** - Recurso creado exitosamente
- **204 No Content** - Recurso eliminado exitosamente
- **400 Bad Request** - Error de validación
- **404 Not Found** - Recurso no encontrado (BodegaNoEncontradaException)
- **409 Conflict** - Violación de reglas de negocio (código duplicado o bodega principal duplicada)

<a id="pruebas"></a>
## 🧪 Pruebas con Postman

El proyecto incluye una colección de Postman para probar todos los endpoints.

### Pasos para ejecutar:

1. Iniciar la aplicación Spring Boot
2. Abrir Postman e importar: `postman/U2_SGCF.postman_collection.json`
3. Ejecutar la colección con **Collection Runner** en orden secuencial
4. La colección contiene solicitudes que cubren:
   - Casos exitosos (200, 201, 204)
   - Errores de validación (400)
   - Recursos no encontrados (404)
   - Conflictos de unicidad (409)

> 💡 **Tip:** Reinicia la aplicación antes de volver a ejecutar la colección para dejar la colección en memoria vacía.

## 📸 Capturas de Pantalla

### Estructura del Proyecto

![Estructura del Proyecto](images/estructura-proyecto.png)

> *Vista de la estructura de paquetes y archivos del proyecto en IntelliJ IDEA*

### Ejemplo Crear Bodega (POST)

![Crear Bodega](images/crear-bodega.png)

> *Ejemplo de creación de una nueva bodega vía Postman*

### Vista Thymeleaf (/bodegas)

![Vista Thymeleaf](images/vista-thymeleaf.png)

> *Tabla de bodegas; coincide con la respuesta de GET /api/bodegas*

### Ejemplo Listar Bodegas (GET)

![Listar Bodegas](images/listar-bodegas.png)

> *Respuesta JSON del endpoint GET /api/bodegas*

### Validación Código Duplicado (409)

![Código Duplicado](images/codigo-duplicado.png)

> *Error al intentar crear una bodega con código duplicado*

### Validación Bodega Principal Duplicada (409)

![Bodega Principal Duplicada](images/bodega-principal-duplicada.png)

> *Error al intentar crear una segunda bodega principal activa*

### Bodega No Encontrada (404)

![Bodega No Encontrada](images/bodega-no-encontrada.png)

> *Error al buscar o eliminar una bodega con ID inexistente*

## 📝 Alcance del Proyecto

Este proyecto es una práctica educativa que incluye:

- ✅ Datos almacenados en memoria (no persistente)
- ✅ API REST completa y una vista web sencilla con Thymeleaf
- ✅ Sin base de datos relacional
- ✅ Enfoque en backend y validaciones de negocio
- ✅ Arquitectura por capas con separación de responsabilidades

---

<a id="autor"></a>
## 👤 Autor

<div align="center">

**Byron Omar Almeida Coello**

Estudiante de Sistemas de Información
Universidad Técnica Estatal de Quevedo (UTEQ)

*Bases de la Programación Web · Semestre IV*

</div>

---

<div align="center">

  **[⬆ Volver al inicio](#inicio)**

</div>
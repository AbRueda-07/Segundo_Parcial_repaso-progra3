# Repaso — segundo parcial (Programación 3)

Proyecto Spring Boot para practicar **API REST**, **Spring Data JPA** y **PostgreSQL**. El esquema de tablas se genera automáticamente con Hibernate (`spring.jpa.hibernate.ddl-auto=update`) a partir de las entidades.

## Requisitos

- JDK 17
- Maven 3.9+
- PostgreSQL instalado y en ejecución en su máquina (puerto por defecto `5432`)

## Base de datos

1. Cree la base de datos `repaso_progra3` en PostgreSQL (por ejemplo con `psql` o la herramienta gráfica que use).

2. La aplicación espera usuario `postgres` y contraseña `postgres` (véase `application.properties`). Si los suyos son distintos, ajuste el archivo.

3. Al ejecutar la aplicación, Hibernate **crea o actualiza** las tablas `marcas`, `productos` y `categorias` según las entidades.

## Cómo ejecutar

```bash
mvn spring-boot:run
```

- API: `http://localhost:8080`
- Swagger: `http://localhost:8080/swagger-ui.html`

Las pruebas Maven usan H2 en memoria (`src/test/resources/application.properties`) para no depender de PostgreSQL.

```bash
mvn test
```

## Qué practicar

### En clase (unos 2 horas)

**Parte 1 — marcas (solo lectura y alta)**

Implemente `MarcaService`: listar todas, obtener por id y crear. El controlador ya expone:

- `GET /api/v1/marcas`
- `GET /api/v1/marcas/{id}`
- `POST /api/v1/marcas`

No hay endpoints de edición ni borrado de marcas; concéntrese en repositorio, mapeo a `MarcaResponse`, y evitar nombres duplicados (misma marca con distinto uso de mayúsculas puede tratarse como duplicado usando `findByNombreIgnoreCase`).

### En casa

**Parte 2 — productos (más lógica)**

Implemente `ProductoService` completo. Debe:

- Listar todos los productos y listar por marca (`GET /api/v1/marcas/{marcaId}/productos`).
- Crear y actualizar productos: la **marca** debe existir; **precio** mayor que cero; **SKU** único; **stock** no negativo.
- Eliminar producto por id.
- `PATCH /api/v1/productos/{id}/stock` con cuerpo `{"delta": <entero>}`: suma al stock; si `delta` es negativo (salida), el stock **no** puede quedar negativo (si no alcanza, responda error coherente, p. ej. 400).

Use `RecursoNoEncontradoException` donde corresponda (el manejador ya devuelve 404).

### Parte 3 — categorías (todo desde cero)

En el proyecto solo existe la **entidad** `Categoria` (tabla `categorias`: nombre único obligatorio, descripción opcional). **No** hay repositorio, DTOs, servicio ni controlador: debe **escribir todo el código** usted mismo, siguiendo el mismo estilo que marcas y productos.

Debe entregar al menos:

- **Repositorio** Spring Data (`CategoriaRepository`) con los métodos que necesite (por ejemplo búsqueda por nombre ignorando mayúsculas si valida duplicados).
- **DTOs** de entrada y salida con validaciones (`jakarta.validation`) acordes a los límites de columna en la entidad.
- **`CategoriaService`** con la lógica de negocio que defina (como mínimo: listar, obtener por id, crear; puede añadir actualizar y eliminar si lo desea).
- **`CategoriaController`** bajo un prefijo REST coherente, p. ej. `/api/v1/categorias`, documentado en Swagger.
- Respuestas de error coherentes: use las excepciones y `GlobalExceptionHandler` ya existentes donde encajen; si necesita otro tipo de error (p. ej. conflicto por nombre duplicado), extienda el manejo de forma consistente con el resto de la API.

Este ejercicio sirve para practicar el **flujo completo** (entidad → persistencia → servicio → API) sin plantillas preparadas.

## Estructura útil

- Entidades: `Marca`, `Producto`, `Categoria`
- Repositorios: `MarcaRepository`, `ProductoRepository` (debe crear `CategoriaRepository`)
- Pendiente de implementar en el código base: `ProductoService`; la parte de marcas puede estar ya resuelta en su copia.
- **Sin scaffolding:** para `Categoria` debe crear usted repositorio, DTOs, servicio y controlador.

Cuando termine la parte 1, puede probar creando marcas y luego pasar a productos que referencian `marcaId`. La parte 3 es independiente: categorías no están enlazadas aún a `Producto` en el modelo (si más adelante desea relacionarlas, puede agregar la relación en JPA como ampliación).

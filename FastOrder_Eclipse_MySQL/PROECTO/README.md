# FastOrder

Proyecto backend en Java con Spring Boot, Maven, MySQL y MVC.

## Importar en Eclipse

1. File > Import.
2. Maven > Existing Maven Projects.
3. Seleccionar la carpeta `fastorder`.
4. Finish.

## Base de datos

La base usada es `FastOrder`.

En este proyecto se incluye el archivo:

`BASE_DATOS_CORREGIDA.sql`

Ese archivo corrige dos errores del script original:

- La tabla `pedidos` estaba repetida.
- Al final estaba `DROP TABLE pedidos;`, lo cual elimina la tabla y rompe la relacion con `detalle_pedido`.

## Configurar clave de MySQL

Abrir:

`src/main/resources/application.properties`

Cambiar:

`spring.datasource.password=TU_CLAVE_DE_MYSQL`

por la clave real de MySQL.

## Ejecutar

Clic derecho sobre `FastorderApplication.java`:

Run As > Spring Boot App

Servidor:

`http://localhost:8080`

## Endpoints

### Categorias

- GET `/api/categorias`
- POST `/api/categorias`
- GET `/api/categorias/{id}`
- PUT `/api/categorias/{id}`
- DELETE `/api/categorias/{id}`

### Productos

- GET `/api/productos`
- POST `/api/productos`
- GET `/api/productos/{id}`
- PUT `/api/productos/{id}`
- DELETE `/api/productos/{id}`

### Clientes

- GET `/api/clientes`
- POST `/api/clientes`
- GET `/api/clientes/{id}`
- PUT `/api/clientes/{id}`
- DELETE `/api/clientes/{id}`

### Pedidos

- GET `/api/pedidos`
- POST `/api/pedidos`
- GET `/api/pedidos/{id}`
- PUT `/api/pedidos/{id}/estado?estado=ENTREGADO`
- DELETE `/api/pedidos/{id}`

### Geolocalizacion

- GET `/api/geolocalizacion?direccion=Centro Historico Quito Ecuador`

## JSON de prueba

### Crear categoria

```json
{
  "nombre": "Comida Rapida",
  "descripcion": "Hamburguesas, papas y combos"
}
```

### Crear producto

```json
{
  "nombre": "Hamburguesa Clasica",
  "descripcion": "Pan, carne, queso y vegetales",
  "precio": 3.50,
  "stock": 20,
  "categoria": {
    "idCategoria": 1
  }
}
```

### Crear cliente

```json
{
  "nombre": "Carlos Perez",
  "telefono": "0999999999",
  "correo": "carlos@email.com",
  "direccion": "La Carolina, Quito, Ecuador"
}
```

### Crear pedido

```json
{
  "cliente": {
    "idCliente": 1
  },
  "detalles": [
    {
      "producto": {
        "idProducto": 1
      },
      "cantidad": 2
    }
  ]
}
```

El sistema calcula automaticamente precio unitario, subtotal, total y descuenta stock.

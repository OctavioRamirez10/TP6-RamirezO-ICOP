# TP6-RamirezO - Sistema de Gestión con Arquitectura MVC + DAO + DTO

## Descripción
Este proyecto implementa un sistema de gestión completo con arquitectura MVC (Model-View-Controller) incorporando los patrones DAO (Data Access Object) y DTO (Data Transfer Object).

## Estructura del Proyecto

### Paquetes
- `resol.ramirezo` - Paquete principal
- `resol.ramirezo.controller` - Controladores MVC
- `resol.ramirezo.dao` - Interfaces y implementaciones DAO
- `resol.ramirezo.dto` - Objetos de transferencia de datos
- `resol.ramirezo.model` - Lógica de negocio y modelos
- `resol.ramirezo.view` - Vistas y interfaces de usuario

### Entidades Implementadas

#### 1. Empleado
- **DTO**: `EmpleadoDTO` (id_empleado, nombre_completo, antigüedad, bonificación%, localidad)
- **DAO**: `EmpleadoDAO` e `InMemoryEmpleadoDAO`
- **Controller**: `EmpleadoController`
- **View**: `EmpleadoView`

#### 2. Producto
- **DTO**: `ProductoDTO` (id_producto, nombre, stock, disponible, necesitaReposición)
- **DAO**: `ProductoDAO` e `InMemoryProductoDAO`
- **Controller**: `ProductoController`
- **View**: `ProductoView`

#### 3. Cliente
- **DTO**: `ClienteDTO` (id_cliente, nombre_completo, nombre_empresa, tipo_empresa, localidad)
- **DAO**: `ClienteDAO` e `InMemoryClienteDAO`
- **Controller**: `ClienteController`
- **View**: `ClienteView`
- **Validaciones**: fecha_alta no puede ser futura a la actual

#### 4. Pedido
- **DTO**: `PedidoDTO` con información completa:
  - Datos del pedido: id_pedido, fecha_pedido, fecha_entrega, fecha_envio, estado, monto_total
  - Cliente asociado: nombre_completo, nombre_empresa, tipo_empresa, localidad
  - Empleado asociado: nombre_completo, cargo
  - Detalle del pedido: lista con nombre del producto y subtotal
- **DAO**: `PedidoDAO` e `InMemoryPedidoDAO`
- **Controller**: `PedidoController`
- **View**: `PedidoView`

## Funcionalidades Implementadas

### Menú Principal
1. Gestión de Empleados
2. Gestión de Productos
3. Gestión de Clientes
4. Gestión de Pedidos
0. Salir

### Operaciones CRUD Completas
- **Crear**: Alta de registros con validaciones
- **Leer**: Listar todos los registros
- **Actualizar**: Modificar registros existentes
- **Eliminar**: Borrar registros

### Lógica de Negocio

#### Pedidos
- **Estados**: Pendiente → Enviado → Entregado
- **Validaciones**:
  - fecha_pedido ≤ fecha_entrega
  - monto_total > 0
  - Cambio de estado con validación de transiciones
- **Funcionalidades**:
  - Listar pedidos de un cliente específico
  - Cambiar estado de pedido con validaciones

#### Clientes
- **Validaciones**:
  - Nombre completo obligatorio
  - Nombre de empresa obligatorio
  - fecha_alta no puede ser futura

### Manejo de Excepciones
- **ReglaNegocioException**: Para validaciones de negocio
- **SQLException**: Para errores de base de datos (preparado para JDBC)
- **Exception**: Para errores generales

## Compilación y Ejecución

### Compilar
```bash
javac -d bin -cp src src/resol/ramirezo/Principal.java
```

### Ejecutar
```bash
java -cp bin resol.ramirezo.Principal
```

## Características Técnicas

### Arquitectura MVC
- **Model**: Lógica de negocio en clases `Pedido` y `Cliente`
- **View**: Interfaces de usuario en paquete `view`
- **Controller**: Controladores que manejan la interacción entre Model y View

### Patrón DAO
- Interfaces DAO para abstracción de acceso a datos
- Implementaciones InMemory para simulación de base de datos
- Preparado para implementación con JDBC

### Patrón DTO
- Objetos de transferencia de datos optimizados
- Separación entre modelo de datos y modelo de presentación
- Estructuras específicas para cada entidad

### Validaciones de Negocio
- Implementadas en las clases Model
- Manejo de excepciones personalizadas
- Validaciones de integridad de datos

## Notas de Implementación

- Los IDs de cliente son String (formato CLI1, CLI2, etc.)
- Los IDs de empleado, producto y pedido son Integer
- Implementación InMemory para demostración (fácil migración a BD)
- Menús interactivos con validación de entrada
- Manejo robusto de errores y excepciones

## Estructura de Base de Datos (Referencia)
El proyecto está diseñado para trabajar con el esquema de base de datos proporcionado en el diagrama ERD, incluyendo todas las relaciones entre tablas (pedido, cliente, empleado, producto, detalle_pedido, etc.).
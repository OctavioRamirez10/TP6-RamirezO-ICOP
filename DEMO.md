# Demostración del Sistema TP6-RamirezO

## Cómo usar el sistema

### 1. Compilar el proyecto
```bash
javac -d bin -cp src src/resol/ramirezo/Principal.java
```

### 2. Ejecutar el programa
```bash
java -cp bin resol.ramirezo.Principal
```

### 3. Flujo de trabajo recomendado

#### Paso 1: Crear empleados
1. Seleccionar opción "1. Gestión de Empleados"
2. Seleccionar "2. Agregar empleado"
3. Ingresar datos:
   - Nombre completo: "Juan Pérez"
   - Antigüedad: "5"
   - Bonificación: "10"
   - Localidad: "Buenos Aires"

#### Paso 2: Crear productos
1. Seleccionar opción "2. Gestión de Productos"
2. Seleccionar "2. Agregar producto"
3. Ingresar datos:
   - Nombre: "Laptop Dell"
   - Stock: "10"
   - Disponible: "s"
   - Necesita reposición: "n"

#### Paso 3: Crear clientes
1. Seleccionar opción "3. Gestión de Clientes"
2. Seleccionar "2. Agregar cliente"
3. Ingresar datos:
   - Nombre completo: "María García"
   - Nombre empresa: "Empresa ABC"
   - Tipo empresa: "Corporación"
   - Localidad: "Córdoba"

#### Paso 4: Crear pedidos
1. Seleccionar opción "4. Gestión de Pedidos"
2. Seleccionar "2. Crear nuevo pedido"
3. Ingresar datos:
   - Fecha pedido: "2024-01-15"
   - Fecha entrega: "2024-01-20"
   - Fecha envio: (dejar vacío para estado Pendiente)
   - Monto total: "1500.50"
   - Cliente nombre completo: "María García"
   - Cliente nombre empresa: "Empresa ABC"
   - Cliente tipo empresa: "Corporación"
   - Cliente localidad: "Córdoba"
   - Empleado nombre completo: "Juan Pérez"
   - Empleado cargo: "Vendedor"

#### Paso 5: Gestionar estados de pedidos
1. Seleccionar opción "4. Gestión de Pedidos"
2. Seleccionar "5. Cambiar estado de pedido"
3. Ingresar ID del pedido
4. Seleccionar nuevo estado:
   - 1. Pendiente
   - 2. Enviado
   - 3. Entregado

### Funcionalidades disponibles

#### Empleados
- ✅ Listar empleados
- ✅ Agregar empleado
- ✅ Actualizar empleado
- ✅ Eliminar empleado

#### Productos
- ✅ Listar productos
- ✅ Agregar producto
- ✅ Actualizar producto
- ✅ Eliminar producto

#### Clientes
- ✅ Listar clientes
- ✅ Agregar cliente
- ✅ Actualizar cliente
- ✅ Eliminar cliente
- ✅ Validación: fecha_alta no puede ser futura

#### Pedidos
- ✅ Listar pedidos de un cliente
- ✅ Crear nuevo pedido
- ✅ Actualizar pedido
- ✅ Ver estado de un pedido
- ✅ Cambiar estado de pedido (con validaciones)
- ✅ Eliminar pedido
- ✅ Validaciones:
  - fecha_pedido ≤ fecha_entrega
  - monto_total > 0
  - Estados: Pendiente → Enviado → Entregado

### Validaciones implementadas

#### Pedidos
- **Estado Pendiente**: fecha_envio es NULL
- **Estado Enviado**: fecha_envio no es NULL pero fecha_entrega es NULL
- **Estado Entregado**: fecha_entrega no es NULL
- **Transiciones válidas**: Pendiente → Enviado → Entregado
- **Fecha**: fecha_pedido debe ser ≤ fecha_entrega
- **Monto**: monto_total debe ser > 0

#### Clientes
- **Campos obligatorios**: nombre_completo, nombre_empresa
- **Fecha**: fecha_alta no puede ser futura (preparado para BD)

### Manejo de errores
- **ReglaNegocioException**: Para validaciones de negocio
- **SQLException**: Para errores de base de datos (preparado)
- **Exception**: Para errores generales

### Características técnicas
- **Arquitectura MVC**: Separación clara de responsabilidades
- **Patrón DAO**: Abstracción de acceso a datos
- **Patrón DTO**: Objetos de transferencia optimizados
- **Implementación InMemory**: Simulación de base de datos
- **Preparado para JDBC**: Fácil migración a base de datos real

## Notas importantes
- Los IDs de cliente son String (formato CLI1, CLI2, etc.)
- Los IDs de empleado, producto y pedido son Integer
- El sistema maneja excepciones de manera robusta
- Todas las validaciones de negocio están implementadas
- La interfaz es completamente interactiva por consola

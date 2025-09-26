# Modelos Completos - TP6-RamirezO

## Resumen de Modelos Implementados

### 1. Modelo Pedido (`Pedido.java`)

#### Funcionalidades Principales:
- ✅ **Calcular Estado**: Determina automáticamente el estado basado en fechas
  - Pendiente: fecha_envio es NULL
  - Enviado: fecha_envio no es NULL pero fecha_entrega es NULL
  - Entregado: fecha_entrega no es NULL

#### Validaciones Implementadas:
- ✅ **validarPedido()**: Valida monto total > 0
- ✅ **validarFechasPedido()**: Valida relaciones entre fechas
  - fecha_pedido ≤ fecha_entrega
  - fecha_envio ≤ fecha_entrega
  - fecha_pedido ≤ fecha_envio

#### Cambio de Estados:
- ✅ **cambiarEstado()**: Cambia estado con validación de transiciones
  - Pendiente → Enviado (establece fecha_envio = hoy)
  - Enviado → Entregado (establece fecha_entrega = hoy)
  - Entregado: No se puede cambiar

#### Funcionalidades Avanzadas:
- ✅ **calcularDiasTranscurridos()**: Calcula días desde fecha_pedido
- ✅ **esPedidoUrgente()**: Identifica pedidos con más de 7 días
- ✅ **obtenerPrioridadPedido()**: Asigna prioridad (Alta/Media/Baja)
- ✅ **puedeCambiarEstado()**: Verifica si el cambio es válido

### 2. Modelo Cliente (`Cliente.java`)

#### Validaciones Implementadas:
- ✅ **validarCliente()**: Validaciones completas
  - Nombre completo obligatorio (mínimo 2 caracteres)
  - Nombre empresa obligatorio (mínimo 2 caracteres)
  - Tipo empresa obligatorio
  - Localidad obligatoria

#### Funcionalidades Adicionales:
- ✅ **validarFechaAlta()**: fecha_alta no puede ser futura
- ✅ **esClienteActivo()**: Verifica si cliente está activo
- ✅ **generarIdCliente()**: Genera ID único basado en nombre empresa

### 3. Modelo Empleado (`Empleado.java`)

#### Validaciones Implementadas:
- ✅ **validarEmpleado()**: Validaciones completas
  - Nombre completo obligatorio (mínimo 2 caracteres)
  - Localidad obligatoria
  - Antigüedad: 0-50 años
  - Bonificación: 0-100%

#### Funcionalidades de Negocio:
- ✅ **calcularBonificacionMensual()**: Calcula bonificación sobre salario base
- ✅ **esEmpleadoSenior()**: Antigüedad ≥ 10 años
- ✅ **esEmpleadoJunior()**: Antigüedad < 3 años
- ✅ **obtenerCategoriaEmpleado()**: Senior/Semi-Senior/Junior
- ✅ **validarFechaContratacion()**: fecha_contratacion no puede ser futura

### 4. Modelo Producto (`Producto.java`)

#### Validaciones Implementadas:
- ✅ **validarProducto()**: Validaciones completas
  - Nombre obligatorio (2-100 caracteres)
  - Stock: 0-10,000 unidades

#### Funcionalidades de Stock:
- ✅ **actualizarDisponibilidad()**: Actualiza automáticamente según stock
- ✅ **actualizarNecesidadReposicion()**: Basado en stock mínimo
- ✅ **necesitaReposicion()**: Verifica si necesita reposición
- ✅ **estaDisponible()**: Verifica disponibilidad
- ✅ **obtenerEstadoStock()**: Sin Stock/Stock Bajo/Stock Medio/Stock Alto

#### Gestión de Stock:
- ✅ **reducirStock()**: Reduce stock con validaciones
- ✅ **aumentarStock()**: Aumenta stock con validaciones

### 5. Excepción Personalizada (`ReglaNegocioException.java`)

#### Características:
- ✅ Hereda de `Exception`
- ✅ Constructor con mensaje personalizado
- ✅ Usada en todas las validaciones de negocio

## Integración con Controladores

### EmpleadoController:
- ✅ Usa `Empleado.validarEmpleado()` en crear y actualizar
- ✅ Manejo de `ReglaNegocioException`

### ProductoController:
- ✅ Usa `Producto.validarProducto()` en crear y actualizar
- ✅ Actualiza automáticamente disponibilidad y necesidad de reposición
- ✅ Stock mínimo configurado en 5 unidades

### ClienteController:
- ✅ Usa `Cliente.validarCliente()` en crear y actualizar
- ✅ Manejo de `ReglaNegocioException`

### PedidoController:
- ✅ Usa `Pedido.validarPedido()` y `Pedido.validarFechasPedido()`
- ✅ Calcula automáticamente estado y prioridad
- ✅ Muestra información adicional (prioridad, días transcurridos)

## Características Técnicas

### Diseño de Modelos:
- ✅ **Métodos estáticos**: Para lógica de negocio independiente de instancias
- ✅ **Validaciones robustas**: Campos obligatorios, rangos, formatos
- ✅ **Funcionalidades de negocio**: Cálculos, categorizaciones, estados
- ✅ **Manejo de fechas**: Validaciones temporales completas

### Integración MVC:
- ✅ **Separación de responsabilidades**: Modelos solo contienen lógica de negocio
- ✅ **Reutilización**: Métodos estáticos pueden ser usados desde cualquier controlador
- ✅ **Consistencia**: Validaciones uniformes en toda la aplicación

### Preparación para BD:
- ✅ **Validaciones de fechas**: Preparadas para campos de BD
- ✅ **Generación de IDs**: Métodos para crear identificadores únicos
- ✅ **Estados calculados**: Lógica que puede ser implementada en triggers o procedimientos

## Beneficios de la Implementación

1. **Robustez**: Validaciones completas previenen datos inconsistentes
2. **Mantenibilidad**: Lógica centralizada en modelos
3. **Escalabilidad**: Fácil agregar nuevas validaciones o funcionalidades
4. **Reutilización**: Métodos estáticos pueden ser usados en múltiples contextos
5. **Preparación para BD**: Diseño compatible con implementación con JDBC

## Ejemplos de Uso

### Validación de Pedido:
```java
PedidoDTO pedido = new PedidoDTO();
// ... establecer datos ...
Pedido.validarPedido(pedido);
Pedido.validarFechasPedido(pedido);
pedido.setEstado(Pedido.calcularEstado(pedido));
```

### Gestión de Stock:
```java
ProductoDTO producto = new ProductoDTO();
// ... establecer datos ...
Producto.validarProducto(producto);
Producto.actualizarDisponibilidad(producto);
Producto.actualizarNecesidadReposicion(producto, 5);
```

### Categorización de Empleado:
```java
EmpleadoDTO empleado = new EmpleadoDTO();
// ... establecer datos ...
Empleado.validarEmpleado(empleado);
String categoria = Empleado.obtenerCategoriaEmpleado(empleado);
```

Los modelos están **100% completos** y proporcionan una base sólida para el sistema de gestión con validaciones robustas y funcionalidades de negocio avanzadas.

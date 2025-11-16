# Explicación del Código - APListar

## 📱 Descripción General
Aplicación Android para gestionar usuarios y roles usando SQLite como base de datos local.

---

## 🏗️ Estructura de la Aplicación

### 1. **MainActivity.java**
- **Propósito**: Actividad principal de la aplicación
- **Estado actual**: Muestra solo "Hello World!" (sin funcionalidad de BD)
- **Características**:
  - Habilita EdgeToEdge (interfaz de borde a borde)
  - Maneja el padding para las barras del sistema
  - **No usa la base de datos aún**

### 2. **DBSalar.java** - Gestor de Base de Datos
- **Herencia**: `SQLiteOpenHelper`
- **Base de datos**: "DBSalar" (versión 2)
- **Funcionalidades**:
  - Crea dos tablas: `roles` y `usuarios`
  - Habilita claves foráneas para mantener integridad referencial
  - Métodos para insertar usuarios y roles

#### **Tabla `roles`**:
```sql
- id: INTEGER PRIMARY KEY AUTOINCREMENT
- nombre: TEXT UNIQUE NOT NULL
- descripcion: TEXT
```

#### **Tabla `usuarios`**:
```sql
- id: INTEGER PRIMARY KEY AUTOINCREMENT
- nombre: TEXT
- apellido: TEXT
- correo: TEXT UNIQUE
- contrasena: TEXT
- telefono: TEXT
- fecha_nac: TEXT
- verificado: INTEGER DEFAULT 0
- rol_id: INTEGER (FOREIGN KEY -> roles.id)
```

#### **Métodos**:
1. `insertarUsuario(Usuario usuario)`: Inserta un usuario en la BD
   - Valida campos nulos
   - Formatea fecha a "yyyy-MM-dd"
   - Retorna `true` si se insertó correctamente

2. `insertarRol(String nombre, String descripcion)`: Inserta un rol
   - Valida que el nombre sea único
   - Retorna `true` si se insertó correctamente

3. `onUpgrade()`: Actualiza la BD (elimina y recrea tablas)

### 3. **Usuario.java** - Modelo de Datos
- **Tipo**: POJO (Plain Old Java Object)
- **Campos**:
  - `nombre`, `apellido`, `correo`, `contrasena`
  - `telefono`, `fechaNacimiento` (Date), `rolId` (Integer)
- **Características**:
  - Campos privados
  - Constructores (vacío y con parámetros)
  - Getters y setters para todos los campos

### 4. **Rol.java** - Modelo de Datos
- **Tipo**: POJO simple
- **Campos públicos**:
  - `nombre`, `descripcion`
- **Constructores**: Vacío y con parámetros

---

## 🔗 Relaciones de Base de Datos

```
roles (1) ──────< (N) usuarios
```

- Un rol puede tener muchos usuarios
- Un usuario tiene un solo rol (relación 1:N)
- La clave foránea `rol_id` en `usuarios` referencia a `roles.id`

---

## 📊 Flujo de Datos

### Crear un Rol:
```
1. Llamar: insertarRol("Administrador", "Acceso completo")
2. Se crea registro en tabla "roles"
3. Retorna true/false
```

### Crear un Usuario:
```
1. Crear objeto Usuario con todos los datos
2. Llamar: insertarUsuario(usuario)
3. DBSalar valida y formatea datos
4. Se inserta en tabla "usuarios" con rol_id
5. Retorna true/false
```

---

## ✅ Lo que Funciona

- ✅ Estructura de base de datos SQLite
- ✅ Tablas con relaciones (claves foráneas)
- ✅ Modelos de datos (Usuario, Rol)
- ✅ Métodos para insertar datos
- ✅ Validación de campos nulos
- ✅ Formateo de fechas

---

## ❌ Lo que Falta

- ❌ Interfaz de usuario para insertar datos
- ❌ Métodos para consultar datos (listar usuarios, buscar, etc.)
- ❌ Métodos para actualizar datos
- ❌ Métodos para eliminar datos
- ❌ Validaciones de datos en la UI
- ❌ Manejo de errores
- ❌ Autenticación de usuarios
- ❌ Listado de usuarios y roles en pantalla

---

## 🚀 Próximos Pasos Recomendados

1. **Crear interfaz de usuario**:
   - Formulario para insertar roles
   - Formulario para insertar usuarios (con selector de rol)
   - Lista para mostrar usuarios y roles

2. **Agregar métodos de consulta en DBSalar**:
   - `obtenerTodosLosUsuarios()`
   - `obtenerTodosLosRoles()`
   - `buscarUsuarioPorCorreo(String correo)`
   - `obtenerUsuariosPorRol(int rolId)`

3. **Agregar métodos de actualización**:
   - `actualizarUsuario(Usuario usuario)`
   - `actualizarRol(Rol rol)`

4. **Agregar métodos de eliminación**:
   - `eliminarUsuario(int id)`
   - `eliminarRol(int id)`

5. **Mejorar la clase Rol**:
   - Agregar campo `id`
   - Cambiar campos públicos a privados
   - Agregar getters y setters

---

## 🔍 Notas Técnicas

- **SQLite**: Base de datos embebida en Android
- **Claves foráneas**: Habilitadas mediante `setForeignKeyConstraintsEnabled(true)`
- **Versión de BD**: 2 (se incrementa cuando se modifica el esquema)
- **Formato de fecha**: "yyyy-MM-dd" (formato ISO estándar)
- **SDK**: Android API 34 (Android 14)

---

## 📝 Ejemplo de Uso

```java
// Crear instancia de DBSalar
DBSalar db = new DBSalar(this);

// Insertar un rol
db.insertarRol("Administrador", "Usuario con acceso completo");

// Crear un usuario
Usuario usuario = new Usuario();
usuario.setNombre("Juan");
usuario.setApellido("Pérez");
usuario.setCorreo("juan@example.com");
usuario.setContrasena("123456");
usuario.setTelefono("123456789");
usuario.setFechaNacimiento(new Date());
usuario.setRolId(1);

// Insertar usuario
db.insertarUsuario(usuario);
```


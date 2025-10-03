# Agenda de Contactos
Este proyecto es una aplicación de agenda de contactos nativa para Android desarrollada en Kotlin. Su principal funcionalidad es interactuar con la base de datos de contactos del sistema operativo para agregar, listar y ver detalles de los contactos.

## Características Principales
El proyecto se estructura en una única Activity principal que gestiona la navegación entre dos Fragments a través de una barra de navegación inferior.

### 1. Gestión y Creación de Contactos
**Formulario de Registro:** Un Fragment dedicado para la entrada de datos.

**Integración con el Sistema:** Al guardar, la aplicación utiliza un Intent Implícito (ACTION_INSERT) para delegar la creación del nuevo contacto a la aplicación de Contactos predeterminada del sistema Android, garantizando su persistencia a nivel del sistema operativo.

### 2. Listado de Contactos
**Permisos de Lectura:** Solicita dinámicamente el permiso de lectura (READ_CONTACTS).

**RecyclerView:** Muestra un listado eficiente de todos los contactos obtenidos del sistema.

### 3. Vista Detallada y Navegación
**Navegación Exclusiva:** Al hacer clic en un contacto, el ListaFragment utiliza un Intent Explícito para lanzar la Activity separada (DetalleContactoActivity).

**Paso de Datos Seguro:** Los datos del contacto seleccionado son empaquetados en un Bundle dentro del Intent como Args, permitiendo que la Activity de destino los recupere y muestre el nombre completo y teléfono.

**RetNavegación de Retorno:** Incluye un botón para volver a la lista principal.

## Implementación Técnica
- View Binding
- Parcelize (Serialización de Datos)
- Intent y Bundle

## Arquitectura y Componentes Clave
| Componente | Rol | Implementación Destacada | |

### ListaMainActivity
| Componente | Rol | Implementación Destacada |
| :--- | :--- | :--- |
| **MainActivity** | Activity contenedora principal. | Gestión de BottomNavigationView. |
| **ListaFragment** | Muestra el listado de contactos. | Usa Intent/Bundle para lanzar DetalleContactoActivity. |
| **DetalleContactoActivity** | Muestra la información detallada del contacto. | Usa View Binding y recupera datos del Intent/Bundle. |
| **Contacto (Data Class)** | Representación del modelo de contacto. | Implementa @Parcelize para ser enviada por Intent. |

## Permisos Requeridos
- `android.permission.READ_CONTACTS`
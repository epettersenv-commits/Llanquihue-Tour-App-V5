![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)
# 🧠 LlanquihueTourApp – Desarrollo Orientado a Objetos I

## 👤 Autor del proyecto
- **Nombre completo:** Elizabeth Pettersen
- **Sección:** 004A
- **Carrera:** Analista Programador Computacional
- **Sede:** Campus Online

---

## 📘 Descripción general del sistema
**LlanquihueTourApp** es un sistema en Java para **Llanquihue Tour**, una agencia de turismo de la Región de Los Lagos. Gestiona las personas vinculadas a la agencia (empleados, guías y clientes, cargados desde un archivo CSV) y sus servicios turísticos (rutas gastronómicas, paseos lacustres y excursiones culturales). Tiene un único punto de entrada, `ui/Main`, con un menú por consola y una interfaz gráfica.

### Evolución por semanas
- **Semana 5:** personas cargadas desde CSV, con validaciones, colecciones, búsquedas y filtros.
- **Semana 6:** jerarquía de servicios turísticos con herencia simple.
- **Semana 7:** polimorfismo y colecciones genéricas aplicados a los servicios.
- **Semana 8:** interfaz `Registrable`, colección única de entidades con `instanceof` e interfaz gráfica.

---

## 🎯 Lo desarrollado en la semana 8
- **Interfaz `Registrable`:** define el contrato común `getTipo()` y `mostrarResumen()`. La implementan `Persona` y `ServicioTuristico`, y por herencia todas sus subclases.
- **Jerarquías:** `Persona` (con `Empleado`, `GuiaTuristico` y `Cliente`) y `ServicioTuristico` (con `RutaGastronomica`, `PaseoLacustre` y `ExcursionCultural`) son clases abstractas, con `getTipo()` abstracto.
- **`GestorEntidades`:** guarda en un `ArrayList<Registrable>` personas y servicios juntos. Recorre la lista con `for-each` y usa `instanceof` para los datos propios de cada clase (sueldo de los empleados, especialidad de los guías, horas de los servicios) en el reporte por tipo.
- **Filtro por tipo sin `instanceof`:** `GestorPersonas` compara con `getTipo()`, por lo que funciona con cualquier subclase futura, y el menú muestra los tipos que existen para elegir.
- **Un solo formato de presentación:** `mostrarResumen()` devuelve el texto, que se usa tanto en la consola como en la ventana.
- **Interfaz gráfica (`JFrame`):** formularios para ingresar guías turísticos y rutas gastronómicas, lista de registros y reporte por tipo, con validación de datos.

---

## 🧱 Estructura general del proyecto

```plaintext
📁 data/
└── personas.csv                 # Datos de entrada de personas (UTF-8, separado por ;)
📁 src/cl/agencia/turismo/
├── data/       # GestorEntidades, GestorPersonas, GestorServicios, LectorCSV
├── model/      # Registrable, Persona, Empleado, GuiaTuristico, Cliente, Direccion,
│               # ServicioTuristico, RutaGastronomica, PaseoLacustre, ExcursionCultural
├── ui/         # Main (punto de entrada) y VentanaRegistro (interfaz gráfica)
└── util/       # Validador
```

### Interfaz y clases

| Paquete | Clase / interfaz | Rol |
|---|---|---|
| `model` | `Registrable` (interfaz) | Contrato común: `getTipo()` y `mostrarResumen()` |
| `model` | `Persona` (abstracta) | Base de las personas: rut, nombre, apellido, teléfono, email y `Direccion` |
| `model` | `Empleado`, `GuiaTuristico`, `Cliente` | Subclases de `Persona` con sus atributos propios |
| `model` | `Direccion` | Se usa por composición dentro de `Persona` |
| `model` | `ServicioTuristico` (abstracta) | Base de los servicios: nombre y duración |
| `model` | `RutaGastronomica`, `PaseoLacustre`, `ExcursionCultural` | Subclases de `ServicioTuristico` con sus atributos propios |
| `data` | `GestorEntidades` | `ArrayList<Registrable>` con personas y servicios; recorrido polimórfico y reporte con `instanceof` |
| `data` | `GestorPersonas` | Colección de personas, búsquedas y filtros |
| `data` | `GestorServicios` | Colección de servicios turísticos |
| `data` | `LectorCSV` | Lee el CSV y crea los objetos, guardando los errores de las líneas inválidas |
| `util` | `Validador` | Validaciones reutilizables (correo y rut) |
| `ui` | `Main` | Menú por consola, único punto de entrada |
| `ui` | `VentanaRegistro` | Interfaz gráfica para ingresar y visualizar entidades |

### Menú principal
1. **Personas:** listar, filtrar por tipo, filtrar por comuna, buscar por nombre y buscar por rut.
2. **Servicios turísticos:** muestra los servicios.
3. **Todas las entidades:** muestra personas y servicios juntos, con un reporte por tipo.
4. **Interfaz gráfica:** abre la ventana de registro. Lo que se agregue ahí aparece en la opción 3.
0. Salir

---

## ⚙️ Instrucciones para clonar, compilar y ejecutar el proyecto

1. Clona el repositorio desde GitHub:

```bash
git clone https://github.com/epettersenv-commits/Llanquihue-Tour-App-V5
```

2. Abre el proyecto en IntelliJ IDEA.

3. Verifica que `src` esté marcada como *Sources Root* y que la carpeta `data` con `personas.csv` esté en la raíz del proyecto.

4. Ejecuta `Main.java` del paquete `cl.agencia.turismo.ui`. El directorio de trabajo debe ser la raíz del proyecto.

---

**Repositorio GitHub:** https://github.com/epettersenv-commits/Llanquihue-Tour-App-V5
**Fecha de entrega:** [14/12/2026]

---

© Duoc UC | Escuela de Informática y Telecomunicaciones | Desarrollo Orientado a Objetos I

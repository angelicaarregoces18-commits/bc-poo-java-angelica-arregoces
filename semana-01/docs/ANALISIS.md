# Análisis Orientado a Objetos - Jardín Infantil

## 1. Identificación del Dominio

**Nombre del negocio:** Jardín Infantil "Semillitas"
**Tipo:** Institución educativa infantil
**Descripción:** Jardín que atiende niños de 1 a 6 años, con personal docente especializado.

## 2. Objetos Identificados

### Objeto Principal: Nino
**¿Qué es?:** Representa a un niño inscrito en el jardín.

**Atributos identificados:**
- nombre: String - Nombre completo del niño
- edad: int - Edad en años
- nombreAcudiente: String - Nombre del padre/madre/tutor
- alergias: String - Alergias conocidas
- activo: boolean - Si está actualmente inscrito

**Métodos identificados:**
- mostrarInformacion(): Muestra todos los datos del niño
- determinarGrupo(): Calcula el grupo según la edad
- getNombre(): Obtiene el nombre del niño
- setActivo(): Cambia el estado de inscripción
- puedeIngresar(): Verifica si cumple rango de edad

### Objeto Secundario: Maestros
**¿Qué es?:** Representa a un maestro del jardín.

**Atributos identificados:**
- nombre: String - Nombre del maestro
- especialidad: String - Área de especialización
- añosExperiencia: int - Años de experiencia
- niñosACargo: int - Cantidad de niños asignados

**Métodos identificados:**
- mostrarDatos(): Muestra información del maestro
- agregarNino(): Incrementa niños a cargo
- puedeAsignarMas(): Verifica si puede tener más niños

## 3. Relación entre Objetos

**Tipo de relación:** Asociación
**Descripción:** Un Maestro puede tener múltiples Niños a su cargo. Cada Niño está asignado a un maestro que supervisa su desarrollo.

## 4. Justificación del Diseño

**¿Por qué elegí estos objetos?**
Porque son las entidades principales en un jardín: los niños (beneficiarios) y los maestros (responsables).

**¿Por qué estos atributos son importantes?**
- Edad y alergias son críticos para seguridad
- Nombre del acudiente para comunicación
- Especialidad del maestro para asignación correcta
- Años de experiencia para distribución de grupos

**¿Por qué estos métodos son necesarios?**
- determinarGrupo() automatiza asignación por edad
- puedeAsignarMas() evita sobrecarga de trabajo
- mostrarInformacion() facilita consultas rápidas

## 5. Comparación: POO vs Programación Estructurada

**Sin POO (Estructurado):**
Tendría variables separadas para cada niño (nombre1, edad1, alergias1...) y funciones que manipulan esas variables directamente, haciendo difícil manejar múltiples niños.

**Con POO:**
Cada niño es un objeto independiente con sus datos y comportamientos encapsulados.

**Ventajas específicas en mi dominio:**
1. **Encapsulación:** Datos sensibles protegidos
2. **Reutilización:** Fácil crear nuevos niños/maestros
3. **Organización:** Código más limpio y mantenible
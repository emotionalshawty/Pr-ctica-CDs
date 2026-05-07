# Practica 2 - Control de prestamos de CDs

Aplicacion Java Swing con WindowBuilder para gestionar una coleccion de CDs prestados.
Incluye persistencia en MySQL e informes en PDF generados con JasperReports.

## Estructura del proyecto

```
AppPrestamos/
├── src/
│   ├── CD.java          # Ventana principal (JFrame)
│   ├── CDBean.java      # Bean / entidad CD
│   ├── BuscarReg.java   # Cuadro de dialogo Buscar Registro (JDialog)
│   └── CDDao.java       # Acceso a la base de datos (JDBC)
├── reports/
│   ├── informe.jrxml    # Plantilla del informe
│   ├── Blank-cd.jpg     # Imagenes usadas por el informe
│   └── dancing.png
├── sql/
│   └── prestamoscd.sql  # Script SQL para crear la BD (Ejercicio A)
└── lib/                 # Aqui hay que copiar los .jar (ver mas abajo)
```

## Ejercicio A - Base de datos

Ejecutar `sql/prestamoscd.sql` en MySQL para crear la base de datos `prestamoscd`
con la tabla `cds` y 20 registros de prueba.

```bash
mysql -u root -p < sql/prestamoscd.sql
```

Si las credenciales son distintas, modificar las constantes `URL`, `USER` y `PASS`
en `CDDao.java`.

## Ejercicio B - JDBC

La clase `CDDao` se encarga de listar / insertar / actualizar / eliminar.
Al iniciar la aplicacion intenta conectar; si la BD no esta disponible, se carga
una lista en memoria con datos de prueba (no se persistiran).

## Ejercicio C - Informes JasperReports

Menu **Informes**:
- Completo:      `mi_where = 1=1`
- Prestados:     `mi_where = prestamo IS NOT NULL AND prestamo <> ''`
- No prestados:  `mi_where = prestamo IS NULL OR prestamo = ''`

El PDF se genera en la carpeta `reports/` y se abre automaticamente con
`java.awt.Desktop`.

## Ejercicio D - Grabar cambios

Menu **Archivo -> Grabar cambios**: persiste en la BD los CDs nuevos,
los modificados y elimina los que el usuario haya borrado durante la sesion.
Cada `CDBean` lleva un campo `Estado` (NUEVO / MODIFICADO / SIN_CAMBIOS) para saber
que operacion realizar.

## Librerias necesarias (carpeta `lib/`)

Hay que descargar y copiar a `lib/` los siguientes JARs y anadirlos al
*Build Path* del proyecto en Eclipse (clic derecho sobre el JAR -> Build Path
-> Add to Build Path):

### MySQL
- `mysql-connector-j-8.x.x.jar`  (https://dev.mysql.com/downloads/connector/j/)

### JasperReports (community edition)
- `jasperreports-6.x.x.jar`
- `commons-logging-1.2.jar`
- `commons-collections-3.2.2.jar`
- `commons-beanutils-1.9.x.jar`
- `commons-digester-2.1.jar`
- `groovy-x.x.x.jar`            (o `groovy-all-x.x.x.jar`)
- `itextpdf-5.x.x.jar`           (para exportar a PDF)
- `core-3.x.x.jar`               (Google ZXing, requerido por JR)

Una forma rapida es bajar Jaspersoft Studio Community y copiar todos los JARs
de su carpeta `configuration/org.eclipse.osgi/.../lib/` o usar Maven aparte
para obtener las dependencias y meterlas en `lib/`.

## Como ejecutar

1. Abrir el proyecto en Eclipse (`File -> Import -> Existing Projects into Workspace`).
2. Anadir los JARs de `lib/` al *Build Path*.
3. Ejecutar la base de datos con `sql/prestamoscd.sql`.
4. Ejecutar `CD.java` como Java Application.

El directorio de trabajo debe ser la raiz del proyecto (lo es por defecto en Eclipse)
para que se encuentre `reports/informe.jrxml`.

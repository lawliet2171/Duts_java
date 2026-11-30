# DUTS - Dinero Digital UTS

Aplicación web en **Java (JSP + Servlets)** para gestionar el dinero digital de la UTS (DUTS) y los eventos institucionales.

**Autor:** Jonathan David Álvarez Monsalve — Programación en Java, Corte 3 (2026)

## Tecnologías
- Java 17 · JSP · Servlets (Jakarta EE 10) · JSTL
- MySQL 8 (JDBC + patrón DAO)
- Apache Tomcat 10.1
- Bootstrap 5
- NetBeans (proyecto Maven)

## Funcionalidades
| Requeridas | Adicionales (10) |
|---|---|
| Login y registro | 1. Cerrar sesión |
| Ver perfil | 2. Editar perfil |
| CRUD de DUTS (movimientos) | 3. Cambiar contraseña (SHA-256) |
| Saldo actual | 4. Historial con filtro por fecha y tipo |
| Promedio por semana / mes / semestre / año | 5. Búsqueda de eventos |
| Enviar DUTS a otro usuario | 6. Ranking de estudiantes con más DUTS |
| Ver eventos UTS | 7. Dashboard de inicio |
| Eventos con DUTS (dónde obtener DUTS) | 8. Mis eventos inscritos |
| Inscribirse / darse de baja | 9. Control de cupos |
| CRUD de eventos | 10. Rol administrador + confirmar asistencia (entrega DUTS) |

## Estructura
```
src/main/java/com/uts/duts/
├── modelo/        Clases modelo (Usuario, Movimiento, Evento, Inscripcion, ResumenPeriodo)
├── dao/           Interfaces DAO
├── dao/impl/      Implementaciones JDBC
├── controlador/   Servlets
├── filtro/        Filtro de autenticación
└── util/          Conexión y seguridad
src/main/webapp/
├── WEB-INF/vistas/    Páginas JSP
├── WEB-INF/includes/  Encabezado y pie comunes
└── css/
database/duts.sql      Script de base de datos con datos de prueba
```

## Cómo ejecutar
1. Ejecutar `database/duts.sql` en MySQL (Workbench o consola).
2. Ajustar usuario y clave de MySQL en `src/main/java/com/uts/duts/util/Conexion.java`.
3. Abrir la carpeta del proyecto en NetBeans (**File → Open Project**).
4. Registrar **Apache Tomcat 10.1** en NetBeans (Tools → Servers) y asignarlo al proyecto (Properties → Run).
5. **Run** (F6). Abre `http://localhost:8080/Duts`.

### Usuarios de prueba (contraseña `123456`)
| Rol | Correo |
|---|---|
| Administrador | admin@uts.edu.co |
| Estudiante | jonathan@uts.edu.co |
| Estudiante | maria@uts.edu.co |

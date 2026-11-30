# DUTS — Documento maestro

## Proyecto
Aplicación web JSP para el cuarto entregable (C3) de Programación en Java — UTS 2026.

## Stack
Java 17 · JSP/Servlets (Jakarta) · JSTL · MySQL 8 · Tomcat 10.1 · Bootstrap 5 · Maven/NetBeans

## Arquitectura (MVC + DAO)
- **Modelo:** `com.uts.duts.modelo`
- **Acceso a datos:** interfaces `com.uts.duts.dao` + implementaciones `dao.impl`
- **Controladores:** servlets en `com.uts.duts.controlador` (heredan de `BaseServlet`)
- **Vistas:** `WEB-INF/vistas/*.jsp` con `includes/header.jspf` y `footer.jspf`
- **Seguridad:** `AutenticacionFilter` (sesión) + rol ADMIN para CRUD de eventos

## Base de datos (`duts_db`)
| Tabla | Propósito |
|---|---|
| usuarios | Cuentas (rol ADMIN/USUARIO, contraseña SHA-256) |
| movimientos | DUTS: INGRESO, EGRESO, ENVIADO, RECIBIDO, EVENTO |
| eventos | Eventos UTS (cupos, recompensa en DUTS) |
| inscripciones | Usuario ↔ evento, asistencia |

El saldo se calcula: entradas (INGRESO, RECIBIDO, EVENTO) − salidas (EGRESO, ENVIADO).

## Rutas
| Ruta | Función |
|---|---|
| /login, /registro, /logout | Autenticación |
| /inicio | Dashboard |
| /perfil | Ver/editar perfil, cambiar contraseña |
| /movimientos | CRUD de DUTS + historial con filtros |
| /enviar | Transferencia entre usuarios |
| /estadisticas?periodo= | Promedios semana/mes/semestre/anio |
| /eventos | Listado, búsqueda, `?duts=1`, inscripción, baja, CRUD (admin), inscritos |
| /mis-eventos | Eventos del usuario |
| /ranking | Top 10 |

## Documentación
- Plan activo: `docs/plans/plan.md`
- Checkpoints: `docs/checkpoints/`

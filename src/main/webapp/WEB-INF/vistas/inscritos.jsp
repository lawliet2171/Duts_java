<c:set var="titulo" value="Inscritos"/>
<%@ include file="/WEB-INF/includes/header.jspf" %>
<h3 class="titulo">Inscritos: <c:out value="${evento.nombre}"/></h3>
<p class="text-muted">${evento.fechaTexto} · Recompensa: ${evento.recompensaDuts} DUTS · ${evento.inscritos}/${evento.cupos} cupos ocupados</p>
<div class="card shadow-sm"><div class="table-responsive">
<table class="table mb-0 align-middle">
    <thead class="table-light"><tr><th>Estudiante</th><th>Código</th><th>Inscripción</th><th>Asistencia</th></tr></thead>
    <tbody>
    <c:forEach var="i" items="${inscritos}">
        <tr>
            <td><c:out value="${i.nombreUsuario}"/></td>
            <td><c:out value="${i.codigoUsuario}"/></td>
            <td>${fn:replace(fn:substring(i.fechaInscripcion, 0, 16), 'T', ' ')}</td>
            <td>
                <c:choose>
                    <c:when test="${i.asistio}"><span class="badge bg-success">Asistió</span></c:when>
                    <c:otherwise>
                        <form method="post" action="${ctx}/eventos" class="d-inline">
                            <input type="hidden" name="accion" value="asistencia">
                            <input type="hidden" name="id" value="${evento.id}">
                            <input type="hidden" name="inscripcionId" value="${i.id}">
                            <button class="btn btn-sm btn-uts">Confirmar asistencia</button>
                        </form>
                    </c:otherwise>
                </c:choose>
            </td>
        </tr>
    </c:forEach>
    <c:if test="${empty inscritos}"><tr><td colspan="4" class="text-center text-muted py-4">Sin inscritos.</td></tr></c:if>
    </tbody>
</table>
</div></div>
<a href="${ctx}/eventos" class="btn btn-outline-secondary mt-3">Volver</a>
<%@ include file="/WEB-INF/includes/footer.jspf" %>

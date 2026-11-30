<c:set var="titulo" value="Mis eventos"/>
<%@ include file="/WEB-INF/includes/header.jspf" %>
<h3 class="titulo mb-3">Mis eventos inscritos</h3>
<div class="card shadow-sm"><div class="table-responsive">
<table class="table mb-0 align-middle">
    <thead class="table-light"><tr><th>Evento</th><th>Fecha</th><th>Lugar</th><th>DUTS</th><th></th></tr></thead>
    <tbody>
    <c:forEach var="e" items="${eventos}">
        <tr>
            <td><c:out value="${e.nombre}"/></td>
            <td>${e.fechaTexto}</td>
            <td><c:out value="${e.lugar}"/></td>
            <td><c:if test="${e.daDuts}"><span class="badge bg-success">+${e.recompensaDuts}</span></c:if></td>
            <td class="text-end">
                <form method="post" action="${ctx}/eventos" onsubmit="return confirm('¿Darte de baja?')">
                    <input type="hidden" name="accion" value="baja"><input type="hidden" name="id" value="${e.id}">
                    <input type="hidden" name="volver" value="/mis-eventos">
                    <button class="btn btn-sm btn-outline-danger">Darme de baja</button>
                </form>
            </td>
        </tr>
    </c:forEach>
    <c:if test="${empty eventos}"><tr><td colspan="5" class="text-center text-muted py-4">
        No estás inscrito en eventos. <a href="${ctx}/eventos">Ver eventos</a></td></tr></c:if>
    </tbody>
</table>
</div></div>
<%@ include file="/WEB-INF/includes/footer.jspf" %>

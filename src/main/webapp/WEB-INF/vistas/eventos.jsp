<c:set var="titulo" value="Eventos"/>
<%@ include file="/WEB-INF/includes/header.jspf" %>
<div class="d-flex justify-content-between align-items-center mb-3">
    <h3 class="titulo mb-0">${soloDuts ? 'Eventos con DUTS — ¿Dónde obtener DUTS?' : 'Eventos UTS'}</h3>
    <c:if test="${sessionScope.usuario.admin}">
        <a href="${ctx}/eventos?accion=nuevo" class="btn btn-uts"><i class="bi bi-plus-lg"></i> Nuevo evento</a>
    </c:if>
</div>
<form class="row g-2 mb-3" method="get" action="${ctx}/eventos">
    <c:if test="${soloDuts}"><input type="hidden" name="duts" value="1"></c:if>
    <div class="col-md-8"><input name="q" class="form-control" placeholder="Buscar por nombre o lugar" value="<c:out value='${param.q}'/>"></div>
    <div class="col-md-2"><button class="btn btn-outline-primary w-100"><i class="bi bi-search"></i> Buscar</button></div>
    <div class="col-md-2">
        <a href="${ctx}/eventos${soloDuts ? '' : '?duts=1'}" class="btn btn-outline-success w-100">${soloDuts ? 'Ver todos' : 'Solo con DUTS'}</a></div>
</form>
<div class="row g-3">
<c:forEach var="e" items="${eventos}">
    <c:set var="inscrito" value="${misIds.contains(e.id)}"/>
    <div class="col-md-6 col-lg-4">
        <div class="card shadow-sm h-100">
            <div class="card-body">
                <div class="d-flex justify-content-between">
                    <h5 class="card-title"><c:out value="${e.nombre}"/></h5>
                    <c:if test="${e.daDuts}"><span class="badge bg-success align-self-start">+${e.recompensaDuts} DUTS</span></c:if>
                </div>
                <p class="card-text small"><c:out value="${e.descripcion}"/></p>
                <p class="small mb-1"><i class="bi bi-calendar-event"></i> ${e.fechaTexto}</p>
                <p class="small mb-1"><i class="bi bi-geo-alt"></i> <c:out value="${e.lugar}"/></p>
                <p class="small mb-0"><i class="bi bi-people"></i> Cupos disponibles: <b>${e.cuposDisponibles}</b> / ${e.cupos}</p>
            </div>
            <div class="card-footer bg-white d-flex flex-wrap gap-1">
                <form method="post" action="${ctx}/eventos" class="d-inline">
                    <input type="hidden" name="id" value="${e.id}">
                    <c:choose>
                        <c:when test="${inscrito}">
                            <input type="hidden" name="accion" value="baja">
                            <button class="btn btn-sm btn-outline-danger">Darme de baja</button>
                        </c:when>
                        <c:when test="${e.cuposDisponibles > 0}">
                            <input type="hidden" name="accion" value="inscribir">
                            <button class="btn btn-sm btn-uts">Inscribirme</button>
                        </c:when>
                        <c:otherwise><span class="badge bg-secondary">Sin cupos</span></c:otherwise>
                    </c:choose>
                </form>
                <c:if test="${sessionScope.usuario.admin}">
                    <a href="${ctx}/eventos?accion=inscritos&id=${e.id}" class="btn btn-sm btn-outline-secondary">Inscritos</a>
                    <a href="${ctx}/eventos?accion=editar&id=${e.id}" class="btn btn-sm btn-outline-primary"><i class="bi bi-pencil"></i></a>
                    <form method="post" action="${ctx}/eventos" class="d-inline" onsubmit="return confirm('¿Eliminar este evento?')">
                        <input type="hidden" name="accion" value="eliminar"><input type="hidden" name="id" value="${e.id}">
                        <button class="btn btn-sm btn-outline-danger"><i class="bi bi-trash"></i></button>
                    </form>
                </c:if>
            </div>
        </div>
    </div>
</c:forEach>
<c:if test="${empty eventos}"><p class="text-muted">No se encontraron eventos.</p></c:if>
</div>
<%@ include file="/WEB-INF/includes/footer.jspf" %>

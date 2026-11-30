<c:set var="titulo" value="Inicio"/>
<%@ include file="/WEB-INF/includes/header.jspf" %>
<h3 class="titulo mb-4">Hola, <c:out value="${sessionScope.usuario.nombre}"/> 👋</h3>
<div class="row g-3 mb-4">
    <div class="col-md-4">
        <div class="card card-saldo shadow-sm h-100"><div class="card-body">
            <div class="small">Saldo actual</div>
            <div class="display-6 fw-bold">${saldo} <small class="fs-5">DUTS</small></div>
            <a href="${ctx}/enviar" class="btn btn-light btn-sm mt-2">Enviar DUTS</a>
        </div></div>
    </div>
    <div class="col-md-4">
        <div class="card shadow-sm h-100"><div class="card-body">
            <div class="small text-muted">Movimientos registrados</div>
            <div class="display-6 fw-bold">${totalMovimientos}</div>
            <a href="${ctx}/movimientos" class="small">Ver historial</a>
        </div></div>
    </div>
    <div class="col-md-4">
        <div class="card shadow-sm h-100"><div class="card-body">
            <div class="small text-muted">Eventos inscritos</div>
            <div class="display-6 fw-bold">${misEventos}</div>
            <a href="${ctx}/mis-eventos" class="small">Ver mis eventos</a>
        </div></div>
    </div>
</div>
<div class="row g-3">
    <div class="col-lg-6">
        <div class="card shadow-sm"><div class="card-header bg-white fw-bold">Últimos movimientos</div>
            <ul class="list-group list-group-flush">
                <c:forEach var="m" items="${ultimos}">
                    <li class="list-group-item d-flex justify-content-between">
                        <span><span class="badge bg-secondary">${m.tipo}</span> <c:out value="${m.descripcion}"/><br>
                            <small class="text-muted">${m.fechaTexto}</small></span>
                        <span class="${m.entrada ? 'entrada' : 'salida'}">${m.entrada ? '+' : '-'}${m.monto}</span>
                    </li>
                </c:forEach>
                <c:if test="${empty ultimos}"><li class="list-group-item text-muted">Sin movimientos.</li></c:if>
            </ul>
        </div>
    </div>
    <div class="col-lg-6">
        <div class="card shadow-sm"><div class="card-header bg-white fw-bold">¿Dónde obtener DUTS?</div>
            <ul class="list-group list-group-flush">
                <c:forEach var="e" items="${eventosDuts}" end="4">
                    <li class="list-group-item d-flex justify-content-between">
                        <span><c:out value="${e.nombre}"/><br><small class="text-muted">${e.fechaTexto} · <c:out value="${e.lugar}"/></small></span>
                        <span class="badge bg-success align-self-center">+${e.recompensaDuts} DUTS</span>
                    </li>
                </c:forEach>
                <c:if test="${empty eventosDuts}"><li class="list-group-item text-muted">No hay eventos con DUTS.</li></c:if>
            </ul>
            <div class="card-footer bg-white"><a href="${ctx}/eventos?duts=1" class="small">Ver todos</a></div>
        </div>
    </div>
</div>
<%@ include file="/WEB-INF/includes/footer.jspf" %>

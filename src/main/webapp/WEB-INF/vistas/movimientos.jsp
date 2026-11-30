<c:set var="titulo" value="Movimientos"/>
<%@ include file="/WEB-INF/includes/header.jspf" %>
<div class="d-flex justify-content-between align-items-center mb-3">
    <h3 class="titulo mb-0">Mis movimientos DUTS</h3>
    <div><span class="me-3">Saldo: <b class="text-success">${saldo} DUTS</b></span>
        <a href="${ctx}/movimientos?accion=nuevo" class="btn btn-uts"><i class="bi bi-plus-lg"></i> Nuevo</a></div>
</div>
<form class="row g-2 mb-3" method="get" action="${ctx}/movimientos">
    <div class="col-md-3"><label class="form-label small">Desde</label>
        <input type="date" name="desde" class="form-control" value="${param.desde}"></div>
    <div class="col-md-3"><label class="form-label small">Hasta</label>
        <input type="date" name="hasta" class="form-control" value="${param.hasta}"></div>
    <div class="col-md-3"><label class="form-label small">Tipo</label>
        <select name="tipo" class="form-select">
            <option value="">Todos</option>
            <c:forEach var="t" items="INGRESO,EGRESO,ENVIADO,RECIBIDO,EVENTO">
                <option ${param.tipo == t ? 'selected' : ''}>${t}</option>
            </c:forEach>
        </select></div>
    <div class="col-md-3 d-flex align-items-end gap-2">
        <button class="btn btn-outline-primary w-100">Filtrar</button>
        <a href="${ctx}/movimientos" class="btn btn-outline-secondary">Limpiar</a></div>
</form>
<div class="card shadow-sm"><div class="table-responsive">
<table class="table table-hover mb-0 align-middle">
    <thead class="table-light"><tr><th>Fecha</th><th>Tipo</th><th>Descripción</th><th class="text-end">Monto</th><th></th></tr></thead>
    <tbody>
    <c:forEach var="m" items="${movimientos}">
        <tr>
            <td>${m.fechaTexto}</td>
            <td><span class="badge bg-secondary">${m.tipo}</span></td>
            <td><c:out value="${m.descripcion}"/></td>
            <td class="text-end ${m.entrada ? 'entrada' : 'salida'}">${m.entrada ? '+' : '-'}${m.monto}</td>
            <td class="text-end">
                <c:if test="${m.editable}">
                    <a href="${ctx}/movimientos?accion=editar&id=${m.id}" class="btn btn-sm btn-outline-primary"><i class="bi bi-pencil"></i></a>
                    <form method="post" action="${ctx}/movimientos" class="d-inline" onsubmit="return confirm('¿Eliminar este movimiento?')">
                        <input type="hidden" name="accion" value="eliminar"><input type="hidden" name="id" value="${m.id}">
                        <button class="btn btn-sm btn-outline-danger"><i class="bi bi-trash"></i></button>
                    </form>
                </c:if>
            </td>
        </tr>
    </c:forEach>
    <c:if test="${empty movimientos}"><tr><td colspan="5" class="text-center text-muted py-4">No hay movimientos.</td></tr></c:if>
    </tbody>
</table>
</div></div>
<%@ include file="/WEB-INF/includes/footer.jspf" %>

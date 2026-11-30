<c:set var="titulo" value="Promedios"/>
<%@ include file="/WEB-INF/includes/header.jspf" %>
<h3 class="titulo mb-3">DUTS promedio</h3>
<ul class="nav nav-pills mb-3">
    <li class="nav-item"><a class="nav-link ${periodo == 'semana' ? 'active' : ''}" href="${ctx}/estadisticas?periodo=semana">Por semana</a></li>
    <li class="nav-item"><a class="nav-link ${periodo == 'mes' ? 'active' : ''}" href="${ctx}/estadisticas?periodo=mes">Por mes</a></li>
    <li class="nav-item"><a class="nav-link ${periodo == 'semestre' ? 'active' : ''}" href="${ctx}/estadisticas?periodo=semestre">Por semestre</a></li>
    <li class="nav-item"><a class="nav-link ${periodo == 'anio' ? 'active' : ''}" href="${ctx}/estadisticas?periodo=anio">Por año</a></li>
</ul>
<div class="row g-3 mb-3">
    <div class="col-md-3"><div class="card card-saldo shadow-sm"><div class="card-body">
        <div class="small">Saldo actual</div><div class="fs-3 fw-bold">${saldo}</div></div></div></div>
    <div class="col-md-3"><div class="card shadow-sm"><div class="card-body">
        <div class="small text-muted">Promedio ingresos</div><div class="fs-3 fw-bold entrada">${promIngresos}</div></div></div></div>
    <div class="col-md-3"><div class="card shadow-sm"><div class="card-body">
        <div class="small text-muted">Promedio egresos</div><div class="fs-3 fw-bold salida">${promEgresos}</div></div></div></div>
    <div class="col-md-3"><div class="card shadow-sm"><div class="card-body">
        <div class="small text-muted">Promedio neto</div><div class="fs-3 fw-bold">${promNeto}</div></div></div></div>
</div>
<div class="card shadow-sm"><div class="table-responsive">
<table class="table mb-0">
    <thead class="table-light"><tr><th>Periodo</th><th class="text-end">Ingresos</th><th class="text-end">Egresos</th><th class="text-end">Neto</th></tr></thead>
    <tbody>
    <c:forEach var="r" items="${resumen}">
        <tr><td>${r.periodo}</td><td class="text-end entrada">${r.ingresos}</td>
            <td class="text-end salida">${r.egresos}</td><td class="text-end fw-bold">${r.neto}</td></tr>
    </c:forEach>
    <c:if test="${empty resumen}"><tr><td colspan="4" class="text-center text-muted py-4">Sin datos.</td></tr></c:if>
    </tbody>
</table>
</div></div>
<p class="small text-muted mt-2">El promedio se calcula sobre los periodos en los que hubo movimientos.</p>
<%@ include file="/WEB-INF/includes/footer.jspf" %>

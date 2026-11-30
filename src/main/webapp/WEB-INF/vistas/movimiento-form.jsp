<c:set var="titulo" value="Movimiento"/>
<%@ include file="/WEB-INF/includes/header.jspf" %>
<div class="card shadow-sm mx-auto" style="max-width:520px">
    <div class="card-body p-4">
        <h4 class="titulo mb-3">${empty mov ? 'Nuevo movimiento' : 'Editar movimiento'}</h4>
        <form method="post" action="${ctx}/movimientos">
            <input type="hidden" name="accion" value="guardar">
            <input type="hidden" name="id" value="${empty mov ? 0 : mov.id}">
            <div class="mb-3"><label class="form-label">Tipo</label>
                <select name="tipo" class="form-select">
                    <option value="INGRESO" ${mov.tipo == 'INGRESO' ? 'selected' : ''}>INGRESO (suma DUTS)</option>
                    <option value="EGRESO" ${mov.tipo == 'EGRESO' ? 'selected' : ''}>EGRESO (gasto de DUTS)</option>
                </select></div>
            <div class="mb-3"><label class="form-label">Monto</label>
                <input type="number" step="0.01" min="0.01" name="monto" class="form-control" required value="${mov.monto}"></div>
            <div class="mb-3"><label class="form-label">Descripción</label>
                <input name="descripcion" class="form-control" maxlength="255" value="<c:out value='${mov.descripcion}'/>"></div>
            <button class="btn btn-uts">Guardar</button>
            <a href="${ctx}/movimientos" class="btn btn-outline-secondary">Cancelar</a>
        </form>
    </div>
</div>
<%@ include file="/WEB-INF/includes/footer.jspf" %>

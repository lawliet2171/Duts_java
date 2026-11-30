<c:set var="titulo" value="Evento"/>
<%@ include file="/WEB-INF/includes/header.jspf" %>
<div class="card shadow-sm mx-auto" style="max-width:640px">
    <div class="card-body p-4">
        <h4 class="titulo mb-3">${empty evento ? 'Nuevo evento' : 'Editar evento'}</h4>
        <form method="post" action="${ctx}/eventos">
            <input type="hidden" name="accion" value="guardar">
            <input type="hidden" name="id" value="${empty evento ? 0 : evento.id}">
            <div class="mb-3"><label class="form-label">Nombre *</label>
                <input name="nombre" class="form-control" required maxlength="150" value="<c:out value='${evento.nombre}'/>"></div>
            <div class="mb-3"><label class="form-label">Descripción</label>
                <textarea name="descripcion" class="form-control" rows="3"><c:out value="${evento.descripcion}"/></textarea></div>
            <div class="mb-3"><label class="form-label">Lugar</label>
                <input name="lugar" class="form-control" maxlength="150" value="<c:out value='${evento.lugar}'/>"></div>
            <div class="row g-2">
                <div class="col-md-6"><label class="form-label">Fecha y hora *</label>
                    <input type="datetime-local" name="fecha" class="form-control" required value="${evento.fechaInput}"></div>
                <div class="col-md-3"><label class="form-label">Cupos *</label>
                    <input type="number" min="1" name="cupos" class="form-control" required value="${empty evento ? 50 : evento.cupos}"></div>
                <div class="col-md-3"><label class="form-label">DUTS que otorga</label>
                    <input type="number" min="0" step="0.01" name="recompensa" class="form-control" value="${empty evento ? 0 : evento.recompensaDuts}"></div>
            </div>
            <p class="small text-muted mt-1">Deje 0 si el evento no entrega DUTS.</p>
            <button class="btn btn-uts">Guardar</button>
            <a href="${ctx}/eventos" class="btn btn-outline-secondary">Cancelar</a>
        </form>
    </div>
</div>
<%@ include file="/WEB-INF/includes/footer.jspf" %>

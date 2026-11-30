<c:set var="titulo" value="Enviar DUTS"/>
<%@ include file="/WEB-INF/includes/header.jspf" %>
<div class="card shadow-sm mx-auto" style="max-width:520px">
    <div class="card-body p-4">
        <h4 class="titulo mb-1"><i class="bi bi-send"></i> Enviar DUTS</h4>
        <p class="text-muted">Saldo disponible: <b class="text-success">${saldo} DUTS</b></p>
        <form method="post" action="${ctx}/enviar" onsubmit="return confirm('¿Confirmas el envío?')">
            <div class="mb-3"><label class="form-label">Correo o código del destinatario</label>
                <input name="destino" class="form-control" required></div>
            <div class="mb-3"><label class="form-label">Monto</label>
                <input type="number" step="0.01" min="0.01" max="${saldo}" name="monto" class="form-control" required></div>
            <div class="mb-3"><label class="form-label">Nota (opcional)</label>
                <input name="nota" class="form-control" maxlength="100"></div>
            <button class="btn btn-uts w-100">Enviar</button>
        </form>
    </div>
</div>
<%@ include file="/WEB-INF/includes/footer.jspf" %>

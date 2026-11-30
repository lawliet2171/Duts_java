<c:set var="titulo" value="Mi perfil"/>
<%@ include file="/WEB-INF/includes/header.jspf" %>
<c:set var="u" value="${sessionScope.usuario}"/>
<h3 class="titulo mb-4">Mi perfil</h3>
<div class="row g-3">
    <div class="col-lg-4">
        <div class="card shadow-sm text-center"><div class="card-body">
            <i class="bi bi-person-circle display-1 text-secondary"></i>
            <h5 class="mt-2"><c:out value="${u.nombre}"/></h5>
            <p class="text-muted mb-1">Código: <c:out value="${u.codigo}"/></p>
            <p class="text-muted mb-1"><c:out value="${u.correo}"/></p>
            <p class="text-muted mb-1"><c:out value="${u.programa}"/></p>
            <p class="mb-1"><span class="badge bg-info text-dark">${u.rol}</span></p>
            <p class="small text-muted">Registrado: ${fn:substring(u.fechaRegistro, 0, 10)}</p>
            <hr><div class="fs-4 fw-bold text-success">${saldo} DUTS</div>
        </div></div>
    </div>
    <div class="col-lg-8">
        <div class="card shadow-sm mb-3"><div class="card-header bg-white fw-bold">Editar datos</div><div class="card-body">
            <form method="post" action="${ctx}/perfil">
                <input type="hidden" name="accion" value="actualizar">
                <div class="row g-2">
                    <div class="col-md-6"><label class="form-label">Nombre</label>
                        <input name="nombre" class="form-control" required value="<c:out value='${u.nombre}'/>"></div>
                    <div class="col-md-6"><label class="form-label">Correo</label>
                        <input type="email" name="correo" class="form-control" required value="<c:out value='${u.correo}'/>"></div>
                    <div class="col-12"><label class="form-label">Programa</label>
                        <input name="programa" class="form-control" value="<c:out value='${u.programa}'/>"></div>
                </div>
                <button class="btn btn-uts mt-3">Guardar cambios</button>
            </form>
        </div></div>
        <div class="card shadow-sm"><div class="card-header bg-white fw-bold">Cambiar contraseña</div><div class="card-body">
            <form method="post" action="${ctx}/perfil">
                <input type="hidden" name="accion" value="password">
                <div class="row g-2">
                    <div class="col-md-6"><label class="form-label">Contraseña actual</label>
                        <input type="password" name="actual" class="form-control" required></div>
                    <div class="col-md-6"><label class="form-label">Nueva contraseña</label>
                        <input type="password" name="nueva" class="form-control" minlength="6" required></div>
                </div>
                <button class="btn btn-outline-secondary mt-3">Actualizar contraseña</button>
            </form>
        </div></div>
    </div>
</div>
<%@ include file="/WEB-INF/includes/footer.jspf" %>

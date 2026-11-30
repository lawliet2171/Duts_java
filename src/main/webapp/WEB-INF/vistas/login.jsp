<c:set var="titulo" value="Iniciar sesión"/>
<%@ include file="/WEB-INF/includes/header.jspf" %>
<div class="auth-box card shadow-sm">
    <div class="card-body p-4">
        <h2 class="titulo text-center mb-1"><i class="bi bi-coin"></i> DUTS</h2>
        <p class="text-center text-muted">Dinero Digital UTS</p>
        <c:if test="${not empty error}"><div class="alert alert-danger">${error}</div></c:if>
        <form method="post" action="${ctx}/login">
            <div class="mb-3">
                <label class="form-label">Correo</label>
                <input type="email" name="correo" class="form-control" required value="<c:out value='${param.correo}'/>">
            </div>
            <div class="mb-3">
                <label class="form-label">Contraseña</label>
                <input type="password" name="password" class="form-control" required>
            </div>
            <button class="btn btn-uts w-100">Ingresar</button>
        </form>
        <p class="text-center mt-3 mb-0">¿No tienes cuenta? <a href="${ctx}/registro">Regístrate</a></p>
    </div>
</div>
<%@ include file="/WEB-INF/includes/footer.jspf" %>

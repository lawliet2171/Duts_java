<c:set var="titulo" value="Registro"/>
<%@ include file="/WEB-INF/includes/header.jspf" %>
<div class="auth-box card shadow-sm">
    <div class="card-body p-4">
        <h3 class="titulo text-center mb-3">Crear cuenta</h3>
        <c:if test="${not empty error}"><div class="alert alert-danger">${error}</div></c:if>
        <form method="post" action="${ctx}/registro">
            <div class="mb-2"><label class="form-label">Nombre completo *</label>
                <input name="nombre" class="form-control" required value="<c:out value='${param.nombre}'/>"></div>
            <div class="mb-2"><label class="form-label">Código estudiantil *</label>
                <input name="codigo" class="form-control" required value="<c:out value='${param.codigo}'/>"></div>
            <div class="mb-2"><label class="form-label">Correo *</label>
                <input type="email" name="correo" class="form-control" required value="<c:out value='${param.correo}'/>"></div>
            <div class="mb-2"><label class="form-label">Programa académico</label>
                <input name="programa" class="form-control" value="<c:out value='${param.programa}'/>"></div>
            <div class="mb-2"><label class="form-label">Contraseña * (mín. 6)</label>
                <input type="password" name="password" class="form-control" minlength="6" required></div>
            <div class="mb-3"><label class="form-label">Confirmar contraseña *</label>
                <input type="password" name="confirmar" class="form-control" minlength="6" required></div>
            <button class="btn btn-uts w-100">Registrarme</button>
        </form>
        <p class="text-center mt-3 mb-0">¿Ya tienes cuenta? <a href="${ctx}/login">Inicia sesión</a></p>
    </div>
</div>
<%@ include file="/WEB-INF/includes/footer.jspf" %>

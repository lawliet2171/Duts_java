<%@ page isErrorPage="true" %>
<c:set var="titulo" value="Error"/>
<%@ include file="/WEB-INF/includes/header.jspf" %>
<div class="text-center py-5">
    <h1 class="display-4 text-danger"><i class="bi bi-exclamation-triangle"></i></h1>
    <h3>Ocurrió un problema</h3>
    <p class="text-muted">La página no existe o hubo un error al procesar la solicitud.</p>
    <c:if test="${not empty detalle}"><p class="small text-muted">Detalle: <c:out value="${detalle}"/></p></c:if>
    <a href="${ctx}/inicio" class="btn btn-uts">Volver al inicio</a>
</div>
<%@ include file="/WEB-INF/includes/footer.jspf" %>

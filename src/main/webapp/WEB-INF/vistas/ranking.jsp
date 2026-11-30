<c:set var="titulo" value="Ranking"/>
<%@ include file="/WEB-INF/includes/header.jspf" %>
<h3 class="titulo mb-3"><i class="bi bi-trophy"></i> Top 10 estudiantes con más DUTS</h3>
<div class="card shadow-sm mx-auto" style="max-width:700px">
<table class="table mb-0">
    <thead class="table-light"><tr><th>#</th><th>Estudiante</th><th>Programa</th><th class="text-end">DUTS</th></tr></thead>
    <tbody>
    <c:forEach var="r" items="${ranking}" varStatus="st">
        <tr><td>${st.index + 1}</td><td><c:out value="${r[0]}"/></td><td class="small"><c:out value="${r[1]}"/></td>
            <td class="text-end fw-bold">${r[2]}</td></tr>
    </c:forEach>
    </tbody>
</table>
</div>
<%@ include file="/WEB-INF/includes/footer.jspf" %>

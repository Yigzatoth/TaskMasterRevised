<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%-- Importa a tua classe Task diretamente --%>
<%@ page import="GuiFormulario.Modelos.Task" %>

<%
    // Recupera o objeto da sessão (o teu Bean)
    Task bean = (Task) session.getAttribute("taskBean");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Task Details</title>
</head>
<body>
    <h1>Detalhes da Tarefa</h1>
    
    <%-- Se o bean existir, mostra os dados --%>
    <% if (bean != null) { %>
        <p>A tua entrada foi: <%= bean.getMiscellaneous() %></p>
    <% } else { %>
        <p>Nenhuma tarefa encontrada na sessão.</p>
    <% } %>
</body>
</html>
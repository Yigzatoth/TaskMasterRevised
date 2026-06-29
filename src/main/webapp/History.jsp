<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="GuiFormulario.Modelos.Task" %>
<%@ page import="GuiFormulario.Persistencia.HistoryManager" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Histórico de Tarefas</title>
</head>
<body>
    <h1>Histórico de Tarefas (.ser)</h1>
    
    <%
        // Executa o método que varre a pasta absoluta configurada nas tuas constants
        List<Task> listaTarefas = HistoryManager.carregarTodasAsFichas();
    %>

    <table border="1" cellpadding="5">
        <thead>
            <tr>
                <th>Nº Série</th>
                <th>Conteúdo (Miscellaneous)</th>
            </tr>
        </thead>
        <tbody>
            <% 
            if (listaTarefas != null && !listaTarefas.isEmpty()) {
                for (Task t : listaTarefas) { 
            %>
                <tr>
                    <td><%= t.getSerialNr() %></td>
                    <td><%= t.getMiscellaneous() %></td>
                </tr>
            <% 
                }
            } else { 
            %>
                <tr>
                    <td colspan="2">Nenhum ficheiro .ser encontrado na pasta de gravação.</td>
                </tr>
            <% } %>
        </tbody>
    </table>

    <br>
    <a href="index.jsp">Voltar ao Formulário</a>
</body>
</html>
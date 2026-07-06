<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="GuiFormulario.Modelos.Task" %>
<%@ page import="GuiFormulario.Persistencia.ConfigManager" %>
<% 
    Task task = null;
    String serialParam = request.getParameter("serial");
    
    // Wenn eine Seriennummer im Link ist, lade die Aufgabe aus der Datenbank/Datei
    if (serialParam != null && !serialParam.isEmpty()) {
        try {
            int serialNr = Integer.parseInt(serialParam);
            task = ConfigManager.getTaskDAO().load(serialNr);
            if (task != null) {
                // Aktualisiere die Session, damit "Back and Change" funktioniert
                session.setAttribute("taskBean", task); 
            }
        } catch (Exception e) {}
    } else {
        // Lade aus der Session (Standardverhalten nach dem Submit)
        task = (Task) session.getAttribute("taskBean"); 
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Task Briefing</title>
    <%@ include file="common_head.jsp" %>
    <style>
        @media print { .no-print { display: none; } }
    </style>
</head>
<body>
    <% if (task != null) { %>
        <div class="section" style="width: 600px; margin: auto;">
            <h1>Task Briefing #<%= String.format("%04d", task.getSerialNr()) %></h1>
            <p><strong>Date:</strong> <%= task.getDate() %></p>
            <p><strong>Who:</strong> <%= task.getPerson().getRelation() %> (<%= task.getPerson().getName() %>)</p>
            <p><strong>Activity:</strong> <%= task.getActivity().getActivityType() %></p>
            <p><strong>Duration:</strong> <%= task.getDuration() %> minutos</p>
            <p><strong>Misc:</strong> <%= task.getMiscellaneous() %></p>
            <p><strong>Items:</strong> 
            <% 
                if (task.getItems() != null && !task.getItems().isEmpty()) {
                    for (int i = 0; i < task.getItems().size(); i++) {
                        out.print(task.getItems().get(i).getItemName());
                        if (i < task.getItems().size() - 1) {
                            out.print(", ");
                        }
                    }
                } else {
                    out.print("None");
                }
            %>
            </p>
        </div>
        
        <div class="no-print" style="text-align: center; margin-top: 20px;">
            <button onclick="window.print()">Print</button>
            
            <!-- Botão Back and change: envia para o index com parâmetros de modificação -->
            <button onclick="window.location.href='index.jsp?mode=modify&serial=<%= task.getSerialNr() %>'">
                Back and Change
            </button>

            <!-- Botão New Task: envia para o index em modo limpo -->
            <button onclick="window.location.href='index.jsp'">
                New Task (Clean Form)
            </button>
        </div>
    <% } else { %>
        <p style="text-align:center; color:red;">Error: Task was not found in this session.</p>
        <div style="text-align:center;"><a href="index.jsp">Back</a></div>
    <% } %>
</body>
</html>
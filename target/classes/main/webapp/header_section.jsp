<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.time.LocalDate"%>
<%@ page import="java.time.format.DateTimeFormatter"%>
<%@ page import="GuiFormulario.Persistencia.SerialManager"%>

<div class="section">
    <h2>Task/activity log - <%= java.time.LocalDate.now().format(java.time.format.DateTimeFormatter.ofPattern("dd.MM.yyyy")) %></h2>
    
    <label>Entry type:</label>
    <!-- O onchange aqui dispara a função que está no index.jsp -->
    <select name="entryType" id="entryTypeId" onchange="alternarModoEntrada()">
        <option value="New entry">New entry</option>
        <option value="Modify entry">Modify entry</option>
    </select>
    
    <label>Serial:</label>
    <!-- Este container mostra o número automático -->
    <span id="serialNewContainer" style="display: inline;">
        <%= String.format("%04d", SerialManager.obterProximoSerial()) %>
    </span>
    
    <!-- Este container está escondido por defeito e só abre com o JS -->
    <span id="serialModifyContainer" style="display: none;">
        <input type="number" name="serialModify" id="serialInputId" style="width: 80px;" placeholder="Ex: 0012">
    </span>

    <label for="taskDateId">Task Date:</label>
    <input type="date" name="taskDate" id="taskDateId" required>
</div>
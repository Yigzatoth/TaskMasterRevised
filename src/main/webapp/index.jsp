<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="GuiFormulario.Modelos.Task"%>
<%@ page import="GuiFormulario.Design.GuiConstants"%>
<%@ page import="GuiFormulario.Persistencia.ConfigManager" %>

<%
// Espelho da logica de injeccao do RootPanel
Task taskToInject = null;
String mode = request.getParameter("mode");
String serialStr = request.getParameter("serial");

if ("modify".equals(mode) && serialStr != null) {
    try {
        taskToInject = ConfigManager.getTaskDAO().load(Integer.parseInt(serialStr));
    } catch (Exception e) {}
}


%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>TaskMasterRevised</title>
<%@ include file="common_head.jsp" %>
<script>
    window.onload = function() {
        const urlParams = new URLSearchParams(window.location.search);
        const mode = urlParams.get('mode');

        if (mode === 'modify') {
            document.getElementById("entryTypeId").value = "Modify entry";
            document.getElementById("serialInputId").value = urlParams.get('serial');
            alternarModoEntrada();

            <% if (taskToInject != null) { %>
                // Injetar Data
                document.getElementById("taskDateId").value = "<%= taskToInject.getDate() != null ? new java.sql.Date(taskToInject.getDate().getTime()).toString() : "" %>";

                // Injetar Quem
                document.getElementById("comboRelationId").value = "<%= taskToInject.getPerson().getRelation() %>";
                document.getElementById("personNameId").value = "<%= taskToInject.getPerson().getName() %>";

                // Injetar Atividade
                <% if (taskToInject.getActivity().isRegular()) { %>
                    document.getElementById("radioRegularYes").checked = true;
                    document.getElementById("radioRegularNo").checked = false;
                    alternarPainelAtividades();
                    document.getElementById("comboRegularActivity").value = "<%= taskToInject.getActivity().getActivityType() %>";
                <% } else { %>
                    document.getElementById("radioRegularYes").checked = false;
                    document.getElementById("radioRegularNo").checked = true;
                    alternarPainelAtividades();
                    
                    <%
                       String rAct = taskToInject.getActivity().getActivityType();
                       String bAct = rAct;
                       String dAct = "";
                       if (rAct != null && rAct.contains(" (")) {
                           String[] p = rAct.split(" \\(");
                           bAct = p[0];
                           dAct = p.length > 1 ? p[1].replace(")", "") : "";
                       }
                    %>
                    document.getElementById("comboOccasionalActivity").value = "<%= bAct %>";
                    verificarOutros();
                    <% if ("Others".equals(bAct)) { %>
                        document.getElementById("activityOthersId").value = "<%= dAct %>";
                    <% } %>
                <% } %>

                // Injetar Duração
                document.getElementById("durationId").value = "<%= taskToInject.getDuration() %>";
                
                // Injetar Diversos
                <% String miscStr = taskToInject.getMiscellaneous() != null ? taskToInject.getMiscellaneous().replace("\n", "\\n").replace("\r", "").replace("\"", "\\\"") : ""; %>
                document.getElementById("textInputId").value = "<%= miscStr %>";

                // Injetar Items
                <%
                boolean w = false, f = false, t = false, id = false;
                if (taskToInject.getItems() != null) {
                    for (GuiFormulario.Modelos.Item i : taskToInject.getItems()) {
                        if (i.getIdItem() == GuiFormulario.Modelos.Item.ID_WATER) w = true;
                        if (i.getIdItem() == GuiFormulario.Modelos.Item.ID_FOOD) f = true;
                        if (i.getIdItem() == GuiFormulario.Modelos.Item.ID_TICKETS) t = true;
                        if (i.getIdItem() == GuiFormulario.Modelos.Item.ID_ID) id = true;
                    }
                }
                %>
                document.getElementById("chkWaterId").checked = <%= w %>;
                document.getElementById("chkFoodId").checked = <%= f %>;
                document.getElementById("chkTicketsId").checked = <%= t %>;
                document.getElementById("chkIdCardId").checked = <%= id %>;
            <% } %>

        } else if (mode === 'new') {
            startNewTask();
        }
    };
</script>

<script>
	// Validação antes do envio
	function verificarInput() {

		// Se estiver em modo de modificação, tem de preencher o serial
		var entryType = document.getElementById("entryTypeId").value;
		var serialInput = document.getElementById("serialInputId").value;
		if (entryType === "Modify entry" && serialInput.trim() === "") {
			alert("Por favor, insere o número de série da tarefa que queres modificar.");
			return false;
		}

		return true;
	}

	// Lógica para alternar entre "New Entry" e "Modify Entry"
	function alternarModoEntrada() {
		var combo = document.getElementById("entryTypeId");
		var containerNew = document.getElementById("serialNewContainer");
		var containerModify = document.getElementById("serialModifyContainer");

		if (combo.value === "Modify entry") {
			containerNew.style.display = "none";
			containerModify.style.display = "inline";
		} else {
			containerNew.style.display = "inline";
			containerModify.style.display = "none";
			document.getElementById("serialInputId").value = "";
		}
	}

	// Lógica para mostrar/esconder Atividades
	function alternarPainelAtividades() {
		var isRegular = document.getElementById("radioRegularYes").checked;
		var divRegular = document.getElementById("divRegular");
		var divOccasional = document.getElementById("divOccasional");

		if (isRegular) {
			divRegular.style.display = "block";
			divOccasional.style.display = "none";
		} else {
			divRegular.style.display = "none";
			divOccasional.style.display = "block";
		}
	}

	// Lógica para o campo "Others" nas atividades ocasionais
	function verificarOutros() {
		var combo = document.getElementById("comboOccasionalActivity");
		var txtOutros = document.getElementById("activityOthersId");

		// Se selecionarem "Others", mostramos o campo de texto
		if (combo.value === "Others") {
			txtOutros.style.display = "inline";
		} else {
			txtOutros.style.display = "none";
			txtOutros.value = ""; // Limpa o texto se esconderem
		}
	}

	// Limpeza total do formulário (Lado do Cliente)
	function startNewTask() {
		// Reset Cabeçalho
		document.getElementById("entryTypeId").selectedIndex = 0;
		alternarModoEntrada();
		document.getElementById("taskDateId").value = "";

		// Reset Quem
		document.getElementById("comboRelationId").selectedIndex = 0;
		document.getElementById("personNameId").value = "";

		// Reset Atividade
		document.getElementById("radioRegularYes").checked = true;
		document.getElementById("radioRegularNo").checked = false;
		alternarPainelAtividades();
		document.getElementById("comboRegularActivity").selectedIndex = 0;
		document.getElementById("comboOccasionalActivity").selectedIndex = 0;
		document.getElementById("activityOthersId").value = "";
		document.getElementById("activityOthersId").style.display = "none";

		// Reset Duração e Itens
		document.getElementById("durationId").selectedIndex = 0;
		document.getElementById("chkWaterId").checked = false;
		document.getElementById("chkFoodId").checked = false;
		document.getElementById("chkTicketsId").checked = false;
		document.getElementById("chkIdCardId").checked = false;
		document.getElementById("textInputId").value = "";
	}
</script>
</head>
<body>
	<h1>TaskMasterRevised</h1>

	<form action="IndexServlet" method="post"
		onsubmit="return verificarInput()">

		<%@ include file="header_section.jsp"%>
		<%@ include file="who_section.jsp"%>
		<%@ include file="activity_section.jsp"%>
		<%@ include file="duration_section.jsp"%>
		<%@ include file="items_section.jsp"%>
		
		<div style="display: flex; gap: 15px; margin-top: 20px;">
			<input type="submit" value="Submit Task"
				style="padding: 10px 20px; font-weight: bold;" />

			<button type="button" onclick="window.location.href='History.jsp'"
				style="padding: 10px 20px; font-weight: bold;">Task History</button>
		</div>

	</form>

</body>
</html>


</html>

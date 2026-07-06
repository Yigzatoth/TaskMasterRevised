<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="GuiFormulario.Modelos.Task"%>
<%@ page import="GuiFormulario.Persistencia.HistoryManager"%>
<%@ page import="java.text.SimpleDateFormat"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Task History</title>
<%@ include file="common_head.jsp" %>
</head>
<body>
	<h1>Save data list</h1>

	<%
	List<Task> listaTarefas = HistoryManager.carregarTodasAsFichas();
	SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy");
	%>

	<table border="1" cellpadding="8" cellspacing="0">
		<thead style="background-color: #f2f2f2;">
			<tr>
				<th>Serial Nr</th>
				<th>Person</th>
				<th>Activity</th>
				<th>Date</th>
				<th>More</th>
			</tr>
		</thead>
		<tbody>
			<%
			if (listaTarefas != null && !listaTarefas.isEmpty()) {
				for (Task t : listaTarefas) {
			%>
			<tr>
				<td align="center"><strong><%=String.format("%04d", t.getSerialNr())%></strong></td>
				<td><%=(t.getPerson() != null) ? t.getPerson().getRelation() : "Unspecified"%>
					<%=(t.getPerson() != null && !t.getPerson().getName().isEmpty()) ? " (" + t.getPerson().getName() + ")" : ""%>
				</td>
				<td><%=(t.getActivity() != null) ? t.getActivity().getActivityType() : "Unknown"%>
				</td>
				<td><%=(t.getDate() != null) ? sdf.format(t.getDate()) : "No date"%></td>
				<td align="center">
					<form action="NextPage.jsp" method="get" style="margin: 0;">
						<button type="submit" name="serial" value="<%=t.getSerialNr()%>">More Info</button>
					</form>
				</td>
			</tr>
			<%
			}
			} else {
			%>
			<tr>
				<td colspan="5" align="center" style="color: red; padding: 15px;">
					Nenhum ficheiro binário (.ser) encontrado na pasta de gravação configurada.</td>
			</tr>
			<%
			}
			%>
		</tbody>
	</table>

	<br>
	<br>
	<button type="button" onclick="window.location.href='index.jsp'">Voltar ao Formulário Inicial</button>
</body>
</html>
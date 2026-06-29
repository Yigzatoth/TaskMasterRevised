<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>TaskMasterRevised</title>
<script>
	function verificarInput() {
		// Vai buscar o valor que está no campo de texto
		var campoTexto = document.getElementsByName("textInput")[0].value;

		// Verifica se o campo está vazio (o trim() ignora espaços em branco)
		if (campoTexto.trim() === "") {
			alert("Por favor, escreve alguma coisa antes de submeteres a tarefa!");
			return false; // Bloqueia a comunicação com o servidor
		}
		return true; // Permite o envio para o Servlet
	}
</script>
</head>
<body>
	<h1>Welcome to my project, the TaskMasterRevised!</h1>
	<p>
		First of, the idea behind this project is to help planing the daily
		life of a "neurodivergent" family. <br> Above all it was planed
		to my family, but of course with the proper adaptations it can be used
		by other people. <br> Please let me Know if you have and input.<br>
	</p>
	<form action="IndexServlet" method="post"
		onsubmit="return verificarInput()">
		<input type="text" name="textInput" size="40"> <input
			type="submit" value="Submit" /> <br> <a href="History.jsp">Consultar
			Histórico de Tarefas</a>
	</form>
</body>
</html>







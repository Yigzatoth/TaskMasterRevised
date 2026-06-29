package servlets;

import java.io.IOException;

import GuiFormulario.Design.GuiConstants;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class indexServlet
 */
@WebServlet("/IndexServlet")
public class IndexServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public IndexServlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doPost(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		// 1. Instancia o teu modelo
		GuiFormulario.Modelos.Task task = new GuiFormulario.Modelos.Task();

		// 2. Preenche os dados a partir do formulário
		task.setMiscellaneous(request.getParameter("textInput"));

		// 3. Define o número de série (Fundamental para o SaveManager gerar o ficheiro
		// .ser)
		int novoSerial = GuiFormulario.Persistencia.SerialManager.obterProximoSerial();
		task.setSerialNr(novoSerial);

		// Atualiza o ficheiro contador.txt para que a próxima tarefa receba o número
		// seguinte (ex: 2)
		GuiFormulario.Persistencia.SerialManager.atualizarContador(novoSerial);

		// 4. Chama o Proxy e manda gravar APENAS em ficheiro (true, false)
		GuiFormulario.Persistencia.TaskDAO dm = new GuiFormulario.Persistencia.DataManagerProxy();
		dm.save(task, true, false);

		// 5. Guarda o Bean na sessão
		request.getSession().setAttribute(GuiConstants.SESSION_KEY_TASK, task);

		// 6. Redirecionamento
		response.sendRedirect(request.getContextPath() + "/NextPage.jsp");
	}

}

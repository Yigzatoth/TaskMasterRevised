package servlets;

import java.io.IOException;

import GuiFormulario.Design.GuiConstants;
import GuiFormulario.Modelos.Activity;
import GuiFormulario.Modelos.Item;
import GuiFormulario.Modelos.Person;
import GuiFormulario.Modelos.Task;
import GuiFormulario.Persistencia.ConfigManager;
import GuiFormulario.Persistencia.SerialManager;
import GuiFormulario.Persistencia.TaskDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/IndexServlet")
public class IndexServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    Task task = new Task();

	    // 1. Entrada e Serial
	    String entryType = request.getParameter("entryType");
	    task.setEntryType(entryType);

	    if ("Modify entry".equals(entryType)) {
	        String serialStr = request.getParameter("serialModify");
	        task.setSerialNr(Integer.parseInt(serialStr != null ? serialStr : "-1"));
	    } else {
	        int novoSerial = SerialManager.obterProximoSerial();
	        task.setSerialNr(novoSerial);
	        SerialManager.atualizarContador(novoSerial);
	    }

	    // 2. Data e Duração
	    try {
	        String dateStr = request.getParameter("taskDate");
	        if (dateStr != null && !dateStr.isEmpty()) {
	            task.setDate(java.sql.Date.valueOf(dateStr));
	        }
	        task.setDuration(Integer.parseInt(request.getParameter("duration")));
	    } catch (Exception e) {
	        task.setDuration(1); // Default seguro
	    }

	    // 3. Pessoa (Lógica replicada do PersonTextCombo)
	    String nomePessoa = request.getParameter("personName");
	    String parentesco = request.getParameter("relation");
	    task.setPerson(new Person(nomePessoa != null ? nomePessoa.trim() : "", parentesco));

	    // 4. Atividade (Espelhamento exato da lógica do ActivitySectionPanel)
	    boolean ehRegular = "Yes".equals(request.getParameter("isRegular"));
	    String atividadeNome;

	    if (ehRegular) {
	        atividadeNome = request.getParameter("activityNameRegular");
	    } else {
	        atividadeNome = request.getParameter("activityNameOccasional");
	        String detalhes = request.getParameter("activityOthers");
	        // Validação idêntica ao RootPanel.java
	        if (detalhes != null && !detalhes.trim().isEmpty()) {
	            atividadeNome += " (" + detalhes.trim() + ")";
	        }
	    }
	    task.setActivity(new Activity(atividadeNome, ehRegular));

	    // 5. Miscelânea
	    String misc = request.getParameter("textInput");
	    task.setMiscellaneous(misc != null ? misc.trim() : "");

	    // 6. Itens (Verificação estrita de constantes do Item.java)
	    if (request.getParameter("itemWater") != null) task.addItem(new Item(Item.ID_WATER, "Water"));
	    if (request.getParameter("itemFood") != null) task.addItem(new Item(Item.ID_FOOD, "Food"));
	    if (request.getParameter("itemTickets") != null) task.addItem(new Item(Item.ID_TICKETS, "Tickets"));
	    if (request.getParameter("itemIdCard") != null) task.addItem(new Item(Item.ID_ID, "ID"));

	    // 7. Gravação (com validação de sucesso)
	    TaskDAO dm = ConfigManager.getTaskDAO();
	    boolean sucesso = dm.save(task, true, false);

	    if (sucesso) {
	        request.getSession().setAttribute(GuiConstants.SESSION_KEY_TASK, task);
	        response.sendRedirect(request.getContextPath() + "/NextPage.jsp");
	    } else {
	        response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Erro crítico na gravação da tarefa.");
	    }
	}
}
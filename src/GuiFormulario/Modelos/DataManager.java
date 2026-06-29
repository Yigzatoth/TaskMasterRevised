package GuiFormulario.Modelos;

import GuiFormulario.Persistencia.DatabaseManager;
import GuiFormulario.Persistencia.SaveManager;
import GuiFormulario.Persistencia.TaskDAO;

public class DataManager {

	/**
	 * Centraliza e executa a gravação da Task nos alvos ativos.
	 */
	public static boolean save(Task task, boolean toFile, boolean toSQL) {
		boolean successFile = true;
		boolean successSQL = true;

		if (toFile) {
			successFile = SaveManager.gravarTask(task, task.getSerialNr());
		}

		if (toSQL) {
			successSQL = DatabaseManager.gravarTaskNoSQL(task, task.getSerialNr());
		}

		return successFile && successSQL;
	}

	/**
	 * Procura e devolve a Task a partir dos ficheiros ou SQL.
	 */
	public static Task load(int serial) {
		Task task = SaveManager.carregarTask(serial);
		if (task == null) {
			task = DatabaseManager.carregarTaskDoSQL(serial);
		}
		return task;
	}

	/**
	 * Remove os registos correspondentes ao número de série de todos os lados.
	 */
	public static boolean delete(int serial) {
		boolean fileExists = SaveManager.encontrarFicheiroPorSerial(serial) != null;
		boolean sqlExists = DatabaseManager.existeNoSQL(serial);

		boolean deletedFile = fileExists ? SaveManager.apagarDados(serial) : true;
		boolean deletedSQL = sqlExists ? DatabaseManager.apagarDadosNoSQL(serial) : true;

		return deletedFile && deletedSQL;
	}
}
package GuiFormulario.Persistencia;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import GuiFormulario.Design.GuiConstants;
import GuiFormulario.Modelos.Task;

public class SaveManager {
	private static final String FOLDER_NAME = GuiConstants.FOLDER_SAVE_DATA;

	public static boolean gravarTask(Task task, int serial) {
		try {
			File pasta = new File(FOLDER_NAME);
			if (!pasta.exists()) {
				pasta.mkdirs();
			}

			File ficheiro = encontrarFicheiroPorSerial(serial);

			if (ficheiro == null) {
				String nomeFicheiro = "task_" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"))
						+ String.format("_%04d.ser", serial);
				ficheiro = new File(pasta, nomeFicheiro);
			}

			try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ficheiro))) {
				oos.writeObject(task);
			}
			return true;
		} catch (IOException e) {
			System.err.println("Error saving task object: " + e.getMessage());
			return false;
		}
	}

	public static Task carregarTask(int serial) {
		File ficheiro = encontrarFicheiroPorSerial(serial);
		if (ficheiro == null || !ficheiro.exists()) {
			return null;
		}

		try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ficheiro))) {
			return (Task) ois.readObject();
		} catch (IOException | ClassNotFoundException e) {
			System.err.println("Error reading task object: " + e.getMessage());
			return null;
		}
	}

	public static boolean apagarDados(int serial) {
		File ficheiro = encontrarFicheiroPorSerial(serial);
		if (ficheiro != null && ficheiro.exists()) {
			return ficheiro.delete();
		}
		return false;
	}

	/**
	 * Método auxiliar privado para varrer a pasta e encontrar o ficheiro correto
	 * pelo sufixo do ID.
	 */
	public static File encontrarFicheiroPorSerial(int serial) {
		File pasta = new File(FOLDER_NAME);
		if (!pasta.exists() || !pasta.isDirectory()) {
			return null;
		}

		File[] ficheiros = pasta.listFiles();
		if (ficheiros == null)
			return null;

		String sufixoProcurado = String.format("_%04d.ser", serial);

		for (File f : ficheiros) {
			if (f.isFile() && f.getName().endsWith(sufixoProcurado)) {
				return f;
			}
		}
		return null;
	}

}
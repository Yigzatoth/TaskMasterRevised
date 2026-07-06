package GuiFormulario.Persistencia;

import java.io.InputStream;
import java.util.Properties;

public class ConfigManager {

	private static final String INI_FILE = "TaskMaster.ini";;

	public static TaskDAO getTaskDAO() {
		System.out.println("Caminho absoluto de procura: " + ConfigManager.class.getResource("/").getPath());
		try (InputStream in = ConfigManager.class.getClassLoader().getResourceAsStream(INI_FILE)) {
			if (in == null) {
				throw new RuntimeException(
						"Arquivo de configuração " + INI_FILE + " não encontrado na pasta resources.");
			}

			Properties properties = new Properties();
			properties.load(in);

			String className = properties.getProperty("dataManager");
			if (className == null || className.isBlank()) {
				throw new IllegalArgumentException("Nome da classe em falta no ficheiro " + INI_FILE);
			}

			// Magia da Reflexão: Instancia a classe a partir do texto do ficheiro .ini
			Class<?> clazz = Class.forName(className);
			return (TaskDAO) clazz.getDeclaredConstructor().newInstance();

		} catch (Exception e) {
			e.printStackTrace();
			// Fallback de segurança para não quebrar a aplicação
			return new DataManagerProxy();
		}
	}
}
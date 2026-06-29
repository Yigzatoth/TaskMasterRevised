package GuiFormulario.Persistencia;

import GuiFormulario.Modelos.DataManager;
import GuiFormulario.Modelos.Task;

public class DataManagerProxy implements TaskDAO {
	@Override
	public boolean save(Task t, boolean f, boolean s) {
		return DataManager.save(t, f, s); // Chama o teu código atual intacto
	}

	@Override
	public Task load(int serial) {
		// Liga ao teu método estático que já existe
		return DataManager.load(serial);
	}

	@Override
	public boolean delete(int serial) {
		// Liga ao teu método estático que já existe
		return DataManager.delete(serial);
	}
}
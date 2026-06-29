package GuiFormulario.Persistencia;

import GuiFormulario.Modelos.Task;

public interface TaskDAO {
	boolean save(Task t, boolean f, boolean s);

	Task load(int serial);

	boolean delete(int serial);
}
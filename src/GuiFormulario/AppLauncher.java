package GuiFormulario;

import javax.swing.SwingUtilities;

import GuiFormulario.Design.GuiConstants;

public class AppLauncher {

	public static void main(String[] args) {

		// Força as cores da interface antes da inicialização
		GuiConstants.inicializarCoresUIManager();

		SwingUtilities.invokeLater(() -> {
			new MainFrame();
		});
	}
}
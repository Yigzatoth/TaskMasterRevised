package GuiFormulario.Partes;

import java.awt.FlowLayout;

import GuiFormulario.Design.GuiConstants;
import GuiFormulario.appComponents.AppCheckBox;
import GuiFormulario.appComponents.AppPanel;

public class SaveMethodPanel extends AppPanel implements GuiConstants {

	private AppCheckBox chkFicheiro;
	private AppCheckBox chkBaseDados;

	public SaveMethodPanel() {
		super(new FlowLayout(FlowLayout.CENTER, 20, 10), false);

		// Aplica a nova borda com título padronizado
		setBorder(criarBordaComTitulo("Save Method"));

		chkFicheiro = new AppCheckBox("Save to File (.ser)");
		chkFicheiro.setSelected(true);

		chkBaseDados = new AppCheckBox("Save to SQL Database");
		chkBaseDados.setSelected(false);

		add(chkFicheiro);
		add(chkBaseDados);

	}

	public boolean isGravarEmFicheiro() {
		return chkFicheiro.isSelected();
	}

	public boolean isGravarEmBaseDados() {
		return chkBaseDados.isSelected();
	}
}
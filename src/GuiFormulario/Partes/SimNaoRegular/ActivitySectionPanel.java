package GuiFormulario.Partes.SimNaoRegular;

import java.awt.CardLayout;

import GuiFormulario.Design.GuiConstants;
import GuiFormulario.Modelos.Activity;
import GuiFormulario.Modelos.Task;
import GuiFormulario.Partes.ActivityComboLabel;
import GuiFormulario.appComponents.AppComboBox;
import GuiFormulario.appComponents.AppPanel;

public class ActivitySectionPanel extends AppPanel implements GuiConstants {

	private ActivityComboLabel painelDecisao;
	private RegularActivityPanel painelSim;
	private NonRegularActivityPanel painelNao;

	private CardLayout layoutCartas;
	private AppPanel colunaDireita;

	public ActivitySectionPanel() {
		super(LAYOUT_LINHA, false);

		painelDecisao = new ActivityComboLabel();
		painelSim = new RegularActivityPanel();
		painelNao = new NonRegularActivityPanel();

		add(painelDecisao);

		layoutCartas = new CardLayout();
		colunaDireita = new AppPanel(layoutCartas, false);

		colunaDireita.add(painelSim, "YES");
		colunaDireita.add(painelNao, "NO");
		add(colunaDireita);

		configurarComportamentoDinamico();
	}

	private void configurarComportamentoDinamico() {
		AppComboBox<String> comboRegular = painelDecisao.getComboRegular();

		comboRegular.setSelectedIndex(0);
		layoutCartas.show(colunaDireita, "YES");

		comboRegular.addActionListener(e -> {
			if (painelDecisao.isRegular()) {
				layoutCartas.show(colunaDireita, "YES");
			} else {
				layoutCartas.show(colunaDireita, "NO");
			}
			revalidate();
			repaint();
		});
	}

	public void preencherDadosDeAtividade(Task task) {
		boolean ehRegular = painelDecisao.isRegular();
		String atividadeNome;

		if (ehRegular) {
			atividadeNome = painelSim.getAtividadeSelecionada();
		} else {
			atividadeNome = painelNao.getAtividadeSelecionada();
			String detalhes = painelNao.getTextoOutros();
			if (detalhes != null && !detalhes.trim().isEmpty()) {
				atividadeNome += " (" + detalhes + ")";
			}
		}
		task.setActivity(new Activity(atividadeNome, ehRegular));
	}

	public void injetarDadosDeAtividade(Task task) {
		if (task.getActivity() != null) {
			boolean ehRegular = task.getActivity().isRegular();
			painelDecisao.getComboRegular().setSelectedItem(ehRegular ? "Yes" : "No");

			if (ehRegular) {
				painelSim.setAtividadeSelecionada(task.getActivity().getActivityType());
			} else {
				String actType = task.getActivity().getActivityType();
				if (actType != null && actType.contains(" (")) {
					String[] partes = actType.split(" \\(");
					painelNao.setAtividadeSelecionada(partes[0]);
					painelNao.setTextoOutros(partes.length > 1 ? partes[1].replace(")", "") : "");
				} else {
					painelNao.setAtividadeSelecionada(actType);
					painelNao.setTextoOutros("");
				}
			}
		}
	}

	public ActivityComboLabel getPainelDecisao() {
		return painelDecisao;
	}

	public RegularActivityPanel getRegularActivityPanel() {
		return painelSim;
	}

	public NonRegularActivityPanel getNonRegularActivityPanel() {
		return painelNao;
	}
}
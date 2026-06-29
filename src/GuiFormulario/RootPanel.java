package GuiFormulario;

import javax.swing.Box;
import javax.swing.BoxLayout;

import GuiFormulario.Controladores.SaveController;
import GuiFormulario.Design.GuiConstants;
import GuiFormulario.Modelos.Activity;
import GuiFormulario.Modelos.Item;
import GuiFormulario.Modelos.Person;
import GuiFormulario.Modelos.Task;
import GuiFormulario.Partes.ButtonSelection;
import GuiFormulario.Partes.EntryComboBox;
import GuiFormulario.Partes.HeaderPanel;
import GuiFormulario.Partes.HistoryDrawer;
import GuiFormulario.Partes.PersonTextCombo;
import GuiFormulario.Partes.SaveMethodPanel;
import GuiFormulario.Partes.SerialNumberPanel;
import GuiFormulario.Partes.TaskDateSpinner;
import GuiFormulario.Partes.ToBringMainPanel;
import GuiFormulario.Partes.UrgencySlider;
import GuiFormulario.Partes.SimNaoRegular.ActivitySectionPanel;
import GuiFormulario.appComponents.AppPanel;

/**
 * O RootPanel que estandardiza os restantes componentes. Mantido minimalista:
 * apenas instancia a árvore visual e associa o controlador externo.
 */
public class RootPanel extends AppPanel implements GuiConstants {

	// Referências privadas guardadas para uso do FormExtractor
	private HeaderPanel headerPanel;
	private EntryComboBox entryComboBox;
	private SerialNumberPanel serialNumberPanel;
	private TaskDateSpinner taskDateSpinner;
	private PersonTextCombo personTextCombo;
	private ActivitySectionPanel activitySectionPanel;
	private UrgencySlider urgencySlider;
	private ToBringMainPanel toBringMainPanel;
	private ButtonSelection buttonSelection;
	private HistoryDrawer historyDrawer;
	private SaveMethodPanel saveMethodPanel;

	/**
	 * Construtor atualizado do RootPanel.
	 */
	public RootPanel(HistoryDrawer historyDrawer) {
		super(null, false);
		this.historyDrawer = historyDrawer;
		setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

		// Título do Topo
		headerPanel = new HeaderPanel();
		add(headerPanel);
		add(Box.createVerticalStrut(STRUT_LARGE));

		// Tipo de Entrada + Data
		AppPanel linhaSuperior = new AppPanel(new java.awt.GridLayout(1, 3, GAP_STANDARD, 0), false);

		entryComboBox = new EntryComboBox();
		serialNumberPanel = new SerialNumberPanel();
		taskDateSpinner = new TaskDateSpinner();

		linhaSuperior.add(entryComboBox);
		linhaSuperior.add(serialNumberPanel);
		linhaSuperior.add(taskDateSpinner);

		add(linhaSuperior);
		add(Box.createVerticalStrut(STRUT_LARGE));

		// Quem + Responsável
		personTextCombo = new PersonTextCombo();
		add(personTextCombo);
		add(Box.createVerticalStrut(STRUT_LARGE));

		// Atividade Regular / Ocasional
		activitySectionPanel = new ActivitySectionPanel();
		add(activitySectionPanel);
		add(Box.createVerticalStrut(STRUT_LARGE));

		// Slider de Urgência
		urgencySlider = new UrgencySlider();
		add(urgencySlider);
		add(Box.createVerticalStrut(STRUT_LARGE));

		// Coisas Necessárias = Fixas + Diversas
		toBringMainPanel = new ToBringMainPanel();
		add(toBringMainPanel);
		add(Box.createVerticalStrut(STRUT_LARGE));

		// Check boxes para escolher o tipo de gravacao
		this.saveMethodPanel = new SaveMethodPanel();
		add(saveMethodPanel);

		// Botões de Ação
		buttonSelection = new ButtonSelection();
		add(buttonSelection);

		// controlador isolado e associado ao botão Gravar
		SaveController controlador = new SaveController(this);
		buttonSelection.associarAcaoConsultar(controlador);
		buttonSelection.associarAcaoGravar(controlador);
		buttonSelection.associarAcaoApagar(controlador);

		controlador.configurarComportamentosDinamicos();
	}

	public Task extrairTask() {
		Task task = new Task();

		task.setEntryType((String) this.entryComboBox.getComboTipoEntrada().getSelectedItem());
		task.setDate(this.taskDateSpinner.getDataTarefa());
		task.setDuration(this.urgencySlider.getValorUrgencia());
		task.setMiscellaneous(this.toBringMainPanel.getPainelDiversos().getTextoDiversos());

		Person person = new Person(this.personTextCombo.getNomePessoa(), this.personTextCombo.getParentesco());
		task.setPerson(person);

		String atividadeNome;
		boolean ehRegular = this.activitySectionPanel.getPainelDecisao().isRegular();
		if (ehRegular) {
			atividadeNome = this.activitySectionPanel.getRegularActivityPanel().getAtividadeSelecionada();
		} else {
			atividadeNome = this.activitySectionPanel.getNonRegularActivityPanel().getAtividadeSelecionada();
			String detalhes = this.activitySectionPanel.getNonRegularActivityPanel().getTextoOutros();
			if (!detalhes.isEmpty()) {
				atividadeNome += " (" + detalhes + ")";
			}
		}
		Activity activity = new Activity(atividadeNome, ehRegular);
		task.setActivity(activity);

		if (this.toBringMainPanel.getPainelFixos().isAguaSelected()) {
			task.addItem(new Item(Item.ID_WATER, "Water"));
		}
		if (this.toBringMainPanel.getPainelFixos().isComidaSelected()) {
			task.addItem(new Item(Item.ID_FOOD, "Food"));
		}
		if (this.toBringMainPanel.getPainelFixos().isBilhetesSelected()) {
			task.addItem(new Item(Item.ID_TICKETS, "Tickets"));
		}
		if (this.toBringMainPanel.getPainelFixos().isIdSelected()) {
			task.addItem(new Item(Item.ID_ID, "ID"));
		}

		return task;
	}

	public void injetarTask(Task task) {
		if (task == null)
			return;

		this.taskDateSpinner.getTaskDateSpinner().setValue(task.getDate());
		this.urgencySlider.setValorUrgencia(task.getDuration());
		this.toBringMainPanel.getPainelDiversos().setTextoDiversos(task.getMiscellaneous());

		if (task.getPerson() != null) {
			this.personTextCombo.setNomePessoa(task.getPerson().getName());
			this.personTextCombo.setParentesco(task.getPerson().getRelation());
		}

		if (task.getActivity() != null) {
			boolean ehRegular = task.getActivity().isRegular();
			this.activitySectionPanel.getPainelDecisao().getComboRegular().setSelectedItem(ehRegular ? "Yes" : "No");
			if (ehRegular) {
				this.activitySectionPanel.getRegularActivityPanel()
						.setAtividadeSelecionada(task.getActivity().getActivityType());
			} else {
				String actType = task.getActivity().getActivityType();
				if (actType.contains(" (")) {
					String[] partes = actType.split(" \\(");
					this.activitySectionPanel.getNonRegularActivityPanel().setAtividadeSelecionada(partes[0]);
					this.activitySectionPanel.getNonRegularActivityPanel().setTextoOutros(partes[1].replace(")", ""));
				} else {
					this.activitySectionPanel.getNonRegularActivityPanel().setAtividadeSelecionada(actType);
				}
			}
		}

		this.toBringMainPanel.getPainelFixos().setAguaSelected(false);
		this.toBringMainPanel.getPainelFixos().setComidaSelected(false);
		this.toBringMainPanel.getPainelFixos().setBilhetesSelected(false);
		this.toBringMainPanel.getPainelFixos().setIdSelected(false);

		for (Item item : task.getItems()) {
			switch (item.getIdItem()) {
			case Item.ID_WATER:
				this.toBringMainPanel.getPainelFixos().setAguaSelected(true);
				break;
			case Item.ID_FOOD:
				this.toBringMainPanel.getPainelFixos().setComidaSelected(true);
				break;
			case Item.ID_TICKETS:
				this.toBringMainPanel.getPainelFixos().setBilhetesSelected(true);
				break;
			case Item.ID_ID:
				this.toBringMainPanel.getPainelFixos().setIdSelected(true);
				break;
			}
		}

		this.revalidate();
		this.repaint();
	}

	// GETTERS PÚBLICOS: FormExtractor acede aos componentes isolados
	public HeaderPanel getHeaderPanel() {
		return headerPanel;
	}

	public EntryComboBox getEntryComboBox() {
		return entryComboBox;
	}

	public SerialNumberPanel getSerialNumberPanel() {
		return serialNumberPanel;
	}

	public TaskDateSpinner getTaskDateSpinner() {
		return taskDateSpinner;
	}

	public PersonTextCombo getPersonTextCombo() {
		return personTextCombo;
	}

	public ActivitySectionPanel getActivitySectionPanel() {
		return activitySectionPanel;
	}

	public UrgencySlider getUrgencySlider() {
		return urgencySlider;
	}

	public ToBringMainPanel getToBringMainPanel() {
		return toBringMainPanel;
	}

	public ButtonSelection getButtonSelection() {
		return buttonSelection;
	}

	public HistoryDrawer getHistoryDrawer() {
		return historyDrawer;
	}

	public SaveMethodPanel getSaveMethodPanel() {
		return saveMethodPanel;
	}
}
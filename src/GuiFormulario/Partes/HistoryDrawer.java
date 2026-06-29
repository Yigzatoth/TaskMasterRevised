package GuiFormulario.Partes;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.Timer;

import GuiFormulario.Design.GuiConstants;
import GuiFormulario.Modelos.Task;
import GuiFormulario.Persistencia.HistoryManager;
import GuiFormulario.appComponents.AppPanel;

public class HistoryDrawer extends JDialog implements GuiConstants {

	private AppPanel painelConteudo;
	private JScrollPane scrollPane;
	private Timer timerAnimacao;
	private boolean aberto = false;
	private int larguraAtual = 0;
	private JFrame mainFrame;

	public HistoryDrawer(JFrame parent) {
		super(parent, false);
		this.mainFrame = parent;

		setUndecorated(true);
		getContentPane().setBackground(COLOR_NEON_PURPLE);
		getRootPane().setBorder(BORDER_BLACK_LINE);

		painelConteudo = new AppPanel(null, false);
		painelConteudo.setLayout(new BoxLayout(painelConteudo, BoxLayout.Y_AXIS));
		painelConteudo.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

		scrollPane = new JScrollPane(painelConteudo);
		scrollPane.setBorder(null);
		scrollPane.setOpaque(false);
		scrollPane.getViewport().setOpaque(false);
		scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
		scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
		scrollPane.getVerticalScrollBar().setUnitIncrement(16);

		add(scrollPane, BorderLayout.CENTER);

		parent.addComponentListener(new ComponentAdapter() {
			@Override
			public void componentMoved(ComponentEvent e) {
				if (aberto || (timerAnimacao != null && timerAnimacao.isRunning())) {
					setLocation(mainFrame.getX() - larguraAtual + 2, mainFrame.getY());
				}
			}
		});
	}

	public void alternarGaveta(JButton botaoAlvo) {
		if (timerAnimacao != null && timerAnimacao.isRunning()) {
			return;
		}

		if (!aberto) {
			atualizarLista();
			botaoAlvo.setText("Close list");
			setSize(0, mainFrame.getHeight());
			setLocation(mainFrame.getX(), mainFrame.getY());
			setVisible(true);
		} else {
			botaoAlvo.setText("Check list");
		}

		timerAnimacao = new Timer(5, e -> {
			if (!aberto) {
				larguraAtual += GAVETA_VELOCIDADE;
				if (larguraAtual >= GAVETA_LARGURA_MAXIMA) {
					larguraAtual = GAVETA_LARGURA_MAXIMA;
					aberto = true;
					timerAnimacao.stop();
				}
			} else {
				larguraAtual -= GAVETA_VELOCIDADE;
				if (larguraAtual <= 0) {
					larguraAtual = 0;
					aberto = false;
					timerAnimacao.stop();
					setVisible(false);
				}
			}

			setSize(larguraAtual, mainFrame.getHeight());
			setLocation(mainFrame.getX() - larguraAtual + 2, mainFrame.getY());
			revalidate();
		});
		timerAnimacao.start();
	}

	private void atualizarLista() {
		painelConteudo.removeAll();

		List<Task> todasFichas = HistoryManager.carregarTodasAsFichas();
		List<String> ordemPreferencial = Arrays.asList("Father", "Mother", "Child 1", "Child 2");

		Comparator<String> comparador = (s1, s2) -> {
			int index1 = ordemPreferencial.indexOf(s1);
			int index2 = ordemPreferencial.indexOf(s2);
			if (index1 != -1 && index2 != -1)
				return Integer.compare(index1, index2);
			if (index1 != -1)
				return -1;
			if (index2 != -1)
				return 1;
			return s1.compareTo(s2);
		};

		Map<String, List<Task>> fichasAgrupadas = todasFichas.stream().collect(Collectors.groupingBy(
				f -> (f.getPerson() == null || f.getPerson().getRelation() == null
						|| f.getPerson().getRelation().trim().isEmpty()) ? "Unspecified" : f.getPerson().getRelation(),
				() -> new TreeMap<>(comparador), Collectors.toList()));

		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

		JTextArea txtCabecalho = new JTextArea("TASK HISTORY");
		txtCabecalho.setFont(FONT_SECTION_HEADER);
		txtCabecalho.setForeground(COLOR_PRIMARY);
		txtCabecalho.setBackground(COLOR_NEON_PURPLE);
		txtCabecalho.setEditable(false);
		txtCabecalho.setFocusable(false);
		painelConteudo.add(txtCabecalho);
		painelConteudo.add(Box.createVerticalStrut(15));

		fichasAgrupadas.forEach((parentesco, lista) -> {
			JTextArea txtGrupo = new JTextArea("▶ " + parentesco.toUpperCase() + " (" + lista.size() + ")");
			txtGrupo.setFont(FONT_LABEL_BOLD);
			txtGrupo.setForeground(COLOR_PRIMARY);
			txtGrupo.setBackground(COLOR_NEON_PURPLE);
			txtGrupo.setEditable(false);
			painelConteudo.add(txtGrupo);
			painelConteudo.add(Box.createVerticalStrut(5));

			if (lista.isEmpty()) {
				JTextArea txtVazio = new JTextArea("  [No registry]");
				txtVazio.setFont(FONT_HISTORY_TEXT);
				txtVazio.setForeground(COLOR_PRIMARY);
				txtVazio.setBackground(COLOR_NEON_PURPLE);
				txtVazio.setEditable(false);
				painelConteudo.add(txtVazio);
			} else {
				for (Task f : lista) {
					String dataStr = (f.getDate() != null) ? sdf.format(f.getDate()) : "No date";
					String atividadeStr = (f.getActivity() != null && f.getActivity().getActivityType() != null)
							? f.getActivity().getActivityType()
							: "Unknown";
					String textoEntrada = String.format(" ↳ Serial: %04d | %s\n    Act: %s\n", f.getSerialNr(), dataStr,
							atividadeStr);

					JTextArea txtEntrada = new JTextArea(textoEntrada);
					txtEntrada.setFont(FONT_HISTORY_TEXT);
					txtEntrada.setForeground(COLOR_PRIMARY);
					txtEntrada.setBackground(COLOR_NEON_PURPLE);
					txtEntrada.setEditable(false);
					txtEntrada.setLineWrap(true);
					txtEntrada.setWrapStyleWord(true);
					txtEntrada.setMaximumSize(new Dimension(GAVETA_LARGURA_MAXIMA - 30, Integer.MAX_VALUE));

					txtEntrada.setSelectionColor(COLOR_SELECTION_BG);
					txtEntrada.setSelectedTextColor(COLOR_SELECTION_FG);

					painelConteudo.add(txtEntrada);
					painelConteudo.add(Box.createVerticalStrut(5));
				}
			}
			painelConteudo.add(Box.createVerticalStrut(15));
		});

		painelConteudo.revalidate();
		painelConteudo.repaint();
	}
}
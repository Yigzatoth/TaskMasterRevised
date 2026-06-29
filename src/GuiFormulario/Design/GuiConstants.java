package GuiFormulario.Design;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.border.Border;
import javax.swing.border.CompoundBorder;

public interface GuiConstants {

	// BEAN
	String FOLDER_SAVE_DATA = "C:\\Users\\VitorDanielCesarCano\\eclipse-workspace\\TaskMasterRevised\\SaveData";
	String SESSION_KEY_TASK = "taskBean";

	// CORES
	Color COLOR_PRIMARY = new Color(103, 74, 4);
	Color COLOR_BACKGROUND = Color.WHITE;

	Color COLOR_SELECTION_BG = new Color(103, 74, 5);
	Color COLOR_SELECTION_FG = new Color(255, 205, 162);

	Color COLOR_NEON_PURPLE = new Color(255, 205, 162);
	Color COLOR_NEON_YELLOW = new Color(103, 74, 5);

	Color COLOR_TEXT_MAIN = COLOR_NEON_YELLOW;
	Color COLOR_INPUT_TEXT = COLOR_NEON_YELLOW;

	// FONTES
	String CAMINHO_FONTE = "/resources/Pink Daisy.ttf";

	Font FONT_TITLE_MAIN = FontManager.carregarFonte(CAMINHO_FONTE, 26f, Font.BOLD);
	Font FONT_SECTION_HEADER = FontManager.carregarFonte(CAMINHO_FONTE, 22f, Font.BOLD);
	Font FONT_LABEL_BOLD = FontManager.carregarFonte(CAMINHO_FONTE, 20f, Font.PLAIN);
	Font FONT_PLAIN = FontManager.carregarFonte(CAMINHO_FONTE, 20f, Font.PLAIN);

	// Fontes exclusivas da gaveta centralizadas aqui
	Font FONT_HISTORY_TEXT = FontManager.carregarFonte(CAMINHO_FONTE, 16f, Font.PLAIN);

	// DIMENSÕES E ESPAÇAMENTOS
	Dimension FRAME_DEFAULT_SIZE = new Dimension(900, 900);
	Dimension DIMENSION_SECTION_ROW = new Dimension(850, 60);
	Dimension DIMENSION_INPUT_FIELD = new Dimension(200, 25);
	Dimension DIMENSION_TEXT_AREA_SMALL = new Dimension(300, 40);

	// CONSTANTES EXCLUSIVAS DA GAVETA LATERAL
	int GAVETA_LARGURA_MAXIMA = 320;
	int GAVETA_VELOCIDADE = 20;

	int STRUT_LARGE = 12;
	int STRUT_MEDIUM = 5;

	int GAP_STANDARD = 10;
	int GAP_FLOW_SMALL = 5;

	// LAYOUTS GLOBAIS
	GridLayout LAYOUT_LINHA = new GridLayout(1, 2, GAP_STANDARD, 0);

	// BORDAS BÁSICAS
	Border BORDER_BLACK_LINE = BorderFactory.createLineBorder(COLOR_PRIMARY, 2);
	Border BORDER_MAIN_PANEL = BorderFactory.createEmptyBorder(15, 15, 15, 15);
	Border BORDER_COMPONENT_INNER = BorderFactory.createEmptyBorder(5, 5, 5, 5);
	Border BORDER_HISTORY_PADDING = BorderFactory.createEmptyBorder(10, 10, 10, 10);

	// BORDAS ESPECÍFICAS DOS PAINÉIS
	Border BORDER_COMPOUND_STANDARD = new CompoundBorder(BORDER_BLACK_LINE,
			BorderFactory.createEmptyBorder(5, 10, 5, 10));

	Border BORDER_COMPOUND_OCASIONAL = new CompoundBorder(BORDER_BLACK_LINE,
			BorderFactory.createEmptyBorder(5, 10, 5, 50));

	Border MARGIN_FIXED_STUFF = BorderFactory.createEmptyBorder(0, 60, 0, 0);
	Border MARGIN_DIVERSE_STUFF = BorderFactory.createEmptyBorder(0, 0, 10, 50);
	Border MARGIN_OUTROS_SCROLL = BorderFactory.createEmptyBorder(20, 0, 5, 5);

	default Border criarBordaComTitulo(String titulo) {
		Border linha = BorderFactory.createLineBorder(COLOR_PRIMARY, 1);
		return BorderFactory.createTitledBorder(linha, " " + titulo + " ", javax.swing.border.TitledBorder.LEFT,
				javax.swing.border.TitledBorder.TOP, FONT_SECTION_HEADER, COLOR_TEXT_MAIN);
	}

	// Renderer da ComboBox
	DefaultListCellRenderer NEON_COMBO_RENDERER = new DefaultListCellRenderer() {
		@Override
		public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected,
				boolean cellHasFocus) {
			JLabel label = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);

			if (isSelected) {
				label.setBackground(COLOR_SELECTION_BG);
				label.setForeground(COLOR_SELECTION_FG);
			} else {
				label.setBackground(COLOR_NEON_PURPLE);
				label.setForeground(COLOR_PRIMARY);
			}
			return label;
		}
	};

	static void inicializarCoresUIManager() {
		javax.swing.UIManager.put("ComboBox.selectionBackground", COLOR_SELECTION_BG);
		javax.swing.UIManager.put("ComboBox.selectionForeground", COLOR_SELECTION_FG);
		javax.swing.UIManager.put("ComboBox.background", COLOR_NEON_PURPLE);
		javax.swing.UIManager.put("ComboBox.buttonBackground", COLOR_NEON_PURPLE);
		javax.swing.UIManager.put("ComboBox.control", COLOR_NEON_PURPLE);

		javax.swing.UIManager.put("CheckBox.background", COLOR_NEON_PURPLE);
		javax.swing.UIManager.put("CheckBox.foreground", COLOR_TEXT_MAIN);
		javax.swing.UIManager.put("RadioButton.background", COLOR_NEON_PURPLE);
		javax.swing.UIManager.put("RadioButton.foreground", COLOR_TEXT_MAIN);

		javax.swing.UIManager.put("Slider.background", COLOR_NEON_PURPLE);
		javax.swing.UIManager.put("Slider.foreground", COLOR_TEXT_MAIN);
	}

	static void forcarEstilosGlobais(java.awt.Component comp) {
		if (comp instanceof javax.swing.text.JTextComponent) {
			javax.swing.text.JTextComponent txt = (javax.swing.text.JTextComponent) comp;
			txt.setSelectionColor(COLOR_SELECTION_BG);
			txt.setSelectedTextColor(COLOR_SELECTION_FG);
		}

		if (comp instanceof javax.swing.JComboBox) {
			((javax.swing.JComboBox<?>) comp).setRenderer(NEON_COMBO_RENDERER);
		}

		if (comp instanceof javax.swing.JSpinner) {
			javax.swing.JSpinner spinner = (javax.swing.JSpinner) comp;
			if (spinner.getEditor() instanceof javax.swing.JSpinner.DefaultEditor) {
				javax.swing.JTextField txtSpinner = ((javax.swing.JSpinner.DefaultEditor) spinner.getEditor())
						.getTextField();
				txtSpinner.setSelectionColor(COLOR_SELECTION_BG);
				txtSpinner.setSelectedTextColor(COLOR_SELECTION_FG);
			}
		}

		if (comp instanceof javax.swing.JSlider) {
			javax.swing.JSlider slider = (javax.swing.JSlider) comp;
			slider.setUI(new javax.swing.plaf.basic.BasicSliderUI(slider) {
				@Override
				public void paintTrack(java.awt.Graphics g) {
					g.setColor(COLOR_SELECTION_FG);
					int y = trackRect.y + (trackRect.height / 2) - 2;
					g.fillRect(trackRect.x, y, trackRect.width, 4);
				}

				@Override
				public void paintThumb(java.awt.Graphics g) {
					g.setColor(COLOR_SELECTION_BG);
					g.fillRect(thumbRect.x, trackRect.y + (trackRect.height / 2) - 8, 10, 16);
				}
			});
		}

		if (comp instanceof javax.swing.JCheckBox) {
			javax.swing.JCheckBox cb = (javax.swing.JCheckBox) comp;
			cb.setIcon(criarIconeCustomizado(false, false));
			cb.setSelectedIcon(criarIconeCustomizado(true, false));
		}

		if (comp instanceof javax.swing.JRadioButton) {
			javax.swing.JRadioButton rb = (javax.swing.JRadioButton) comp;
			rb.setIcon(criarIconeCustomizado(false, true));
			rb.setSelectedIcon(criarIconeCustomizado(true, true));
		}

		if (comp instanceof java.awt.Container) {
			for (java.awt.Component child : ((java.awt.Container) comp).getComponents()) {
				forcarEstilosGlobais(child);
			}
		}
	}

	static javax.swing.Icon criarIconeCustomizado(boolean selecionado, boolean circular) {
		return new javax.swing.Icon() {
			@Override
			public void paintIcon(Component c, java.awt.Graphics g, int x, int y) {
				java.awt.Graphics2D g2 = (java.awt.Graphics2D) g;
				g2.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING,
						java.awt.RenderingHints.VALUE_ANTIALIAS_ON);

				g2.setColor(COLOR_SELECTION_FG);
				if (circular) {
					g2.drawOval(x, y, 14, 14);
				} else {
					g2.drawRect(x, y, 14, 14);
				}

				if (selecionado) {
					g2.setColor(COLOR_SELECTION_BG);
					if (circular) {
						g2.fillOval(x + 3, y + 3, 9, 9);
					} else {
						g2.fillRect(x + 3, y + 3, 9, 9);
					}
				}
			}

			@Override
			public int getIconWidth() {
				return 16;
			}

			@Override
			public int getIconHeight() {
				return 16;
			}
		};
	}

}
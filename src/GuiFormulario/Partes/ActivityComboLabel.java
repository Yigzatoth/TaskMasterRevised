package GuiFormulario.Partes;

import java.awt.FlowLayout;

import GuiFormulario.Design.GuiConstants;
import GuiFormulario.appComponents.AppComboBox;
import GuiFormulario.appComponents.AppLabel;
import GuiFormulario.appComponents.AppPanel;

/**
 * Componente independente para verificar se a atividade é regular ou não.
 */
public class ActivityComboLabel extends AppPanel implements GuiConstants {

    private AppComboBox<String> comboRegular;

    /**
     * Construtor do ActivityComboLabel.
     */
    public ActivityComboLabel() {
        super(new FlowLayout(FlowLayout.CENTER, 5, 5));
        setBorder(criarBordaComTitulo("Is the activity a regular occurrence?"));
        
        String[] opcoes = {"Yes", "No"};
        comboRegular = new AppComboBox<>(opcoes);
        add(comboRegular);
    }

    /**
     * Método getter para expor a ComboBox. 
     */
    public AppComboBox<String> getComboRegular() {
        return comboRegular;
    }

    /**
     * Método para verificar se a opção = "Sim".
     */
    public boolean isRegular() {
        return "Yes".equals(comboRegular.getSelectedItem());
    }
}
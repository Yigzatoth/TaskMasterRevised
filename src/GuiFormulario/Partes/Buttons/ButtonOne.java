package GuiFormulario.Partes.Buttons;

import java.awt.FlowLayout;

import GuiFormulario.Design.GuiConstants;
import GuiFormulario.appComponents.AppButton;
import GuiFormulario.appComponents.AppPanel;

/**
 * Componente autónomo para o botão de consulta.
 */
public class ButtonOne extends AppPanel implements GuiConstants {

    private AppButton btnConsultar;

    public ButtonOne() {
        super(new FlowLayout(FlowLayout.CENTER, 0, 0), false);
        btnConsultar = new AppButton("Check list");
        add(btnConsultar);
    }

    public AppButton getBtnConsultar() {
        return btnConsultar;
    }
}
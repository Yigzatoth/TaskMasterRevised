package GuiFormulario.Partes;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import GuiFormulario.Design.GuiConstants;
import GuiFormulario.Modelos.Item;
import GuiFormulario.Modelos.Task;
import GuiFormulario.Partes.CoisasNecessarias.DiverseStuffPanel;
import GuiFormulario.Partes.CoisasNecessarias.FixedStuffPanel;
import GuiFormulario.appComponents.AppPanel;

public class ToBringMainPanel extends AppPanel implements GuiConstants {

    private FixedStuffPanel painelFixos;
    private DiverseStuffPanel painelDiversos;

    public ToBringMainPanel() {
    	super(new BorderLayout(), false); 
        setBorder(criarBordaComTitulo("Necessary Items"));

        AppPanel linhaConteudo = new AppPanel(new GridLayout(1, 2, 20, 0), false);
        
        painelFixos = new FixedStuffPanel();
        painelDiversos = new DiverseStuffPanel();

        linhaConteudo.add(painelFixos);
        linhaConteudo.add(painelDiversos);

        add(linhaConteudo, BorderLayout.CENTER);
    }
    
    public void preencherDadosDeCoisas(Task task) {
        task.setMiscellaneous(painelDiversos.getTextoDiversos());
        
        if (painelFixos.isAguaSelected()) task.addItem(new Item(Item.ID_WATER, "Water"));
        if (painelFixos.isComidaSelected()) task.addItem(new Item(Item.ID_FOOD, "Food"));
        if (painelFixos.isBilhetesSelected()) task.addItem(new Item(Item.ID_TICKETS, "Tickets"));
        if (painelFixos.isIdSelected()) task.addItem(new Item(Item.ID_ID, "ID"));
    }

    public void injetarDadosDeCoisas(Task task) {
        painelDiversos.setTextoDiversos(task.getMiscellaneous());
        
        painelFixos.setAguaSelected(false);
        painelFixos.setComidaSelected(false);
        painelFixos.setBilhetesSelected(false);
        painelFixos.setIdSelected(false);
        
        if (task.getItems() != null) {
            for (Item item : task.getItems()) {
                switch (item.getIdItem()) {
                    case Item.ID_WATER: painelFixos.setAguaSelected(true); break;
                    case Item.ID_FOOD: painelFixos.setComidaSelected(true); break;
                    case Item.ID_TICKETS: painelFixos.setBilhetesSelected(true); break;
                    case Item.ID_ID: painelFixos.setIdSelected(true); break;
                }
            }
        }
    }
    
    public FixedStuffPanel getPainelFixos() {
        return painelFixos; 
    }

    public DiverseStuffPanel getPainelDiversos() {
        return painelDiversos;
    }
}
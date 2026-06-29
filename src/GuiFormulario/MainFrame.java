package GuiFormulario;

import java.awt.BorderLayout;

import javax.swing.JFrame;
import javax.swing.JScrollPane;

import GuiFormulario.Design.AppBackgroundPanel;
import GuiFormulario.Design.SoundManager;
import GuiFormulario.Partes.HistoryDrawer;

public class MainFrame extends JFrame {

    public MainFrame() {
        setTitle("Task Master! or something like that..");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        SoundManager.iniciarMusicaFundo("/resources/Hazelwood.wav");

        AppBackgroundPanel painelFundo = new AppBackgroundPanel("/resources/Fundo2.png");
        
        // Instancia a gaveta autónoma associada a esta janela
        HistoryDrawer historyDrawer = new HistoryDrawer(this);
        
        RootPanel rootPanel = new RootPanel(historyDrawer);
        
        JScrollPane scrollPane = new JScrollPane(rootPanel);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(null);
        // Prevenção extra
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        painelFundo.add(scrollPane, BorderLayout.CENTER);
        add(painelFundo, BorderLayout.CENTER);
        
        GuiFormulario.Design.GuiConstants.forcarEstilosGlobais(this);
        
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }
}
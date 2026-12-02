package vista.paneles;

import java.awt.BorderLayout;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

import util.Estilo;

/** Cuadro con el orden de los próximos turnos: Guerrero > Goblin > Mago ... */
public class PanelOrdenTurnos extends CuadroRPG {

    private static final long serialVersionUID = 1L;

    private final JLabel lblOrden = new JLabel(" ", SwingConstants.CENTER);

    public PanelOrdenTurnos() {
        super(new BorderLayout(0, 2));
        setBorder(BorderFactory.createEmptyBorder(8, 14, 8, 14));

        JLabel titulo = new JLabel("Próximos turnos", SwingConstants.CENTER);
        titulo.setFont(Estilo.NEGRITA.deriveFont(13f));
        titulo.setForeground(Estilo.ACENTO);

        lblOrden.setFont(Estilo.NORMAL.deriveFont(14f));
        lblOrden.setForeground(Estilo.TEXTO);

        add(titulo, BorderLayout.NORTH);
        add(lblOrden, BorderLayout.CENTER);
    }

    public void actualizar(List<String> nombres) {
        if (nombres.isEmpty()) {
            lblOrden.setText(" ");
            return;
        }
        // El primero es quien juega ahora: se resalta en negrita y los demás siguen en orden.
        StringBuilder sb = new StringBuilder("<html><center><b>").append(nombres.get(0)).append("</b>");
        for (int i = 1; i < nombres.size(); i++) {
            sb.append("  &gt;  ").append(nombres.get(i));
        }
        lblOrden.setText(sb.append("</center></html>").toString());
    }
}

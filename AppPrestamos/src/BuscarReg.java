import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Vector;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;

public class BuscarReg extends JDialog {

    private static final long serialVersionUID = 1L;
    private final JPanel contentPanel = new JPanel();
    private CD ventanaPadre;
    private JScrollPane scPanel;
    private JList<CDBean> lstCDs;

    public BuscarReg(JFrame frame) {
        ventanaPadre = (CD) frame;
        setTitle("Buscar Registro");
        setResizable(false);
        setBounds(100, 100, 410, 280);
        getContentPane().setLayout(new BorderLayout());
        contentPanel.setLayout(null);
        contentPanel.setBorder(new EmptyBorder(5, 5, 5, 5));
        getContentPane().add(contentPanel, BorderLayout.CENTER);
        {
            scPanel = new JScrollPane();
            scPanel.setBounds(17, 21, 247, 220);
            contentPanel.add(scPanel);

            lstCDs = new JList<>();
            lstCDs.setAutoscrolls(true);
            lstCDs.setListData(new Vector<>(ventanaPadre.getCDs()));
            scPanel.setViewportView(lstCDs);
        }
        {
            JPanel buttonPane = new JPanel();
            buttonPane.setLayout(null);
            getContentPane().add(buttonPane, BorderLayout.EAST);
            buttonPane.setPreferredSize(new java.awt.Dimension(120, 250));

            ActionListener listenerDialogo = new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    gestionarBotones(e);
                }
            };
            {
                JButton btnAceptar = new JButton("Aceptar");
                btnAceptar.setBounds(new Rectangle(10, 21, 90, 26));
                btnAceptar.setActionCommand("aceptar");
                btnAceptar.addActionListener(listenerDialogo);
                btnAceptar.setMnemonic('a');
                buttonPane.add(btnAceptar);
                getRootPane().setDefaultButton(btnAceptar);
            }
            {
                JButton btnCancelar = new JButton("Cancelar");
                btnCancelar.setBounds(new Rectangle(10, 58, 90, 26));
                btnCancelar.setActionCommand("cancelar");
                btnCancelar.addActionListener(listenerDialogo);
                btnCancelar.setMnemonic('c');
                buttonPane.add(btnCancelar);
            }
            {
                JButton btnBorrar = new JButton("Borrar");
                btnBorrar.setBounds(new Rectangle(10, 95, 90, 26));
                btnBorrar.setActionCommand("borrar");
                btnBorrar.addActionListener(listenerDialogo);
                btnBorrar.setMnemonic('b');
                buttonPane.add(btnBorrar);
            }
        }
    }

    protected void gestionarBotones(ActionEvent e) {
        switch (e.getActionCommand()) {
            case "aceptar":
                int i = lstCDs.getSelectedIndex();
                if (i >= 0) ventanaPadre.setRegDatos(i);
                break;
            case "cancelar":
                setVisible(false);
                dispose();
                break;
            case "borrar":
                int j = lstCDs.getSelectedIndex();
                if (j >= 0) {
                    int respuesta = JOptionPane.showConfirmDialog(null,
                            "Esta accion eliminara el CD de la coleccion, ¿desea continuar?",
                            "Atencion", JOptionPane.YES_NO_OPTION);
                    if (respuesta == JOptionPane.YES_OPTION) {
                        ventanaPadre.eliminarCD(j);
                        actualizarLista();
                    }
                }
                break;
        }
    }

    public void actualizarLista() {
        lstCDs.setListData(new Vector<>(ventanaPadre.getCDs()));
    }
}

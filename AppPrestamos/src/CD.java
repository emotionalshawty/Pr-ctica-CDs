import java.awt.Dimension;
import java.awt.EventQueue;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSeparator;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.border.EtchedBorder;

import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;

public class CD extends JFrame {

    private static final long serialVersionUID = 1L;

    private List<CDBean> CDs;
    private List<Integer> idsBorrados = new ArrayList<>();
    private CDDao dao;
    private int indiceActual = -1;

    private BuscarReg dlgBuscar;

    private JPanel contentPane;
    private JTextField txtTitulo;
    private JTextField txtAutor;
    private JTextField txtGenero;
    private JTextArea txtPrestamo;

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    CD frame = new CD();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    public CD() {
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                salirForm();
            }
        });

        dao = new CDDao();
        if (dao.isDisponible()) {
            CDs = dao.listarTodos();
            Collections.sort(CDs);
        } else {
            CDs = new ArrayList<>();
            cargarListaCDs();
            Collections.sort(CDs);
        }

        setSize(new Dimension(450, 320));
        setResizable(false);
        setTitle("CDs - Control de prestamos");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setBounds(100, 100, 450, 320);

        JMenuBar menuBar = new JMenuBar();
        setJMenuBar(menuBar);

        // Menu Archivo
        JMenu mnMenuArchivo = new JMenu("Archivo");
        mnMenuArchivo.setMnemonic(KeyEvent.VK_A);
        menuBar.add(mnMenuArchivo);

        JMenuItem mntmAnadirReg = new JMenuItem("Anadir registro");
        mntmAnadirReg.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                anadirRegistro();
            }
        });
        mnMenuArchivo.add(mntmAnadirReg);

        JMenuItem mntmModificarReg = new JMenuItem("Modificar registro");
        mntmModificarReg.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                modificarRegistro();
            }
        });
        mnMenuArchivo.add(mntmModificarReg);

        JMenuItem mntmBuscarReg = new JMenuItem("Buscar Registro");
        mntmBuscarReg.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                mostrarBusqueda();
            }
        });
        mnMenuArchivo.add(mntmBuscarReg);

        JMenuItem mntmGrabar = new JMenuItem("Grabar cambios");
        mntmGrabar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                grabarCambios();
            }
        });
        mnMenuArchivo.add(mntmGrabar);

        JSeparator separator = new JSeparator();
        mnMenuArchivo.add(separator);

        JMenuItem mntmSalir = new JMenuItem("Salir");
        mntmSalir.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                salirForm();
            }
        });
        mnMenuArchivo.add(mntmSalir);

        // Menu Informes
        JMenu mnInformes = new JMenu("Informes");
        mnInformes.setMnemonic(KeyEvent.VK_I);
        menuBar.add(mnInformes);

        JMenuItem mntmCompleto = new JMenuItem("Completo");
        mntmCompleto.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                generarInforme("Listado completo", "1=1");
            }
        });
        mnInformes.add(mntmCompleto);

        JMenuItem mntmPrestados = new JMenuItem("Prestados");
        mntmPrestados.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                generarInforme("Solo prestados", "prestamo IS NOT NULL AND prestamo <> ''");
            }
        });
        mnInformes.add(mntmPrestados);

        JMenuItem mntmNoPrestados = new JMenuItem("No prestados");
        mntmNoPrestados.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                generarInforme("Solo no prestados", "prestamo IS NULL OR prestamo = ''");
            }
        });
        mnInformes.add(mntmNoPrestados);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblTitulo = new JLabel("Titulo");
        lblTitulo.setBounds(20, 20, 50, 14);
        contentPane.add(lblTitulo);

        JLabel lblAutor = new JLabel("Autor");
        lblAutor.setBounds(20, 60, 50, 14);
        contentPane.add(lblAutor);

        JLabel lblGenero = new JLabel("Genero");
        lblGenero.setBounds(20, 100, 50, 14);
        contentPane.add(lblGenero);

        JLabel lblPrestamo = new JLabel("Prestamo");
        lblPrestamo.setBounds(20, 140, 100, 14);
        contentPane.add(lblPrestamo);

        JLabel jlbCreditos = new JLabel("copyright 2024 - SoftPuig");
        jlbCreditos.setBounds(3, 245, 392, 14);
        contentPane.add(jlbCreditos);

        txtTitulo = new JTextField();
        txtTitulo.setBounds(100, 17, 275, 21);
        contentPane.add(txtTitulo);
        txtTitulo.setColumns(10);

        txtAutor = new JTextField();
        txtAutor.setBounds(100, 57, 275, 21);
        contentPane.add(txtAutor);
        txtAutor.setColumns(10);

        txtGenero = new JTextField();
        txtGenero.setBounds(100, 97, 275, 21);
        contentPane.add(txtGenero);
        txtGenero.setColumns(10);

        txtPrestamo = new JTextArea();
        txtPrestamo.setBounds(100, 137, 275, 70);
        txtPrestamo.setLineWrap(true);
        txtPrestamo.setBorder(new EtchedBorder());
        contentPane.add(txtPrestamo);

        JButton btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(155, 215, 90, 25);
        btnLimpiar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                limpiarFormulario();
            }
        });
        contentPane.add(btnLimpiar);
    }

    public List<CDBean> getCDs() {
        return CDs;
    }

    public void setRegDatos(int i) {
        CDBean cd = CDs.get(i);
        indiceActual = i;
        txtTitulo.setText(cd.getTitulo());
        txtAutor.setText(cd.getAutor());
        txtGenero.setText(cd.getGenero());
        txtPrestamo.setText(cd.getPrestamo() == null ? "" : cd.getPrestamo());
    }

    public void eliminarCD(int i) {
        CDBean cd = CDs.get(i);
        if (cd.getEstado() != CDBean.Estado.NUEVO) {
            idsBorrados.add(cd.getId());
        }
        CDs.remove(i);
        if (i == indiceActual) {
            limpiarFormulario();
        }
    }

    private void limpiarFormulario() {
        txtTitulo.setText("");
        txtAutor.setText("");
        txtGenero.setText("");
        txtPrestamo.setText("");
        indiceActual = -1;
    }

    private void anadirRegistro() {
        String titulo = txtTitulo.getText();
        if (titulo.isBlank()) {
            JOptionPane.showMessageDialog(null, "El campo titulo no puede estar vacio");
            return;
        }
        String autor = txtAutor.getText();
        String genero = txtGenero.getText();
        String descripcion = txtPrestamo.getText();
        CDs.add(new CDBean(titulo, autor, genero, descripcion));
        if (dlgBuscar != null && dlgBuscar.isVisible()) {
            dlgBuscar.actualizarLista();
        }
        JOptionPane.showMessageDialog(null, "Se ha anadido el CD a la coleccion");
        Collections.sort(CDs);
        if (dlgBuscar != null && dlgBuscar.isVisible()) {
            dlgBuscar.actualizarLista();
        }
        limpiarFormulario();
    }

    private void modificarRegistro() {
        if (indiceActual < 0 || indiceActual >= CDs.size()) {
            JOptionPane.showMessageDialog(null,
                    "Primero seleccione un registro mediante Buscar Registro");
            return;
        }
        String titulo = txtTitulo.getText();
        if (titulo.isBlank()) {
            JOptionPane.showMessageDialog(null, "El campo titulo no puede estar vacio");
            return;
        }
        CDBean cd = CDs.get(indiceActual);
        cd.setTitulo(titulo);
        cd.setAutor(txtAutor.getText());
        cd.setGenero(txtGenero.getText());
        cd.setPrestamo(txtPrestamo.getText());
        Collections.sort(CDs);
        if (dlgBuscar != null && dlgBuscar.isVisible()) {
            dlgBuscar.actualizarLista();
        }
        JOptionPane.showMessageDialog(null, "Registro modificado");
    }

    protected void mostrarBusqueda() {
        dlgBuscar = new BuscarReg(this);
        dlgBuscar.setVisible(true);
    }

    private void salirForm() {
        int respuesta = JOptionPane.showConfirmDialog(null,
                "Esta accion cerrara la aplicacion, ¿desea continuar?",
                "Atencion",
                JOptionPane.YES_NO_OPTION);
        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }
        System.exit(0);
    }

    /* -------- Ejercicio D: Grabar cambios -------- */
    private void grabarCambios() {
        if (!dao.isDisponible()) {
            JOptionPane.showMessageDialog(null,
                    "La base de datos no esta disponible. No se pueden grabar los cambios.",
                    "Atencion", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int nuevos = 0, modificados = 0, borrados = 0;
        try {
            for (Integer id : idsBorrados) {
                dao.eliminar(id);
                borrados++;
            }
            idsBorrados.clear();

            for (CDBean cd : CDs) {
                if (cd.getEstado() == CDBean.Estado.NUEVO) {
                    int id = dao.insertar(cd);
                    cd.setId(id);
                    cd.setEstado(CDBean.Estado.SIN_CAMBIOS);
                    nuevos++;
                } else if (cd.getEstado() == CDBean.Estado.MODIFICADO) {
                    dao.actualizar(cd);
                    cd.setEstado(CDBean.Estado.SIN_CAMBIOS);
                    modificados++;
                }
            }
            JOptionPane.showMessageDialog(null,
                    "Cambios grabados:\n - Nuevos: " + nuevos
                            + "\n - Modificados: " + modificados
                            + "\n - Borrados: " + borrados);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(null,
                    "Error al grabar cambios: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /* -------- Ejercicio C: Informes -------- */
    private void generarInforme(String subtitulo, String where) {
        if (!dao.isDisponible()) {
            JOptionPane.showMessageDialog(null,
                    "La base de datos no esta disponible. No se pueden generar informes.",
                    "Atencion", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            File jrxml = new File("reports/informe.jrxml");
            if (!jrxml.exists()) {
                JOptionPane.showMessageDialog(null,
                        "No se encuentra el archivo " + jrxml.getAbsolutePath());
                return;
            }
            JasperReport reporte = JasperCompileManager.compileReport(jrxml.getAbsolutePath());

            Map<String, Object> params = new HashMap<>();
            params.put("mi_subtitulo", subtitulo);
            params.put("mi_where", where);

            try (Connection con = DriverManager.getConnection(CDDao.URL, CDDao.USER, CDDao.PASS)) {
                JasperPrint print = JasperFillManager.fillReport(reporte, params, con);
                File pdf = new File("reports/informe_" + System.currentTimeMillis() + ".pdf");
                JasperExportManager.exportReportToPdfFile(print, pdf.getAbsolutePath());

                if (java.awt.Desktop.isDesktopSupported()) {
                    java.awt.Desktop.getDesktop().open(pdf);
                } else {
                    JOptionPane.showMessageDialog(null,
                            "PDF generado: " + pdf.getAbsolutePath());
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null,
                    "Error al generar el informe: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    /* Datos de prueba cuando la BD no esta disponible */
    private void cargarListaCDs() {
        CDs.add(new CDBean("Plays Monk", "Jamie Saft Trio", "Jazz", null));
        CDs.add(new CDBean("The Bricktionary", "Boldy James & Harry Fraud",
                "Hip-Hop", "Prestado a Rosa el 11/09/2024"));
        CDs.add(new CDBean("Ballads of Harry Houdini", "Papa M", "Indie",
                "Prestado a Marc el 15/09/2024"));
        CDs.add(new CDBean("Dead Slow", "Heavy Moss", "Rock", null));
        CDs.add(new CDBean("¿Y Que Si Todo Acaba Mal?", "Kendall Pena", "Pop",
                "Prestado a Tomas el 22/10/2024"));
        CDs.add(new CDBean("Merciless", "Body Count", "Indie",
                "Prestado a Julian el 01/11/2024"));
        CDs.add(new CDBean("Happy New Year EP", "The Staves", "Country", null));
        CDs.add(new CDBean("Real Striker Music", "Babyfxce E", "Hip-Hop",
                "Prestado a Esther el 17/11/2024"));
        CDs.add(new CDBean("Peace of Action", "Damu The Fudgemunk", "Jazz", null));
        CDs.add(new CDBean("Phantom Brickworks", "Bibio", "Electronic",
                "Prestado a Josep el 01/12/2024"));
        CDs.add(new CDBean("10 Years of Rhythm Section International",
                "Various Artists", "Electronic", null));
        CDs.add(new CDBean("Wicked OST", "Various Artists", "Pop", null));
        CDs.add(new CDBean("Live From Brooklyn Paramount", "Black Pumas", "Rock",
                "Prestado a Sandra el 02/11/2024"));
    }
}

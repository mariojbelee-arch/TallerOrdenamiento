import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class FrmOrdenamiento extends JFrame implements ActionListener {


    private static final int CANTIDAD_DATOS = 1000;


    private JTable tabla;
    private DefaultTableModel modelo;

    private JButton btnGenerar;
    private JButton btnBurbuja;
    private JButton btnInsercion;
    private JButton btnSeleccion;
    private JButton btnMezcla;
    private JButton btnQuick;

    private JLabel lblTiempo;
    private JLabel lblCantidad;


    private Documento[] datos;


    public FrmOrdenamiento() {

        setTitle("Comparación de Algoritmos");
        setSize(950, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());


        JPanel panelBotones = new JPanel();

        btnGenerar = new JButton("Generar Datos");
        btnBurbuja = new JButton("Burbuja");
        btnInsercion = new JButton("Inserción");
        btnSeleccion = new JButton("Selección");
        btnMezcla = new JButton("Mezcla");
        btnQuick = new JButton("QuickSort");

        panelBotones.add(btnGenerar);
        panelBotones.add(btnBurbuja);
        panelBotones.add(btnInsercion);
        panelBotones.add(btnSeleccion);
        panelBotones.add(btnMezcla);
        panelBotones.add(btnQuick);

        add(panelBotones, BorderLayout.NORTH);


        modelo = new DefaultTableModel();

        modelo.addColumn("Nombre");
        modelo.addColumn("Documento");

        tabla = new JTable(modelo);

        JScrollPane scroll = new JScrollPane(tabla);

        add(scroll, BorderLayout.CENTER);


        JPanel panelInferior = new JPanel();

        lblTiempo = new JLabel("Tiempo: 0 ms");

        lblCantidad = new JLabel(
            "Cantidad de datos: 0"
        );

        panelInferior.add(lblCantidad);
        panelInferior.add(lblTiempo);

        add(panelInferior, BorderLayout.SOUTH);


        btnGenerar.addActionListener(this);
        btnBurbuja.addActionListener(this);
        btnInsercion.addActionListener(this);
        btnSeleccion.addActionListener(this);
        btnMezcla.addActionListener(this);
        btnQuick.addActionListener(this);
    }


    @Override
    public void actionPerformed(ActionEvent e) {


        if (e.getSource() == btnGenerar) {

            datos =
                Documento.generarDatos(
                    CANTIDAD_DATOS
                );

            mostrarDatos(datos);

            lblCantidad.setText(
                "Cantidad de datos: "
                + datos.length
            );
        }

        if (datos == null) {
            return;
        }


        if (e.getSource() == btnBurbuja) {

            Documento[] copia =
                Documento.copiar(datos);

            long tiempo =
                ejecutarBurbuja(copia);

            lblTiempo.setText(
                "Tiempo Burbuja: "
                + tiempo
                + " ms"
            );

            mostrarDatos(copia);
        }


        if (e.getSource() == btnInsercion) {

            Documento[] copia =
                Documento.copiar(datos);

            long tiempo =
                ejecutarInsercion(copia);

            lblTiempo.setText(
                "Tiempo Inserción: "
                + tiempo
                + " ms"
            );

            mostrarDatos(copia);
        }


        if (e.getSource() == btnSeleccion) {

            Documento[] copia =
                Documento.copiar(datos);

            long tiempo =
                ejecutarSeleccion(copia);

            lblTiempo.setText(
                "Tiempo Selección: "
                + tiempo
                + " ms"
            );

            mostrarDatos(copia);
        }


        if (e.getSource() == btnMezcla) {

            Documento[] copia =
                Documento.copiar(datos);

            long tiempo =
                ejecutarMezcla(copia);

            lblTiempo.setText(
                "Tiempo Mezcla: "
                + tiempo
                + " ms"
            );

            mostrarDatos(copia);
        }


        if (e.getSource() == btnQuick) {

            Documento[] copia =
                Documento.copiar(datos);

            long tiempo =
                ejecutarQuickSort(copia);

            lblTiempo.setText(
                "Tiempo QuickSort: "
                + tiempo
                + " ms"
            );

            mostrarDatos(copia);
        }
    }


    private void mostrarDatos(
        Documento[] datosMostrar
    ) {

        modelo.setRowCount(0);

        for (Documento d : datosMostrar) {

            modelo.addRow(
                new Object[] {
                    d.getNombre(),
                    d.getDocumento()
                }
            );
        }
    }


    private long ejecutarBurbuja(
        Documento[] datos
    ) {

        long inicio =
            System.currentTimeMillis();

        Documento.burbuja(datos);

        long fin =
            System.currentTimeMillis();

        return fin - inicio;
    }

    private long ejecutarInsercion(
        Documento[] datos
    ) {

        long inicio =
            System.currentTimeMillis();

        Documento.insercion(datos);

        long fin =
            System.currentTimeMillis();

        return fin - inicio;
    }

    private long ejecutarSeleccion(
        Documento[] datos
    ) {

        long inicio =
            System.currentTimeMillis();

        Documento.seleccion(datos);

        long fin =
            System.currentTimeMillis();

        return fin - inicio;
    }

    private long ejecutarMezcla(
        Documento[] datos
    ) {

        long inicio =
            System.currentTimeMillis();

        Documento.mezcla(
            datos,
            0,
            datos.length - 1
        );

        long fin =
            System.currentTimeMillis();

        return fin - inicio;
    }

    private long ejecutarQuickSort(
        Documento[] datos
    ) {

        long inicio =
            System.currentTimeMillis();

        Documento.quickSort(
            datos,
            0,
            datos.length - 1
        );

        long fin =
            System.currentTimeMillis();

        return fin - inicio;
    }
}
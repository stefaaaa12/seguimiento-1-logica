import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FrmCajaRegistradora extends JFrame {

    private JComboBox<Integer> cmbDenominacion;
    private JTextField txtExistencia, txtValorDevolver;
    private JTable tblResultado;
    private DefaultTableModel modeloTabla;

    private int[] denominaciones = {50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50};
    private int[] existencias = new int[denominaciones.length];

    public FrmCajaRegistradora() {
        setTitle("Caja Registradora");
        setSize(600, 500);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel lblValor = new JLabel("Valor a devolver:");
        lblValor.setBounds(20, 20, 150, 25);
        add(lblValor);

        txtValorDevolver = new JTextField();
        txtValorDevolver.setBounds(150, 20, 150, 25);
        add(txtValorDevolver);

        JLabel lblDenominacion = new JLabel("Denominación:");
        lblDenominacion.setBounds(20, 60, 150, 25);
        add(lblDenominacion);

        cmbDenominacion = new JComboBox<>();
        cmbDenominacion.setBounds(150, 60, 150, 25);
        for (int d : denominaciones) {
            cmbDenominacion.addItem(d);
        }
        add(cmbDenominacion);

        JLabel lblExistencia = new JLabel("Existencia:");
        lblExistencia.setBounds(20, 100, 150, 25);
        add(lblExistencia);

        txtExistencia = new JTextField();
        txtExistencia.setBounds(150, 100, 150, 25);
        add(txtExistencia);

        JButton btnAgregar = new JButton("Agregar Existencia");
        btnAgregar.setBounds(320, 80, 180, 30);
        add(btnAgregar);

        JButton btnCalcular = new JButton("Calcular Devuelta");
        btnCalcular.setBounds(200, 140, 180, 30);
        add(btnCalcular);

        modeloTabla = new DefaultTableModel(
                new Object[]{"Denominación", "Presentación", "Cantidad"}, 0);
        tblResultado = new JTable(modeloTabla);

        JScrollPane scroll = new JScrollPane(tblResultado);
        scroll.setBounds(20, 200, 540, 200);
        add(scroll);

        // Eventos
        btnAgregar.addActionListener(e -> agregarExistencia());
        btnCalcular.addActionListener(e -> calcularDevuelta());
    }

    private void agregarExistencia() {
        int denominacionSeleccionada = (int) cmbDenominacion.getSelectedItem();
        int cantidad = Integer.parseInt(txtExistencia.getText());

        for (int i = 0; i < denominaciones.length; i++) {
            if (denominaciones[i] == denominacionSeleccionada) {
                existencias[i] = cantidad;
                break;
            }
        }

        JOptionPane.showMessageDialog(this, "Existencia registrada correctamente");
        txtExistencia.setText("");
    }

    private void calcularDevuelta() {

        modeloTabla.setRowCount(0);

        int valor = Integer.parseInt(txtValorDevolver.getText());
        int[] cantidadUsada = new int[denominaciones.length];

        for (int i = 0; i < denominaciones.length; i++) {
            if (valor >= denominaciones[i]) {
                int posible = valor / denominaciones[i];

                if (posible > existencias[i]) {
                    posible = existencias[i];
                }

                cantidadUsada[i] = posible;
                valor -= posible * denominaciones[i];
            }
        }

        for (int i = 0; i < denominaciones.length; i++) {
            if (cantidadUsada[i] > 0) {

                String presentacion = (denominaciones[i] >= 1000) ? "Billete" : "Moneda";

                modeloTabla.addRow(new Object[]{
                        denominaciones[i],
                        presentacion,
                        cantidadUsada[i]
                });
            }
        }

        if (valor > 0) {
            JOptionPane.showMessageDialog(this,
                    "No es posible dar la devuelta exacta con las existencias actuales");
        }
    }

    public static void main(String[] args) {
        new FrmCajaRegistradora().setVisible(true);
    }
}



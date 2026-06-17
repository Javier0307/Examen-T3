/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

import DAO.PagoDAO;
import esamdo.Pago;

import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FrmPago extends JFrame {

    private PagoDAO dao;

    private JTable tabla;
    private DefaultTableModel modelo;

    private JTextField txtFecha;
    private JTextField txtMonto;
    private JTextField txtIdMembresia;
    private JTextField txtIdEstudiante;

    private JComboBox<String> cmbMetodo;
    private JComboBox<String> cmbEstado;

    private JButton btnRegistrar;
    private JButton btnGuardar;
    private JButton btnCancelar;

    private JPanel panelForm;

    public FrmPago() {

        dao = new PagoDAO();

        initComponents();
        cargarTabla();
    }

    private void initComponents() {

        setTitle("Gestión de Pagos");
        setSize(900, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        modelo = new DefaultTableModel(
            new String[]{
                "ID",
                "Fecha",
                "Monto",
                "Método",
                "Estado"
            }, 0
        );

        tabla = new JTable(modelo);

        add(new JScrollPane(tabla), BorderLayout.CENTER);

        JPanel panelBotones = new JPanel();

        btnRegistrar = new JButton("Registrar");

        panelBotones.add(btnRegistrar);

        add(panelBotones, BorderLayout.NORTH);

        panelForm = new JPanel(new GridLayout(7,2,5,5));

        txtFecha = new JTextField();
        txtMonto = new JTextField();

        txtIdMembresia = new JTextField();
        txtIdEstudiante = new JTextField();

        cmbMetodo = new JComboBox<>(
            new String[]{
                "Efectivo",
                "Yape",
                "Plin",
                "Transferencia"
            }
        );

        cmbEstado = new JComboBox<>(
            new String[]{
                "Pagado",
                "Pendiente"
            }
        );

        btnGuardar = new JButton("Guardar");
        btnCancelar = new JButton("Cancelar");

        panelForm.add(new JLabel("Fecha (AAAA-MM-DD)"));
        panelForm.add(txtFecha);

        panelForm.add(new JLabel("Monto"));
        panelForm.add(txtMonto);

        panelForm.add(new JLabel("Metodo"));
        panelForm.add(cmbMetodo);

        panelForm.add(new JLabel("Estado"));
        panelForm.add(cmbEstado);

        panelForm.add(new JLabel("ID Membresia"));
        panelForm.add(txtIdMembresia);

        panelForm.add(new JLabel("ID Estudiante"));
        panelForm.add(txtIdEstudiante);

        panelForm.add(btnCancelar);
        panelForm.add(btnGuardar);

        panelForm.setVisible(false);

        add(panelForm, BorderLayout.SOUTH);

        btnRegistrar.addActionListener(
            e -> panelForm.setVisible(true)
        );

        btnCancelar.addActionListener(
            e -> panelForm.setVisible(false)
        );

        btnGuardar.addActionListener(
            e -> guardarPago()
        );
    }

    private void cargarTabla() {

        modelo.setRowCount(0);

        ArrayList<Pago> lista = dao.listar();

        for (Pago p : lista) {

            modelo.addRow(new Object[]{
                p.getIdPago(),
                p.getFecha(),
                p.getMonto(),
                p.getMetodoPago(),
                p.getEstado()
            });
        }
    }

    private void guardarPago() {

        try {

            Pago p = new Pago();

            p.setFecha(txtFecha.getText());
            p.setMonto(
                Double.parseDouble(
                    txtMonto.getText()
                )
            );

            p.setMetodoPago(
                cmbMetodo.getSelectedItem().toString()
            );

            p.setEstado(
                cmbEstado.getSelectedItem().toString()
            );

            p.setIdMembresia(
                Integer.parseInt(
                    txtIdMembresia.getText()
                )
            );

            p.setIdEstudiante(
                Integer.parseInt(
                    txtIdEstudiante.getText()
                )
            );

            boolean ok = dao.registrar(p);

            if (ok) {

                JOptionPane.showMessageDialog(
                    this,
                    "Pago registrado correctamente"
                );

                cargarTabla();

                panelForm.setVisible(false);

            } else {

                JOptionPane.showMessageDialog(
                    this,
                    "Error al registrar pago"
                );
            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                e.getMessage()
            );
        }
    }
}
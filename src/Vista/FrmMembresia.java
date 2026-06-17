/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

import DAO.MembresiaDAO;
import esamdo.Membresia;

import java.awt.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class FrmMembresia extends JFrame {

    private MembresiaDAO dao;

    private JTable tabla;
    private DefaultTableModel modelo;

    private JTextField txtTipo;
    private JTextField txtInicio;
    private JTextField txtFin;
    private JTextField txtCosto;

    private JComboBox<String> cmbEstado;

    private JButton btnRegistrar;
    private JButton btnEditar;
    private JButton btnEliminar;
    private JButton btnRecargar;

    private JButton btnGuardar;
    private JButton btnCancelar;

    private JPanel panelForm;

    private int idSeleccionado = -1;

    public FrmMembresia() {

        dao = new MembresiaDAO();

        initComponents();
        cargarTabla();
    }

    private void initComponents() {

        setTitle("Gestión de Membresías");
        setSize(900, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        String[] columnas = {
                "ID", "Tipo", "Inicio", "Fin", "Estado", "Costo"
        };

        modelo = new DefaultTableModel(columnas, 0) {
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };

        tabla = new JTable(modelo);

        add(new JScrollPane(tabla), BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new GridLayout(4, 1, 5, 5));

        btnRegistrar = new JButton("Registrar");
        btnEditar = new JButton("Editar");
        btnEliminar = new JButton("Eliminar");
        btnRecargar = new JButton("Recargar");

        panelBotones.add(btnRegistrar);
        panelBotones.add(btnEditar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnRecargar);

        add(panelBotones, BorderLayout.EAST);

        panelForm = new JPanel(new GridLayout(6, 2, 5, 5));
        panelForm.setBorder(BorderFactory.createTitledBorder("Datos Membresía"));

        txtTipo = new JTextField();
        txtInicio = new JTextField();
        txtFin = new JTextField();
        txtCosto = new JTextField();

        cmbEstado = new JComboBox<>(new String[]{"Activa", "Vencida"});

        btnGuardar = new JButton("Guardar");
        btnCancelar = new JButton("Cancelar");

        panelForm.add(new JLabel("Tipo"));
        panelForm.add(txtTipo);

        panelForm.add(new JLabel("Fecha Inicio"));
        panelForm.add(txtInicio);

        panelForm.add(new JLabel("Fecha Fin"));
        panelForm.add(txtFin);

        panelForm.add(new JLabel("Estado"));
        panelForm.add(cmbEstado);

        panelForm.add(new JLabel("Costo"));
        panelForm.add(txtCosto);

        panelForm.add(btnCancelar);
        panelForm.add(btnGuardar);

        panelForm.setVisible(false);

        add(panelForm, BorderLayout.SOUTH);

        btnRegistrar.addActionListener(e -> abrirNuevo());
        btnEditar.addActionListener(e -> abrirEditar());
        btnEliminar.addActionListener(e -> eliminar());
        btnRecargar.addActionListener(e -> cargarTabla());

        btnGuardar.addActionListener(e -> guardar());
        btnCancelar.addActionListener(e -> panelForm.setVisible(false));
    }

    private void cargarTabla() {

        modelo.setRowCount(0);

        ArrayList<Membresia> lista = dao.listar();

        for (Membresia m : lista) {
            modelo.addRow(new Object[]{
                    m.getIdMembresia(),
                    m.getTipo(),
                    m.getFechaInicio(),
                    m.getFechaFin(),
                    m.getEstado(),
                    m.getCosto()
            });
        }
    }

    private void abrirNuevo() {

        idSeleccionado = -1;

        txtTipo.setText("");
        txtInicio.setText("");
        txtFin.setText("");
        txtCosto.setText("");

        panelForm.setVisible(true);
    }

    private void abrirEditar() {

        int fila = tabla.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una membresía");
            return;
        }

        idSeleccionado = (int) modelo.getValueAt(fila, 0);

        txtTipo.setText(modelo.getValueAt(fila, 1).toString());
        txtInicio.setText(modelo.getValueAt(fila, 2).toString());
        txtFin.setText(modelo.getValueAt(fila, 3).toString());
        cmbEstado.setSelectedItem(modelo.getValueAt(fila, 4).toString());
        txtCosto.setText(modelo.getValueAt(fila, 5).toString());

        panelForm.setVisible(true);
    }

    private void guardar() {
        System.out.println("Entro a guardar ");

        Membresia m = new Membresia();

        m.setTipo(txtTipo.getText());
        m.setFechaInicio(txtInicio.getText());
        m.setFechaFin(txtFin.getText());
        m.setEstado(cmbEstado.getSelectedItem().toString());
        m.setCosto(Double.parseDouble(txtCosto.getText()));

        boolean ok;

        if (idSeleccionado == -1) {
            ok = dao.registrar(m);
        } else {
            m.setIdMembresia(idSeleccionado);
            ok = dao.actualizar(m);
        }

        if (ok) {
            JOptionPane.showMessageDialog(this, "Guardado correctamente");
            cargarTabla();
            panelForm.setVisible(false);
        } else {
            JOptionPane.showMessageDialog(this, "Error al guardar");
        }
    }

    private void eliminar() {

        int fila = tabla.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una fila");
            return;
        }

        int id = (int) modelo.getValueAt(fila, 0);

        if (dao.eliminar(id)) {
            JOptionPane.showMessageDialog(this, "Eliminado");
            cargarTabla();
        }
    }
}
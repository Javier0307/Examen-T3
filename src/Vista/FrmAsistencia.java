/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

import DAO.AsistenciaDAO;
import esamdo.Asistencia;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.util.ArrayList;

public class FrmAsistencia extends JFrame {

    AsistenciaDAO dao = new AsistenciaDAO();

    DefaultTableModel modelo;

    JTextField txtId;
    JTextField txtFecha;
    JTextField txtEstudiante;
    JTextField txtGrupo;

    JComboBox<String> cmbEstado;

    JTable tabla;

    JButton btnRegistrar;
    JButton btnEditar;
    JButton btnEliminar;
    JButton btnLimpiar;


    public FrmAsistencia() {

        setTitle("Registro de Asistencia");
        setSize(700,500);
        setLocationRelativeTo(null);
        setLayout(null);

        iniciarComponentes();
        cargarTabla();
    }


    private void iniciarComponentes(){


        JLabel l1 = new JLabel("ID:");
        l1.setBounds(30,30,100,25);
        add(l1);

        txtId = new JTextField();
        txtId.setBounds(120,30,120,25);
        txtId.setEnabled(false);
        add(txtId);



        JLabel l2 = new JLabel("Fecha:");
        l2.setBounds(30,70,100,25);
        add(l2);

        txtFecha = new JTextField();
        txtFecha.setBounds(120,70,120,25);
        add(txtFecha);



        JLabel l3 = new JLabel("Estado:");
        l3.setBounds(30,110,100,25);
        add(l3);


        cmbEstado = new JComboBox<>();
        cmbEstado.addItem("Presente");
        cmbEstado.addItem("Ausente");
        cmbEstado.setBounds(120,110,120,25);
        add(cmbEstado);



        JLabel l4 = new JLabel("Estudiante:");
        l4.setBounds(300,30,100,25);
        add(l4);


        txtEstudiante = new JTextField();
        txtEstudiante.setBounds(390,30,120,25);
        add(txtEstudiante);



        JLabel l5 = new JLabel("Grupo:");
        l5.setBounds(300,70,100,25);
        add(l5);


        txtGrupo = new JTextField();
        txtGrupo.setBounds(390,70,120,25);
        add(txtGrupo);



        btnRegistrar = new JButton("Registrar");
        btnRegistrar.setBounds(30,160,100,30);
        add(btnRegistrar);



        btnEditar = new JButton("Editar");
        btnEditar.setBounds(150,160,100,30);
        add(btnEditar);



        btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(270,160,100,30);
        add(btnEliminar);



        btnLimpiar = new JButton("Limpiar");
        btnLimpiar.setBounds(390,160,100,30);
        add(btnLimpiar);



        modelo = new DefaultTableModel();

        modelo.addColumn("ID");
        modelo.addColumn("Fecha");
        modelo.addColumn("Estado");
        modelo.addColumn("Estudiante");
        modelo.addColumn("Grupo");


        tabla = new JTable(modelo);

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBounds(30,220,620,200);

        add(scroll);



        btnRegistrar.addActionListener(e -> registrar());

        btnEditar.addActionListener(e -> editar());

        btnEliminar.addActionListener(e -> eliminar());

        btnLimpiar.addActionListener(e -> limpiar());


        tabla.addMouseListener(new MouseAdapter() {

            public void mouseClicked(MouseEvent e){

                int fila = tabla.getSelectedRow();

                txtId.setText(
                    tabla.getValueAt(fila,0).toString()
                );

                txtFecha.setText(
                    tabla.getValueAt(fila,1).toString()
                );

                cmbEstado.setSelectedItem(
                    tabla.getValueAt(fila,2).toString()
                );


                txtEstudiante.setText(
                    tabla.getValueAt(fila,3).toString()
                );


                txtGrupo.setText(
                    tabla.getValueAt(fila,4).toString()
                );
            }
        });

    }



    private void cargarTabla(){


        modelo.setRowCount(0);


        ArrayList<Asistencia> lista = dao.listar();


        for(Asistencia a : lista){


            Object fila[] = {

                a.getIdAsistencia(),
                a.getFecha(),
                a.getEstado(),
                a.getIdEstudiante(),
                a.getIdGrupo()

            };


            modelo.addRow(fila);

        }

    }



    private void registrar(){


        Asistencia a = new Asistencia();


        a.setFecha(txtFecha.getText());

        a.setEstado(
            cmbEstado.getSelectedItem().toString()
        );


        a.setIdEstudiante(
            Integer.parseInt(txtEstudiante.getText())
        );


        a.setIdGrupo(
            Integer.parseInt(txtGrupo.getText())
        );



        if(dao.registrar(a)){

            JOptionPane.showMessageDialog(this,
            "Asistencia registrada");

            cargarTabla();
            limpiar();

        }

    }




    private void editar(){


        Asistencia a = new Asistencia();


        a.setIdAsistencia(
            Integer.parseInt(txtId.getText())
        );


        a.setFecha(
            txtFecha.getText()
        );


        a.setEstado(
            cmbEstado.getSelectedItem().toString()
        );


        a.setIdEstudiante(
            Integer.parseInt(txtEstudiante.getText())
        );


        a.setIdGrupo(
            Integer.parseInt(txtGrupo.getText())
        );


        if(dao.actualizar(a)){


            JOptionPane.showMessageDialog(this,
            "Actualizado correctamente");


            cargarTabla();
            limpiar();

        }

    }




    private void eliminar(){


        int id = Integer.parseInt(txtId.getText());


        if(dao.eliminar(id)){


            JOptionPane.showMessageDialog(this,
            "Eliminado");


            cargarTabla();
            limpiar();

        }

    }



    private void limpiar(){

        txtId.setText("");
        txtFecha.setText("");
        txtEstudiante.setText("");
        txtGrupo.setText("");

        cmbEstado.setSelectedIndex(0);

    }


    public static void main(String args[]){

        new FrmAsistencia().setVisible(true);

    }

}
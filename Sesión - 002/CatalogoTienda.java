
package com.gamestoreescolar;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CatalogoTienda extends JFrame {

    // 1. Paneles
    private JPanel panelNorte, panelFiltros;
    private JPanel panelCentro, panelSur;

    // 2. Componentes
    private JLabel lblTitulo;
    private JComboBox<String> cmbCategorias;
    private JCheckBox chkNotificaciones;

    private JRadioButton rbtDigital, rbtFisico;
    private ButtonGroup grupoEnvio;

    private JButton[] botones;
    private JButton btnCanjear, btnCerrar;

    private JScrollPane scrollPane;

    // 3. Datos de las recompensas
    private String[] nombres = {
        "Skin de Avatar (100 pts)",
        "Pase de Tarea (200 pts)",
        "Cursor Personalizado (50 pts)",
        "Insignia Dorada (150 pts)",
        "Fondo Exclusivo (80 pts)",
        "Bonus Sorpresa (300 pts)"
    };

    private String[] categorias = {
        "Avatars",
        "Pases",
        "Accesorios",
        "Accesorios",
        "Accesorios",
        "Accesorios"
    };

    private String recompensaSeleccionada = null;

    // 4. Constructor
    public CatalogoTienda() {

        setTitle("GameStore Escolar - Catálogo Avanzado");
        setSize(650, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        // PANEL SUPERIOR
        panelNorte = new JPanel(new BorderLayout());

        lblTitulo = new JLabel(
            "TIENDA VIRTUAL - CANJE DE PUNTOS",
            JLabel.CENTER
        );

        lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));

        panelNorte.add(lblTitulo, BorderLayout.NORTH);

        // PANEL DE FILTROS
        panelFiltros = new JPanel(new FlowLayout());

        cmbCategorias = new JComboBox<>(new String[]{
            "Todas las categorías",
            "Avatars",
            "Pases",
            "Accesorios"
        });

        panelFiltros.add(new JLabel("Filtrar:"));
        panelFiltros.add(cmbCategorias);

        chkNotificaciones = new JCheckBox(
            "Recibir alerta por correo"
        );

        panelFiltros.add(chkNotificaciones);

        // RADIO BUTTONS
        rbtDigital = new JRadioButton("Digital", true);
        rbtFisico = new JRadioButton("Físico");

        grupoEnvio = new ButtonGroup();
        grupoEnvio.add(rbtDigital);
        grupoEnvio.add(rbtFisico);

        panelFiltros.add(rbtDigital);
        panelFiltros.add(rbtFisico);

        panelNorte.add(panelFiltros, BorderLayout.SOUTH);

        add(panelNorte, BorderLayout.NORTH);

        // PANEL CENTRAL
        panelCentro = new JPanel(new GridLayout(0, 2, 10, 10));

        panelCentro.setBorder(
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );

        botones = new JButton[nombres.length];

        // CREAR BOTONES DE RECOMPENSAS
        for (int i = 0; i < nombres.length; i++) {

            final int indice = i;

            botones[i] = new JButton(nombres[i]);

            botones[i].addActionListener(e -> {

                recompensaSeleccionada = nombres[indice];

                JOptionPane.showMessageDialog(
                    this,
                    "Seleccionaste: " + recompensaSeleccionada
                );

            });

        }

        // MOSTRAR CATÁLOGO COMPLETO
        actualizarCatalogo();

        scrollPane = new JScrollPane(panelCentro);

        add(scrollPane, BorderLayout.CENTER);

        // PANEL INFERIOR
        panelSur = new JPanel();

        btnCanjear = new JButton("Canjear Ítem");
        btnCerrar = new JButton("Salir");

        panelSur.add(btnCanjear);
        panelSur.add(btnCerrar);

        add(panelSur, BorderLayout.SOUTH);

        // 5. EVENTO DEL COMBOBOX
        cmbCategorias.addActionListener(e -> {
            recompensaSeleccionada = null;
            actualizarCatalogo();
        });

        // 6. EVENTO DEL BOTÓN CANJEAR
        btnCanjear.addActionListener(e -> procesarCanje());

        // 7. EVENTO DEL BOTÓN SALIR
        btnCerrar.addActionListener(e -> dispose());

    }

    // 8. MÉTODO PARA FILTRAR RECOMPENSAS
    private void actualizarCatalogo() {

        panelCentro.removeAll();

        String categoriaSeleccionada =
            (String) cmbCategorias.getSelectedItem();

        for (int i = 0; i < botones.length; i++) {

            if (categoriaSeleccionada.equals(
                "Todas las categorías"
            ) || categorias[i].equals(categoriaSeleccionada)) {

                panelCentro.add(botones[i]);

            }

        }

        panelCentro.revalidate();
        panelCentro.repaint();

    }

    // 9. MÉTODO PARA PROCESAR EL CANJE
    private void procesarCanje() {

        if (recompensaSeleccionada == null) {

            JOptionPane.showMessageDialog(
                this,
                "Primero debes seleccionar una recompensa.",
                "Aviso",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        String tipoEntrega;

        if (rbtDigital.isSelected()) {
            tipoEntrega = "Digital";
        } else {
            tipoEntrega = "Físico";
        }

        String notificaciones;

        if (chkNotificaciones.isSelected()) {
            notificaciones = "Activadas";
        } else {
            notificaciones = "Desactivadas";
        }

        String mensaje =
            "RESUMEN DEL CANJE\n\n"
            + "Recompensa: " + recompensaSeleccionada + "\n"
            + "Entrega: " + tipoEntrega + "\n"
            + "Notificaciones: " + notificaciones;

        JOptionPane.showMessageDialog(
            this,
            mensaje,
            "Canje realizado",
            JOptionPane.INFORMATION_MESSAGE
        );

        recompensaSeleccionada = null;

    }

    // 10. MÉTODO PRINCIPAL
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new CatalogoTienda().setVisible(true);
        });

    }

}
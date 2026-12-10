/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.sena.exerciseagentea.view;

import java.util.function.Supplier;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;

/**
 * Fecha: 10 / 12 / 2026
 * @author Juan José Lozano Holguín
 * Objetivo: navegar hacia todos los demás módulos y también agregar la opción de cerrar sesión.
 */
public class MenúNavegación {

    public static void abrir(JFrame vista) {
        JMenu modulos = new JMenu("Módulos");
        modulos.add(opcion("Usuarios", vista, JFrameUser::new));
        modulos.add(opcion("Galpones", vista, JFrameShed::new));
        modulos.add(opcion("Líneas", vista, JFrameLine::new));
        modulos.add(opcion("Lotes de engorde", vista, JFrameFatteningLot::new));

        JMenu sesion = new JMenu("Sesión");
        JMenuItem cerrar = new JMenuItem("Cerrar sesión");
        cerrar.addActionListener(e -> {
            vista.dispose();
            new JFrameLogin().setVisible(true);
        });
        sesion.add(cerrar);

        JMenuBar barra = new JMenuBar();
        barra.add(modulos);
        barra.add(sesion);

        vista.setJMenuBar(barra);
        vista.pack();
        vista.setLocationRelativeTo(null);
        vista.setVisible(true);
    }

    private static JMenuItem opcion(String texto, JFrame actual, Supplier<JFrame> destino) {
        JMenuItem item = new JMenuItem(texto);
        item.addActionListener(e -> {
            abrir(destino.get());
            actual.dispose();
        });
        return item;
    }
}

package Main;

import Controller.ControllerMahasiswa;
import View.ViewMahasiswa;

public class Main {

    public static void main(String[] args) {

        java.awt.EventQueue.invokeLater(() -> {

            ViewMahasiswa view = new ViewMahasiswa();

            new ControllerMahasiswa(view);

            view.setLocationRelativeTo(null);
            view.setVisible(true);

        });
    }
}

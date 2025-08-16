package meia2025.utils;

import java.io.File;

import javax.swing.JFileChooser;

public class FileChooser {
    
    private final static JFileChooser fileChooser = new JFileChooser();

    static{
        fileChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY); // Se dedica a abrir carpetas
        fileChooser.setDialogTitle("Seleciona una carpeta");
    }

    public static String selectPath() {
        final int result = fileChooser.showOpenDialog(null);
        if(result == JFileChooser.APPROVE_OPTION) {
            final File folder = fileChooser.getSelectedFile();
            final String path = folder.getAbsolutePath();
            System.out.println("Se seleccionó la carpeta " + path);
            return path;
        }else {
            System.out.println("Seleccion cancelada");
            return null;
        }
    }
}

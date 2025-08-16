package meia2025.services;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

import meia2025.models.VideoGame;

public class VideoGameService {

    private List<VideoGame> videoGames;
    private final String filePath;

    public VideoGameService(String filePath) {
        this.filePath = filePath + File.separator + "list.mg";
        this.videoGames = new ArrayList<>();
        loadData();
    }

    public void saveInFile() {

        try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream(filePath))) {
            objectOutputStream.writeObject(this.videoGames);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void loadData() {
        final File file = new File(filePath);
        if (file.exists()) {
            try (ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream(filePath))) {
                final Object object = objectInputStream.readObject();
                final List<VideoGame> list = returnVideoGames(object);
                if (list == null) {
                    System.out.println("No es una lista de videojuegos.");
                    return;
                }
                this.videoGames = list;
                System.out.println("Se cargaron los datos exitosamente.");
            } catch (IOException | ClassNotFoundException e) {
                System.out.println("Error al cargar el archivo.");
                e.printStackTrace();
            }
        }else {
            System.out.println("El archivo especificado no existe.");
        }
    }

    @SuppressWarnings("unchecked")
    private List<VideoGame> returnVideoGames(Object object) {
        if (!(object instanceof List<?>))
            return null;
        final List<?> list = (List<?>) object;
        for (Object item : list) {
            if (!(item instanceof VideoGame))
                return null;
        }
        return (List<VideoGame>) list;
    }

}

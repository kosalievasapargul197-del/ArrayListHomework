package Service;

import DataBaza.DataBaza;
import models.Library;


import java.util.ArrayList;
import java.util.List;

public class LibraryServiceImpl implements LibraryService {


    @Override
    public List<Library> createLibrary(List<Library> library) {
         DataBaza.libraries.addAll(library);
         return library;
    }

    @Override
    public List<Library> getAllLibrary() {
        return DataBaza.libraries;
    }

    @Override
    public Library getLibraryById(long id) {
        if (id == 0) {
            System.out.println("Ошибка: id должен быть больше нуля");
            return null;
        }
        for (Library l : DataBaza.libraries) {
            if (l.getId() == id) {
                return l;
            }
        }
        System.out.println("Библиотека с ID " + id + " не найден!");
        return null;
    }


    @Override
    public Library updateLibrary(long id, Library library) {
        for (int i = 0; i < DataBaza.libraries.size(); i++){
            if (DataBaza.libraries.get(i).getId() == id){
                DataBaza.libraries.set(i,library);
                return library;
            }
        }
        System.out.println("Библиотека с id " + id + " не найден!");
        return null;
    }

    @Override
    public String deleteLibrary(long id) {
        boolean removed = DataBaza.libraries.removeIf(library-> library.getId() == id);
        if(removed){
            System.out.println("Библиотека с id " + id + " удалён!");
        }else {
            System.out.println("Библиотека с таким id не найден!");
        }
        return "";
    }
}

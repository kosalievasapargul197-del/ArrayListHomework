package Service;

import DataBaza.DataBaza;
import models.Library;
import models.Reader;

import java.util.List;

public class ReadServiceImpl implements ReaderService{
    @Override
    public void saveReader(Reader reader) {
        System.out.println("Читатель сохранён: " + reader);
        DataBaza.readers.add(reader);
    }

    @Override
    public List<Reader> getAllReaders() {
        return DataBaza.readers;
    }

    @Override
    public Reader getReaderById(long id) {
        if(id <= 0 ){
            System.out.println("id должен быть больше нуля");
            return null;
        }
        for(Reader r : DataBaza.readers){
            if(r.getId() == id);
            return r;
        }
        System.out.println("Читатель с id " + id + " не найден");
        return null;
    }

    @Override
    public Reader uodateReader(long id, Reader reader) {
        for(int i = 0; i < DataBaza.readers.size(); i++){
            if(DataBaza.readers.get(i).getId() == id){
                System.out.println("Читатель обновлён: " + reader);
                DataBaza.readers.set(i,reader);
                return reader;

            }
        }
        System.out.println("Читатель с id " + id + " не найден");
        return null;
    }

    @Override
    public void assignReaderToLibrary(long readerId, long libraryId) {
        Reader foundReader = null;
        for(Reader r : DataBaza.readers){
            if(r.getId() == readerId){
                foundReader = r;
                break;
            }
        }
        if(foundReader == null){
            System.out.println("Читатель с id " + readerId + " не найден!");
        }

        for(Library l : DataBaza.libraries){
            if(l.getId() == libraryId){
                System.out.println("Читатель " + foundReader.getFullName() + " добавлен в библиотеку " + libraryId);
                l.getReaders().add(foundReader);
                return;
            }
        }
        System.out.println("Библиотека с id " + libraryId + " не найден!");

    }
}

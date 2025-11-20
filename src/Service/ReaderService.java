package Service;

import models.Reader;

import java.util.List;

public interface ReaderService {
    void saveReader(Reader reader);
    List<Reader> getAllReaders();
    Reader getReaderById(long id);
    Reader uodateReader(long id, Reader reader);
    void assignReaderToLibrary(long readerId, long libraryId);
}

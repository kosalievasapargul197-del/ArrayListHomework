package Service;

import models.Library;

import java.util.List;

public interface LibraryService {
    List<Library> createLibrary(List<Library> libraries);
    List<Library> getAllLibrary();
    Library getLibraryById(long id);
    Library updateLibrary(long id, Library library);
    String deleteLibrary(long id);
}

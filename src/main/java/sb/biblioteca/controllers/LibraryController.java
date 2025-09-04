package sb.biblioteca.controllers;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sb.biblioteca.entity.Library;
import sb.biblioteca.repository.LibraryRepository;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("api/library")
public class LibraryController {

    @Autowired
    private LibraryRepository libraryRepository;

    @GetMapping
    public List<Library> listBiblioteca (){
        return libraryRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity findLibraryById (@PathVariable Integer id){
        Optional<Library> optionalLibrary = libraryRepository.findById(id);
        if (!optionalLibrary.isPresent()){
            return ResponseEntity.unprocessableEntity().build();
        }
        return ResponseEntity.ok(optionalLibrary.get());
    }

    @PostMapping
    public ResponseEntity<Library> saveLibrary (@Valid @RequestBody Library library){
        Library library1 = libraryRepository.save(library);
        return new ResponseEntity<Library>(library1, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Library> editLibrary (@PathVariable Integer id, @Valid @RequestBody Library library) {
        Optional<Library> optionalLibrary = libraryRepository.findById(id);
        if (!optionalLibrary.isPresent()){
            return ResponseEntity.unprocessableEntity().build();
        }
        library.setId(optionalLibrary.get().getId());
        libraryRepository.save(library);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Library> deleteLibrary (@PathVariable Integer id) {
        Optional<Library> optionalLibrary = libraryRepository.findById(id);
        if (!optionalLibrary.isPresent()){
            return ResponseEntity.unprocessableEntity().build();
        }
        libraryRepository.delete(optionalLibrary.get());
        return ResponseEntity.noContent().build();
    }
}



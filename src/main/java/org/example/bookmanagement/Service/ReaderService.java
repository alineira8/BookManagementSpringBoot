package org.example.bookmanagement.Service;

import org.example.bookmanagement.DTO.ReaderResponseDTO;
import org.example.bookmanagement.Entity.Reader;
import org.example.bookmanagement.Exception.ReaderNotFoundException;
import org.example.bookmanagement.Repository.ReaderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReaderService {


    @Autowired
    ReaderRepository readerRepository;
    // private ReaderRepository readerRepository;


    public Reader addReader(Reader reader) {
        return readerRepository.save(reader);
    }

    public Reader getReaderByName(String name) {
        return readerRepository.findByName(name);
    }

    public Reader updateReader(Long id, Reader newReader) {
        Reader existingReader = readerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reader not found with id " + id));

        existingReader.setName(newReader.getName());
        existingReader.setEmail(newReader.getEmail());
        existingReader.setPhone_number(newReader.getPhone_number());

        return readerRepository.save(existingReader);
    }

    public void deleteReader(Long id) {
        Reader existingReader = readerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("reader not found with id " + id));
        readerRepository.delete(existingReader);
    }
    public Reader getReaderName(String name) {
        Reader reader = readerRepository.findByName(name);
        if (reader == null) {
            throw new ReaderNotFoundException("Reader with name '" + name + "' not found");
        }
        return reader;
    }


    public ReaderResponseDTO mapToResponseDTO(Reader reader) {
        ReaderResponseDTO dto = new ReaderResponseDTO();

        dto.setName(reader.getName());
        dto.setEmail(reader.getEmail());
        return dto;
    }

    public List<Reader> getAllReaders() {
        return readerRepository.findAll();
    }


}
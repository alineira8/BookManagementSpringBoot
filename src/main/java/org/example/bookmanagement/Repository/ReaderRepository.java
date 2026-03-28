package org.example.bookmanagement.Repository;

import org.example.bookmanagement.Entity.Reader;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReaderRepository extends JpaRepository<Reader,Long> {


    Reader findByName(String name);

}


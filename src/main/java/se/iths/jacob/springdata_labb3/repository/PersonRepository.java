package se.iths.jacob.springdata_labb3.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import se.iths.jacob.springdata_labb3.model.Person;

public interface PersonRepository extends JpaRepository<Person, Integer> {
}

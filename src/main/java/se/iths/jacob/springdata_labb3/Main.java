package se.iths.jacob.springdata_labb3;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import se.iths.jacob.springdata_labb3.model.Person;
import se.iths.jacob.springdata_labb3.repository.PersonRepository;

import java.time.LocalDate;
import java.util.List;

@SpringBootApplication
public class Main implements CommandLineRunner {

    private final PersonRepository personRepository;

    public Main(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    static void main() {
        SpringApplication.run(Main.class);
    }

    @Override
    public void run(String... args) {
        boolean running = true;

        while (running) {
            IO.println("--- MENY ---");
            IO.println("1. Skapa en ny person");
            IO.println("2. Visa alla personer");
            IO.println("3. Avsluta");

            String choice = IO.readln("Välj ett alternativ: ");

            switch (choice) {
                case "1":
                    String firstName = IO.readln("Ange förnamn: ");
                    String lastName = IO.readln("Ange efternamn: ");
                    Double income = Double.parseDouble(IO.readln("Ange inkomst (t.ex. 35000): "));
                    LocalDate dob = LocalDate.parse(IO.readln("Ange födelsedatum (ÅÅÅÅ-MM-DD): "));

                    Person newPerson = new Person(firstName, lastName, income, dob);
                    personRepository.save(newPerson);
                    IO.println("Personen har sparats i MySQL!");
                    break;

                case "2":
                    List<Person> persons = personRepository.findAll();
                    if (persons.isEmpty()) {
                        IO.println("Inga personer hittades i databasen.");
                    } else {
                        for (Person p : persons) {
                            IO.println(p);
                        }
                    }
                    break;

                case "3":
                    IO.println("Avslutar applikationen");
                    running = false;
                    break;

                default:
                    IO.println("Ogiltigt val, försök igen.");
            }
            if (running) {
                IO.println("Tryck Enter för att fortsätta: ");
                IO.readln();
            }
        }
    }
}

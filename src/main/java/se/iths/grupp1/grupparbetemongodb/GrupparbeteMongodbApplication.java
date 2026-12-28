package se.iths.grupp1.grupparbetemongodb;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import se.iths.grupp1.grupparbetemongodb.model.Dessert;
import se.iths.grupp1.grupparbetemongodb.model.Drink;
import se.iths.grupp1.grupparbetemongodb.repository.DessertRepository;
import se.iths.grupp1.grupparbetemongodb.repository.DrinkRepository;

import java.util.List;

@SpringBootApplication
public class GrupparbeteMongodbApplication implements CommandLineRunner {

    @Value("${app.run.enabled:true}")
    private boolean runEnabled;

    //region repositories & constructor
    private final DrinkRepository drinkRepository;
    private final DessertRepository dessertRepository;

    public GrupparbeteMongodbApplication(DrinkRepository drinkRepository,  DessertRepository dessertRepository) {
        this.drinkRepository = drinkRepository;
        this.dessertRepository = dessertRepository;
    }
    //endregion

    public static void main(String[] args) {
        SpringApplication.run(GrupparbeteMongodbApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        if(!runEnabled)
            return;

        //region drinks

        // Delete all drinks that way no duplicates are saved WOULD NEVER DO THIS IN A REAL PROGRAM!
        drinkRepository.deleteAll();

        List<Drink> drinkList = List.of(
                new Drink("Julmust", "Soda", 0.0, 330),
                new Drink("Stark Julmust", "Alcoholic Soda", 4.5, 330),
                new Drink("Äppelcider med smak av Julknäck och Äpple", "cider", 4.5, 330),
                new Drink("Glögg", 14.5)
        );

        drinkRepository.saveAll(drinkList);

        for(Drink savedDrink : drinkRepository.findAll()) {
            IO.println(savedDrink.toString());
        }
        //endregion

        //region dessert

        dessertRepository.deleteAll();

        List<Dessert> dessertList = List.of(
                new Dessert("Kladdkaka", "Kaka", false),
                new Dessert("Kolakakor", "Småkaka", false),
                new Dessert("Ris à la Malta", "Efterrätt", true),
                new Dessert("Pepparkakscheesecake", "Tårta", true)
        );

        dessertRepository.saveAll(dessertList);

        for (Dessert savedDessert : dessertRepository.findAll()) {
            IO.println(savedDessert.toString());
        }

        //endregion

    }
}

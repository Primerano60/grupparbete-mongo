package se.iths.grupp1.grupparbetemongodb.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.mongodb.test.autoconfigure.DataMongoTest;
import org.springframework.dao.DataIntegrityViolationException;
import se.iths.grupp1.grupparbetemongodb.model.Drink;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataMongoTest
@DisplayName("DrinkRepository Tests!")
public class DrinkRepositoryTest {
    @Autowired
    private DrinkRepository drinkRepository;

    @BeforeEach
    void cleanCollection() {
        drinkRepository.deleteAll();
    }

    @Test
    @DisplayName("Saves a drink and fetches it by ID with expected fields")
    void shouldSaveAndFetchDrinkById() {
        Drink saved = drinkRepository.save(new Drink("Glögg", "Mulled Wine", 14.5, 750));

        Optional<Drink> fetched = drinkRepository.findById(saved.getId());

        assertTrue(fetched.isPresent());
        assertEquals("Glögg", fetched.get().getName());
        assertEquals("Mulled Wine", fetched.get().getType());
        assertEquals(14.5, fetched.get().getAlcoholPercentage());
        assertEquals(750, fetched.get().getVolumeMl());
    }

    @Test
    @DisplayName("Rejects saving a drink when required name is null")
    void shouldRejectNullRequiredNameAccordingToValidationRule() {
        Drink invalid = new Drink(null, 0.0);

        assertThrows(DataIntegrityViolationException.class, () -> drinkRepository.save(invalid));
    }

    @Test
    @DisplayName("Rejects saving a drink when required alcoholPercentage is null")
    void shouldRejectNullRequiredAlcoholPercentageAccordingToValidationRule() {
        Drink invalid = new Drink("Drink", null);

        assertThrows(
                DataIntegrityViolationException.class,
                () -> drinkRepository.save(invalid)
        );
    }
}

package se.iths.grupp1.grupparbetemongodb.repository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.mongodb.test.autoconfigure.DataMongoTest;
import org.springframework.dao.DataIntegrityViolationException;
import se.iths.grupp1.grupparbetemongodb.model.Dessert;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataMongoTest
@DisplayName("DessertRepository Tests")
class DessertRepositoryTest {

    @Autowired
    private DessertRepository dessertRepository;

    @BeforeEach
    void cleanCollection() {
        dessertRepository.deleteAll();
    }

    @Test
    @DisplayName("Saves a dessert and fetches it by ID")
    void shouldSaveAndFetchDessertById() {
        Dessert saved = dessertRepository.save(new Dessert("Risalamalta", "Efterrätt", true));

        Optional<Dessert> fetched = dessertRepository.findById(saved.getId());

        assertTrue(fetched.isPresent());
        assertEquals("Risalamalta", fetched.get().getName());
        assertEquals("Efterrätt", fetched.get().getCategory());
        assertEquals(true, fetched.get().getGlutenFree());
    }

    @Test
    @DisplayName("Rejects saving dessert when required name is null")
    void shouldRejectNullNameAccordingToValidationRule() {
        Dessert invalid = new Dessert(null, "Efterrätt", false);

        assertThrows(DataIntegrityViolationException.class, () -> dessertRepository.save(invalid));
    }
}
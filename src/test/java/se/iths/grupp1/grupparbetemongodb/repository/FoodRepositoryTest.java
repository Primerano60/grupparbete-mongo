package se.iths.grupp1.grupparbetemongodb.repository;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.mongodb.test.autoconfigure.DataMongoTest;
import org.springframework.dao.DataIntegrityViolationException;
import se.iths.grupp1.grupparbetemongodb.model.Food;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DataMongoTest
class FoodRepositoryTest {

    @Autowired
    private FoodRepository foodRepository;

    @BeforeEach
    void cleanCollection() {
        foodRepository.deleteAll();
    }

    @Test
    void shouldSaveAndFetchFoodById() {
        Food saved = foodRepository.save(new Food("Grönkålspaj", "Varmrätt", true));

        Optional<Food> result = foodRepository.findById(saved.getId());
        assertTrue(result.isPresent());

        Food found = result.get();
        assertEquals("Grönkålspaj", found.getName());
        assertEquals("Varmrätt", found.getCategory());
        assertEquals(Boolean.TRUE, found.getVegetarian());
    }

    @Test
    void shouldRejectFoodWithNullName() {
        Food invalid = new Food(null, "Varmrätt", true);

        assertThrows(DataIntegrityViolationException.class,
                () -> foodRepository.save(invalid));
    }
}
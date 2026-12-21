package se.iths.grupp1.grupparbetemongodb.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import se.iths.grupp1.grupparbetemongodb.model.Drink;

@Repository
public interface DrinkRepository extends MongoRepository<Drink, String> {
}

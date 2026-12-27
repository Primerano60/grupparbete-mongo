package se.iths.grupp1.grupparbetemongodb.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import se.iths.grupp1.grupparbetemongodb.model.Dessert;

@Repository
public interface DessertRepository extends MongoRepository<Dessert, String> {
}
package se.iths.grupp1.grupparbetemongodb.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import se.iths.grupp1.grupparbetemongodb.model.Food;

public interface FoodRepository extends MongoRepository <Food, String> {


}

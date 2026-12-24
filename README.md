# Grupparbete: Spring Data MongoDB

Gemensamt GitHub-repository för grupparbetet i Java 25, Spring Boot 4 och Spring Data MongoDB med MongoDB Atlas.

## Gemensamma beslut
- **Java-version:** 25
- **Spring Boot-version:** 4.2.1 (ange gruppens gemensamma stabila version)
- **Ordinarie databasnamn:** `christmasdinner_db` (samma för alla i gruppen)
- **Testdatabasnamn:** `christmasdinner_db_test` (samma för alla i gruppen)

Klusteradresser, databasanvändare och inloggningsuppgifter är individuella per elev.

## Miljövariabler
Sätts lokalt i körkonfigurationen (checka inte in riktiga lösenord i Git; URL-koda specialtecken):
- `MONGODB_URI` Fullständig Atlas-anslutningssträng för den ordinarie databasen (`readWrite` på hela den ordinarie databasen, lämna `Collection` tomt).
- `MONGODB_TEST_URI` Fullständig Atlas-anslutningssträng för testdatabasen (separat testanvändare med `readWrite` endast på testdatabasen).

## Projektstruktur
- `src/main/java/se/iths/grupp1/grupparbetemongodb/GrupparbeteMongodbApplication.java` — `CommandLineRunner` med `@Value("${app.run.enabled:true}")` och tidig `return` om `runEnabled` är `false`.
- `src/main/java/se/iths/grupp1/grupparbetemongodb/model/` — Dokumentklasser (`@Document`, `@Id`, konstruktor utan `id`, getters, `toString()`, wrapper-typer för valfria tal/booleska värden).
- `src/main/java/se/iths/grupp1/grupparbetemongodb/repository/` — Interfaces som ärver av `MongoRepository<Klass, String>`.
- `src/test/java/se/iths/grupp1/grupparbetemongodb/repository/` — `@DataMongoTest`-klasser med `@BeforeEach` som anropar `deleteAll()`.
- `src/main/resources/application.properties` — `spring.mongodb.uri=${MONGODB_URI}` och hårdkodat `spring.mongodb.database`.
- `src/test/resources/application.properties` — `spring.mongodb.uri=${MONGODB_TEST_URI}`, hårdkodat `spring.mongodb.database` och `app.run.enabled=false`.

## Collections, ansvar och valideringsregler
Alla elever ska skapa samtliga collections nedan i både sin ordinarie databas och sin testdatabas med samma valideringsregler (`Validation Action: Error`, `Validation Level: Strict`).

| Elev                       | Collection | Java-klass | Fält och datatyper                                                                                            | Obligatoriskt fält (sträng) |
|:---------------------------|:-----------|:-----------|:--------------------------------------------------------------------------------------------------------------|:----------------------------|
| `Richard Larsson Ivarsson` | `drinks`   | `Drink`    | `id` (`String`), `name` (`String`), `type` (`String`), `alcoholPercentage` (`Double`), `volumeMl` (`Integer`) | `name`, `alcoholPercentage` |
| `Martin Primerano`         | `food`     | `Food`     | `id` (`String`), `name` (`String`), `category` (`String`), `vegetarian`  (`Boolean`)                          | `name`                      |
| `Dario Lagos`              | `desserts` | `Dessert` | `id` (`String`), `name` (`String`), `category` (`String`), `glutenFree` (`Boolean`) | `name` |

### JSON-valideringsregel (`drinks`)    
Kräver att det obligatoriska fältet finns och är en sträng (tom sträng tillåts, ingen minsta längd):

```json
{
  "$jsonSchema": {
    "bsonType": "object",
    "required": ["name", "alcoholPercentage"],
    "properties": {
      "name": {
        "bsonType": "string"
      },
      "alcoholPercentage": {
        "bsonType": "double"
      }
    }
  }
}
```

### JSON-valideringsregel (`food`)

```json
{
  "$jsonSchema": {
    "bsonType": "object",
    "required": ["name"],
    "properties": {
      "name": {
        "bsonType": "string"
      }
    }
  }
}
```
### JSON-valideringsregel (`desserts`)

```json
{
  "$jsonSchema": {
    "bsonType": "object",
    "required": ["name"],
    "properties": {
      "name": {
        "bsonType": "string"
      }
    }
  }
}
```
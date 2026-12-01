1. `DigitalProductTest` checks valid and negative price updates, while `PhysicalProductTest` checks normal discounts and the 20% discount limit, including the negative-price validation bug identified and corrected in `Product.setPrice()`.

2. In `ProductServiceTest`, Mockito mocks the `ProductRepository` so the service can be tested independently of the actual repository implementation, meaning a failing test helps identify problems in the service logic or its interactions with the repository rather than in data storage.

3. The IntelliJ coverage report showed 50% class coverage, 20% method coverage, 30% line coverage and 20% branch coverage, indicating that classes such as `Customer`, `Person` and `Address` still have untested code.
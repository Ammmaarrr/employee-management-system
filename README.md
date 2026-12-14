# Employee Management System (SE423L Lab Task 11)

Maven project (Java 17) with JUnit 4 tests and a GitHub Actions pipeline.

## Rules
- Annual salary = monthly salary x 12
- Bonus = 10% of monthly salary if below Rs. 100,000, otherwise 15%
- Empty names and zero, negative or non-numeric salaries are rejected

## Run
    mvn clean compile
    mvn test
    mvn package
    java -jar target/employee-management-system-1.0-SNAPSHOT.jar

## CI
`.github/workflows/maven-ci.yml` builds and tests on every push and pull request to `main`.

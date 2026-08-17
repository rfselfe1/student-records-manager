# Student Records Manager

A Java console application for managing student records. The project was developed using a layered architecture and an incremental Git workflow.

## Features

- Add a student
- List all students
- Find a student by ID
- Update student details
- Delete a student
- Validate student ID, name and email
- Handle missing students using a custom exception
- Save and load student records using JSON
- Search for students by partial name or email
- Automated service-layer testing
- Manual user test cases

## Technologies Used

- Java 17
- Apache Maven
- Jackson
- JUnit 5
- Git
- GitHub
- Visual Studio Code

## Project Structure

```text
src/main/java/com/example/studentmanager/
├── app/          - Console user interface
├── exception/    - Custom exceptions
├── model/        - Student model
├── repository/   - Data persistence
└── service/      - Business logic

src/test/java/com/example/studentmanager/
├── repository/   - In-memory test repository
└── service/      - JUnit service tests

docs/
└── USER_TEST_CASES.md
```

## Running the Application

Compile the project:

```bash
mvn clean compile
```

Then run `Main.java` from your IDE.

The application displays a console menu where users can manage student records.

## Running the Tests

Run:

```bash
mvn test
```

JUnit 5 is used to test the service layer.

## Data Persistence

Student records are stored in a JSON file using Jackson.

The repository layer separates data storage from the application's business logic.

## Testing

The project contains two forms of testing:

- **Automated testing:** JUnit 5 service-layer tests using an in-memory repository.
- **Manual user testing:** Test cases covering the application's main user actions are documented in `docs/USER_TEST_CASES.md`.

## Git Workflow

The project was developed incrementally using separate branches for different stages of development.

Examples include:

- `feature/student-model`
- `feature/repository`
- `feature/student-service`
- `feature/console-menu`
- `test/service-tests`
- `extension/search`

This provides a clear history of how the application developed over time.

## Extension Features

### Student Search

Users can search for students using part of their name or email address.

The search functionality uses Java Streams and filtering.

## Future Improvements

Possible future improvements include:

- Student sorting
- Grades and average calculations
- CSV export
- Logging
- Additional repository testing
- Mockito-based testing
- Improved email validation
- Database persistence
# Spring Boot Project

This project is a Spring Boot application designed to demonstrate how to build, run, and deploy a Java application using Gradle and Docker.

## Prerequisites

- **JDK 21**: Ensure you have JDK 21 installed and configured in your environment.
- **Gradle**: The project uses the Gradle Wrapper (`gradlew`), so you don't need to install Gradle separately.

## Building the Project

### 1. Build the JAR

To build the Spring Boot project and create a JAR file, run the following command in the root directory of the project:

```bash
./gradlew clean build
```

This command will clean the previous builds and compile the project, packaging it into a JAR file located in the `build/libs` directory.

### 2. Run the Application

You can run the Spring Boot application using the Gradle `bootRun` task:

```bash
./gradlew bootRun
```

This command will start the application on the default port (port 8080). Open your browser and go to [localhost:8080](http://localhost:8080). You should see a landing page.


### 3. Demo Some Requests

Use your command prompt or terminal to do this.  Make sure you have curl command in your command prompt or terminal.

1. **Create New Product**:

   ```bash
        curl -X POST "http://localhost:8080/create?name=Ibanez%20Jem777FP&price=3200" -H "Accept: application/json"
   ```

2. **Show All Products (for this, use your Internet browser)**:

    ```bash
        http://localhost:8080/products 
    ```

3. **Change the Price of an Existing Product (change the {id} to one of the IDs shown in point 2 above)**:

   ```bash
        curl -X PUT "http://localhost:8080/{id}/price?newPrice=4000" -H "Accept: application/json" 
   ```

## Cleaning Up

To clean the project and remove all the generated files, run:

```bash
./gradlew clean
```
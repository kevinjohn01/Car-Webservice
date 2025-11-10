# Car Webservice REST API

A simple **Java Spring Boot** REST API that returns a `Car` object based on its type (`electrical`, `sport`, `twowheels`).  

## Assumptions
- Every car have engine, wheels, and parts
- All the type of cars have fixed different set of parts that assigned when the car is created
- The specific type of car must inherit `Car` abstract class
- The webservice supports three defined car types, electrical, 2wheels, and sport
- Car properties such as engine type, wheels, and fuel are simplified
- Some attributes are specific to a car type and hardcoded to illustrate inheritance
- Adding new car types requires creating a new `CarCreator` implementation
- Unknown car types return `404 not found`
- Blank or invalid type values return `400 Bad Request`.

## Features
- REST endpoint: `GET /api/cars/{type}`
- Returns JSON response describing the requested car type
- Input validation (`@NotBlank`)
- Factory pattern for car creation
- DTO mapper for response objects
- Centralized exception handling

## File Structure
```
src/main/java/com/example/carservice/
│
├── controller/
│ └── CarController.java # REST Controller
│
├── dto/
│ └── CarDto.java # Data Transfer Object
├── exception/
│ ├── CarNotFoundException.java # Base Car class
│ └── GlobalExceptionHandler.java
│
├── model/
│ ├── Car.java # Base Car class
│ ├── ElectricCar.java
│ ├── ElectricPowered.java # Interface for electrical car
│ ├── Part.java # Class for parts
│ ├── SportCar.java
│ ├── SportPerformance.java # Interface for sport car
│ └── TwoWheelsCar.java
│
├── service/
│ ├── CarCreator.java
│ ├── CarFactory.java
│ ├── CarService.java # Service layer
│ ├── CarServiceImpl.java
│ ├── ElectricalCarCreator.java
│ ├── SportCarCreator.java
│ └── TwoWheelsCarCreator.java
│
└── mapper/
└── CarMapper.java # Converts Car to CarDto
```

## Run the Application

### **Prerequisites**
- **Java 17+**
- **Maven 3.8+**

### **Build and Run**
```bash
# Clean and build
mvn clean install

# Run Spring Boot app
mvn spring-boot:run

```
Server will start at 
```
http://localhost:8080
```

### Run Tests
This project includes controller and service unit tests
```commandline
mvn test
```
Example Test Output
```
-------------------------------------------------------
T E S T S
-------------------------------------------------------
Running com.example.carservice.controller.CarControllerTest
Tests run: 4, Failures: 0, Errors: 0, Skipped: 0
-------------------------------------------------------
BUILD SUCCESS
-------------------------------------------------------
-------------------------------------------------------
T E S T S
-------------------------------------------------------
Running com.example.carservice.controller.CarControllerTest
Tests run: 4, Failures: 0, Errors: 0, Skipped: 0
-------------------------------------------------------
BUILD SUCCESS
-------------------------------------------------------
```

## API Endpoints
### GET /api/cars/{type}
- Type that can be requested
  - GET /api/cars/electrical
  - GET /api/cars/twowheels
  - GET /api/cars/sport
- Example Response
```
{
    "name": "Yamaha NMAX",
    "type": "twowheels",
    "engine": "155cc",
    "wheels": 2,
    "parts": [
        {
            "name": "Engine",
            "function": "Provides power"
        },
        {
            "name": "Handlebar",
            "function": "Steering control"
        },
        {
            "name": "Wheels",
            "function": "Front and rear wheels"
        },
        {
            "name": "Chain",
            "function": "Transfers power to rear wheel"
        }
    ],
    "extras": {}
}
```
Example Error Response
```commandline
GET /api/v1/cars/%20

Validation failed: getCarByType.type: must not be blank
```
```commandline
GET /api/v1/cars/a

Car type 'a' not recognized.
```

## Technology
- Language: Java
- Framework: Spring Boot 3
- Validation: Jakarta Validation (JSR-380)
- Testing Framework: JUnit 5, Mockito, MockMvc
- Build Tool: Maven
- JSON Mapper: Jackson

## Author
Kevin John Wesley Hutabarat





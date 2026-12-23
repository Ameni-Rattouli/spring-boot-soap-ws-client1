SOAP Web Service Consumer – Loan Simulation

📌 Project Overview

This project is a REST API developed using Spring Boot that consumes a SOAP Web Service to perform loan simulations.

It acts as a REST-to-SOAP client, allowing users to send HTTP requests and receive loan simulation results in JSON format.

🛠️ Technologies Used

Java 23

Spring Boot 3.5.7

Maven

Spring Web

Spring Web Services

SOAP

JAXB

Postman

🏗️ Architecture

The application follows a REST-to-SOAP communication architecture:

Postman: Sends HTTP GET requests.

Consumer (REST API): Receives requests and processes parameters.

Provider (SOAP Web Service): Performs the loan simulation.

JSON Response: Returns the simulation results to the client.

📂 Project Structure

spring-boot-soap-ws-client1/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/example/soap/ws/
│       │       ├── LoanController.java
│       │       ├── SoapClient.java
│       │       ├── SoapConfig.java
│       │       └── stub/
│       └── resources/
│           └── wsdl/
│               └── loanEligibility.wsdl
├── pom.xml
└── .gitignore

⚙️ Configuration

The Consumer runs on port 8083 and communicates with the SOAP Provider running on port 8081.

server.port=8083
spring.application.name=spring-boot-soap-ws-client1

SOAP Web Service endpoint:

http://localhost:8081/ws

🚀 Running the Application

Make sure the SOAP Provider is running first.

Then start the Consumer using Maven:

mvn spring-boot:run

The REST API will be available at:

http://localhost:8083

🧪 API Testing with Postman

Loan Simulation

Endpoint:

GET /api/loans/simulate

Landon Hotel - Spring Boot Project

This project was built by following the LinkedIn course “Learning Spring
6 with Spring Boot 3” by Frank P Moley.

The goal of this project is to learn how to build an application based
on Spring Boot using modern concepts of Spring 6 and Spring Boot 3,
implementing a clean architecture with entities, repositories, services,
and REST controllers.

------------------------------------------------------------------------

📂 Project Structure

    landon-hotel
    │── .idea/
    │── .vscode/
    │── src/
    │   └── main/
    │       └── java/
    │           └── dev.jmvillanueva.landonHotel/
    │               ├── data/
    │               │   ├── entity/
    │               │   │   ├── Guest.java
    │               │   │   ├── Reservation.java
    │               │   │   └── Room.java
    │               │   └── repository/
    │               │       ├── GuestRepository.java
    │               │       ├── ReservationRepository.java
    │               │       └── RoomRepository.java
    │               ├── service/
    │               │   └── model/
    │               │       └── RoomReservationService.java
    │               ├── web/
    │               │   ├── api/
    │               │   │   ├── GuestApiController.java
    │               │   │   ├── ReservationsApiController.java
    │               │   │   └── RoomApiController.java
    │               │   └── controller/
    │               │       ├── OccupancyController.java
    │               │       ├── RoomController.java
    │               │       └── WelcomeController.java
    │               ├── exception/
    │               │   ├── BadRequestException.java
    │               │   └── NotFoundException.java
    │               ├── CLRunner.java
    │               └── LandonHotelApplication.java

------------------------------------------------------------------------

🚀 Technologies Used

-   Java 17+
-   Spring Boot 3
-   Spring Data JPA
-   Spring Web (REST Controllers)
-   Maven as dependency manager
-   H2 Database (for testing purposes)

------------------------------------------------------------------------

📌 Main Components

-   Entities (entity) → Represent database tables (Guest, Reservation,
    Room).
-   Repositories (repository) → Interfaces to access the database using
    Spring Data JPA.
-   Service (RoomReservationService) → Contains the main business logic
    of the system.
-   Web Layer (api and controller)
    -   api → REST controllers to expose data as JSON.
    -   controller → MVC controllers to handle traditional views.
-   Exceptions (exception) → Centralized error handling such as
    BadRequestException and NotFoundException.
-   Main App (LandonHotelApplication) → Main class that starts the
    application.

------------------------------------------------------------------------

▶️ Running the Project

1.  Clone the repository

        git clone <repository-url>
        cd landon-hotel

2.  Build and run with Maven

        mvn spring-boot:run

3.  The application will be available at:

        http://localhost:8080

------------------------------------------------------------------------

📚 Resources

-   Reference course: Learning Spring 6 with Spring Boot 3 - Frank P
    Moley
-   Official Spring documentation:
    https://spring.io/projects/spring-boot

------------------------------------------------------------------------

✍️ Author: Jhonny Villanueva

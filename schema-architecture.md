# Architecture summary
This Spring Boot application serves exclusively as a RESTful backend API, using REST controllers (`@RestController`) to communicate via JSON with the external desktop frontend (Tauri + Angular).
It interacts with a single MySQL relational database for persistent data storage.
All REST controllers route incoming requests through a service layer, which handles business logic and delegates data operations to the repositories.
MySQL uses Spring Data JPA entities to map and manage structured relational data.

# Numbered flow of data and control
1. **User Interface Interaction:** Users interact with the desktop application built with Tauri and Angular, which sends HTTP/JSON requests via Angular services (`HttpClient`) to the backend API.
2. **Controller Routing:** Incoming HTTP requests are routed based on URL and method to REST Controllers (`@RestController`) to validate input and coordinate the request flow.
3. **Business Logic Execution:** Controllers delegate processing to the Service Layer, which enforces business rules, runs validations, and coordinates workflows.
4. **Repository Abstraction:** The service layer calls Spring Data JPA repositories to abstract data persistence and retrieval.
5. **Database Access:** Repositories query the underlying MySQL database directly to read or persist structured relational data.
6. **Model Binding:** Retrieved database records are automatically mapped into Java objects, converting relational rows into `@Entity` JPA classes.
7. **Response Serialization:** The resulting models (or DTOs) are returned to the REST controller, serialized into JSON HTTP responses, and sent back to the Angular frontend to update the UI.

# dependency Injection and Layered Architecture

1. Dependency Injection
Definition

Dependency Injection (DI) is a technique where an object receives the objects it depends on from an external source instead of creating them itself.

In simple words:

Don't create your dependency yourself; let Spring provide it to you.

Without Dependency Injection

Suppose UserController needs UserService.

You could write:

public class UserController {


    UserService userService = new UserServiceImpl();


}

Here the controller is creating the service:

UserController
      |
      | new
      ↓
UserServiceImpl

This creates tight coupling.

With Dependency Injection

Instead:

public class UserController {


    private final UserService userService;


    public UserController(UserService userService) {
        this.userService = userService;
    }
}

Now the controller says:

"I need a UserService. Someone else should give it to me."

Spring provides it.

UserController
      ↑
      |
Spring IoC Container
      |
      ↓
UserServiceImpl
Real-world example

Think about a car.

A car needs an engine.

Without DI:

Car → creates → Engine

With DI:

Engine is provided → Car

The car doesn't manufacture its own engine.

2. Dependency
Definition

A dependency is an object that another object needs to perform its work.

Example:

public class UserController {


    private final UserService userService;


}

Here:

UserService

is a dependency of:

UserController

Because UserController needs UserService.

Similarly:

public class UserServiceImpl {


    private final UserRepository userRepository;


}

UserRepository is a dependency of UserServiceImpl.

So your application has:

UserController
      ↓ depends on
UserService
      ↓ depends on
UserRepository
3. IoC — Inversion of Control

This is one of the most important Spring concepts.

Definition

IoC means Spring takes control of creating and managing objects instead of your application manually creating them.

Normally Java does:

UserService service = new UserServiceImpl();

You control object creation.

With Spring:

@Service
public class UserServiceImpl {
}

Spring creates the object.

So:

Traditional Java


You
 ↓
new UserServiceImpl()
 ↓
Object

Spring:

Spring
 ↓
creates UserServiceImpl
 ↓
manages object
 ↓
injects where required

That's Inversion of Control.

Easy exam definition

IoC is a principle where the control of object creation and dependency management is transferred from the programmer to the Spring container.

4. IoC Container
Definition

The IoC Container is the part of Spring that creates, stores, manages, and injects Spring Beans.

Think of it as a big object manager.

For example:

@Service
public class UserServiceImpl {
}

Spring creates:

UserServiceImpl object

and keeps it inside the IoC Container.

Then:

@RestController
public class UserController {


    public UserController(UserService userService) {
        ...
    }
}

Spring sees:

UserController needs UserService

and finds the appropriate bean.

Simple diagram
              Spring IoC Container
        ┌─────────────────────────────┐
        │                             │
        │ UserController              │
        │ UserServiceImpl             │
        │ UserRepositoryImpl          │
        │                             │
        └─────────────────────────────┘
                 ↓
          Creates & injects
5. Bean
Definition

A Spring Bean is an object that is created and managed by the Spring IoC container.

Example:

@Service
public class UserServiceImpl {
}

Spring creates an object:

UserServiceImpl service = ...

That object is a Spring Bean.

Common annotations that create beans:

@Component
@Service
@Repository
@Controller
@RestController

For example:

@Repository
public class UserRepositoryImpl {
}

The repository object becomes a Spring Bean.

6. Constructor Injection
Definition

Constructor Injection is a form of dependency injection where dependencies are provided through the class constructor.

Example:

@Service
public class UserServiceImpl {


    private final UserRepository userRepository;


    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
}

Here Spring calls something conceptually like:

new UserServiceImpl(userRepository);

Spring does this for you.

Why constructor injection?

Because the dependency is required for the object to work.

UserServiceImpl
      ↓
cannot work properly without
      ↓
UserRepository

Constructor injection makes that requirement clear.

7. Why avoid new?

You were previously learning code like:

UserServiceImp userServiceImp = new UserServiceImp();

In Spring applications, don't manually create Spring-managed dependencies like this.

Instead:

public UserController(UserService userService) {
    this.userService = userService;
}

Spring manages the object.

Benefits
Loose coupling
Easier testing
Spring manages object lifecycle
Dependencies are clearly visible
Easier to replace implementations
8. Layered Architecture

Your assignment says:

Controller
    ↓
Service
    ↓
Repository

This is Layered Architecture.

Definition

Layered architecture divides an application into separate layers, where each layer has a specific responsibility.

For your application:

Client
  ↓
Controller
  ↓
Service
  ↓
Repository
  ↓
Data
9. Controller Layer
Definition

The Controller handles HTTP requests and sends HTTP responses.

It is the entry point of your REST API.

Example:

@RestController
@RequestMapping("/api/users")
public class UserController {


    private final UserService userService;


    public UserController(UserService userService) {
        this.userService = userService;
    }


    @GetMapping
    public List<User> getUsers() {
        return userService.getUsers();
    }
}

The controller receives:

GET /api/users

and calls:

userService.getUsers();
Controller should NOT do this

Don't put business logic like:

for (User user : users) {
    if (user.getId() == id) {
        ...
    }
}

inside the controller.

That's repository/service responsibility.

Easy definition

Controller is responsible for handling HTTP requests and responses.

10. Service Layer
Definition

The Service layer contains business logic.

Example:

@Service
public class UserServiceImpl implements UserService {


    private final UserRepository userRepository;


    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    public List<User> getUsers() {
        return userRepository.getUsers();
    }
}

Suppose your application has a rule:

Usernames must be unique.

That rule belongs in the service.

public void addUser(User user) {


    boolean exists = userRepository.getUsers()
            .stream()
            .anyMatch(u -> u.getUsername()
            .equals(user.getUsername()));


    if (exists) {
        throw new RuntimeException("Username already exists");
    }


    userRepository.addUser(user);
}

The controller shouldn't contain this logic.

Easy definition

Service layer contains the application's business logic and coordinates operations between the controller and repository.

11. Repository Layer
Definition

The Repository layer is responsible for accessing and managing data.

Currently you're using:

ArrayList<User>

So:

@Repository
public class UserRepositoryImpl {


    private final List<User> users = new ArrayList<>();


}

The repository handles:

add
find
update
delete

Example:

public Optional<User> getUserById(int id) {


    for (User user : users) {


        if (user.getId() == id) {
            return Optional.of(user);
        }
    }


    return Optional.empty();
}

Later, when you learn databases, the repository might use:

JPA
 ↓
Hibernate
 ↓
PostgreSQL/MySQL

The controller and service don't need to know how the data is stored.

Easy definition

Repository is responsible for data access and persistence operations.

12. Complete Layer Example

Suppose you send:

POST /api/users

with:

{
    "username": "Bala",
    "password": "1234"
}
Step 1 — Controller
@PostMapping
public void addUser(@RequestBody User user) {
    userService.addUser(user);
}

Controller receives the request.

HTTP
 ↓
Controller
Step 2 — Service

Controller calls:

userService.addUser(user);

Service:

public void addUser(User user) {


    // business logic


    userRepository.addUser(user);
}
Controller
    ↓
Service
Step 3 — Repository

Repository:

public void addUser(User user) {
    users.add(user);
}
Service
    ↓
Repository
    ↓
ArrayList

Complete flow:

POST /api/users
       ↓
UserController
       ↓
UserService
       ↓
UserRepository
       ↓
ArrayList
13. Why do we need layers?

Imagine putting everything into one controller:

@RestController
public class UserController {


    // HTTP
    // validation
    // business logic
    // ArrayList
    // database
    // update
    // delete
    // authentication
}

This becomes difficult to maintain.

Instead:

Controller
   ↓
HTTP responsibility


Service
   ↓
Business responsibility


Repository
   ↓
Data responsibility

Each class has one main responsibility.

This also relates directly to the Single Responsibility Principle (SRP) from SOLID.

14. Interface vs Implementation

Your assignment uses:

UserService
UserServiceImpl


UserRepository
UserRepositoryImpl

Why?

Interface

Defines what can be done.

public interface UserService {


    void addUser(User user);


    List<User> getUsers();


}

It says:

A UserService must provide these operations.

Implementation

Defines how it is done.

@Service
public class UserServiceImpl implements UserService {


    @Override
    public void addUser(User user) {
        // implementation
    }


    @Override
    public List<User> getUsers() {
        // implementation
    }
}

So:

UserService
    ↓
WHAT


UserServiceImpl
    ↓
HOW
15. DTO

DTO is extremely important in backend development.

Definition

DTO = Data Transfer Object

A DTO is an object used specifically to transfer data between different layers or between the client and server.

Instead of directly exposing your User model, you use:

UserRequest
UserResponse
16. UserRequest

Suppose client sends:

{
    "username": "Bala",
    "password": "1234"
}

Create:

public class UserRequest {


    private String username;
    private String password;


}

This represents data coming into your application.

Therefore:

Client
  ↓
UserRequest
17. UserResponse

Suppose internally your User contains:

id
username
password
userNumber

You don't want to send the password back.

So:

public class UserResponse {


    private int id;
    private String username;
    private long userNumber;
}

Response:

{
    "id": 1,
    "username": "Bala",
    "userNumber": 9876543210
}

Password isn't exposed.

Therefore:

User
 ↓
UserResponse
 ↓
JSON
18. Why DTO instead of User directly?

Without DTO:

Client
  ↓
User
  ↓
Database
  ↓
User
  ↓
Client

This tightly connects your API to your internal model.

With DTO:

Client
  ↓
UserRequest
  ↓
Service
  ↓
User
  ↓
Repository

Response:

Repository
  ↓
User
  ↓
UserResponse
  ↓
Client

This gives you better control over what enters and leaves your application.

19. Real-world analogy

Think about a restaurant.

Customer
    ↓
Waiter
    ↓
Kitchen
    ↓
Storage

Mapping it to Spring:

Customer
    ↓
Controller
    ↓
Service
    ↓
Repository
Controller = Waiter

Takes the request.

Service = Kitchen

Applies the rules and prepares the operation.

Repository = Storage

Gets/stores the data.

The customer doesn't directly enter the storage room.

Similarly:

Client ❌→ Repository
Client ❌→ Database


Client → Controller → Service → Repository
20. Complete picture for your project
                         Spring IoC Container
                    ┌──────────────────────────┐
                    │                          │
                    │ UserController           │
                    │ UserServiceImpl          │
                    │ UserRepositoryImpl       │
                    │                          │
                    └──────────────────────────┘
                              │
                              │ DI
                              ↓


Client
  │
  │ POST /api/users
  ↓
UserController
  │
  │ UserRequest
  ↓
UserService
  │
  │ Business Logic
  ↓
UserRepository
  │
  │ Data Access
  ↓
ArrayList<User>
21. Exam definitions — remember these
Dependency Injection

Dependency Injection is a technique in which an object's dependencies are provided by an external container instead of the object creating them itself.

IoC

Inversion of Control is a principle where control of object creation and dependency management is transferred from the application code to the Spring container.

IoC Container

The IoC Container is responsible for creating, configuring, managing, and injecting Spring Beans.

Bean

A Bean is an object that is created and managed by the Spring IoC container.

Constructor Injection

Constructor Injection is a dependency injection technique where dependencies are provided through a class constructor.

Controller

Controller handles HTTP requests and responses and delegates work to the service layer.

Service

Service contains business logic and coordinates operations between the controller and repository.

Repository

Repository handles data access and persistence operations.

Layered Architecture

Layered Architecture divides an application into separate layers with specific responsibilities, such as Controller, Service, and Repository.

DTO

DTO (Data Transfer Object) is an object used to transfer data between different layers or between a client and server.

22. Most important thing to understand

Don't just memorize the annotations.

Understand this:

@RestController
      ↓
HTTP responsibility


@Service
      ↓
Business responsibility


@Repository
      ↓
Data responsibility

And dependency injection:

Controller
     ↓ needs
Service
     ↓ needs
Repository


Spring creates all three
        ↓
Spring connects them
        ↓
You don't use new

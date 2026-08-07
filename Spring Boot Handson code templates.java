# SPRING BOOT + MICROSERVICES

# MINIMUM "MUST MEMORIZE & WRITE LIVE" SHEET

## The Rule

```text
MEMORIZE:
→ annotations
→ class/interface structure
→ method signatures
→ request/response flow
→ common code templates
→ where each component belongs

REFER WHEN NEEDED:
→ exact property names
→ uncommon configuration
→ advanced Kafka configuration
→ advanced Security configuration
→ exact cloud/Kubernetes syntax
→ obscure framework APIs
```

---

# 1. SPRING BOOT APPLICATION

This must be automatic.

```java
@SpringBootApplication
public class FlightApplication {

    public static void main(String[] args) {

        SpringApplication.run(
                FlightApplication.class,
                args
        );
    }
}
```

Remember:

```text
@SpringBootApplication
        ↓
@Configuration
@EnableAutoConfiguration
@ComponentScan
```

---

# 2. BASIC PROJECT STRUCTURE

Memorize the navigation.

```text
src/main/java
│
└── com.example.flight
    │
    ├── FlightApplication.java
    │
    ├── controller
    │   └── FlightController.java
    │
    ├── service
    │   └── FlightService.java
    │
    ├── repository
    │   └── FlightRepository.java
    │
    ├── entity
    │   └── Flight.java
    │
    ├── dto
    │   ├── FlightRequest.java
    │   └── FlightResponse.java
    │
    ├── exception
    │   ├── FlightNotFoundException.java
    │   └── GlobalExceptionHandler.java
    │
    ├── client
    │   └── PaymentClient.java
    │
    └── config
        └── SecurityConfig.java
```

Mental flow:

```text
Request
 ↓
Controller
 ↓
Service
 ↓
Repository / External Client
 ↓
Database / Other Microservice
```

---

# 3. DEPENDENCY INJECTION

Prefer constructor injection.

```java
@Service
public class FlightService {

    private final FlightRepository repository;

    public FlightService(
            FlightRepository repository) {

        this.repository = repository;
    }
}
```

Remember:

```text
@Autowired
→ Spring injects dependency

Constructor injection
→ preferred
```

---

# 4. REST CONTROLLER

```java
@RestController
@RequestMapping("/api/flights")
public class FlightController {

    private final FlightService service;

    public FlightController(
            FlightService service) {

        this.service = service;
    }

    @GetMapping("/{id}")
    public FlightResponse getFlight(
            @PathVariable Long id) {

        return service.getFlight(id);
    }
}
```

Memorize:

```text
@RestController
@RequestMapping
@GetMapping
@PostMapping
@PutMapping
@PatchMapping
@DeleteMapping
@PathVariable
@RequestParam
@RequestBody
```

---

# 5. GET

```java
@GetMapping("/{id}")
public FlightResponse getFlight(
        @PathVariable Long id) {

    return service.getFlight(id);
}
```

---

# 6. QUERY PARAMETER

Request:

```text
/api/flights?status=BOOKED
```

Code:

```java
@GetMapping
public List<FlightResponse> getFlights(
        @RequestParam String status) {

    return service.getFlights(status);
}
```

Optional:

```java
@RequestParam(required = false)
String status
```

---

# 7. PATH VARIABLE

Request:

```text
/api/flights/101
```

Code:

```java
@GetMapping("/{id}")
public FlightResponse getFlight(
        @PathVariable Long id) {

    return service.getFlight(id);
}
```

Memory:

```text
/{id}
+
@PathVariable
```

---

# 8. POST

```java
@PostMapping
public ResponseEntity<FlightResponse> create(
        @RequestBody FlightRequest request) {

    FlightResponse response =
            service.create(request);

    return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(response);
}
```

---

# 9. PUT

```java
@PutMapping("/{id}")
public FlightResponse update(
        @PathVariable Long id,
        @RequestBody FlightRequest request) {

    return service.update(id, request);
}
```

---

# 10. DELETE

```java
@DeleteMapping("/{id}")
@ResponseStatus(HttpStatus.NO_CONTENT)
public void delete(
        @PathVariable Long id) {

    service.delete(id);
}
```

---

# 11. RESPONSE ENTITY

```java
return ResponseEntity
        .ok(response);
```

Created:

```java
return ResponseEntity
        .status(HttpStatus.CREATED)
        .body(response);
```

Not found:

```java
return ResponseEntity
        .notFound()
        .build();
```

---

# 12. SERVICE

```java
@Service
public class FlightService {

    private final FlightRepository repository;

    public FlightService(
            FlightRepository repository) {

        this.repository = repository;
    }

    public FlightResponse getFlight(
            Long id) {

        Flight flight =
                repository.findById(id)
                        .orElseThrow(
                                () -> new FlightNotFoundException(
                                        "Flight not found"
                                )
                        );

        return new FlightResponse(
                flight.getId(),
                flight.getName()
        );
    }
}
```

Mental rule:

```text
Controller
→ HTTP

Service
→ business logic

Repository
→ database
```

---

# 13. ENTITY

Minimum JPA entity:

```java
@Entity
@Table(name = "flights")
public class Flight {

    @Id
    @GeneratedValue(
            strategy = GenerationType.IDENTITY
    )
    private Long id;

    private String name;

    private double price;

    protected Flight() {
    }

    public Flight(
            String name,
            double price) {

        this.name = name;
        this.price = price;
    }

    // getters/setters
}
```

Memorize:

```text
@Entity
@Table
@Id
@GeneratedValue
```

---

# 14. JPA REPOSITORY

```java
public interface FlightRepository
        extends JpaRepository<Flight, Long> {

}
```

This one line is extremely important.

Remember common methods:

```text
save()
findById()
findAll()
deleteById()
existsById()
count()
```

---

# 15. DERIVED QUERY

```java
List<Flight> findByName(
        String name);
```

Multiple conditions:

```java
List<Flight> findByNameAndPriceGreaterThan(
        String name,
        double price);
```

Don't memorize every possible derived-query keyword.

Know the pattern:

```text
findBy
+ Field
+ And/Or
+ Condition
```

---

# 16. JPQL

```java
@Query("""
       SELECT f
       FROM Flight f
       WHERE f.price > :price
       """)
List<Flight> findExpensiveFlights(
        @Param("price") double price);
```

Remember:

```text
@Query
@Param
```

---

# 17. JPA RELATIONSHIPS

Know these annotations:

```text
@OneToOne
@OneToMany
@ManyToOne
@ManyToMany
@JoinColumn
```

Most common:

```java
@ManyToOne
@JoinColumn(name = "customer_id")
private Customer customer;
```

---

# 18. LAZY vs EAGER

Remember only the concept:

```text
LAZY
→ load when needed

EAGER
→ load immediately
```

For collections, lazy loading is commonly preferred to avoid unnecessary data loading.

---

# 19. DTO

Request DTO:

```java
public class FlightRequest {

    private String name;
    private double price;

    // getters/setters
}
```

Response DTO:

```java
public class FlightResponse {

    private Long id;
    private String name;
    private double price;

    public FlightResponse(
            Long id,
            String name,
            double price) {

        this.id = id;
        this.name = name;
        this.price = price;
    }
}
```

Mental rule:

```text
Entity
→ database model

DTO
→ API model
```

---

# 20. VALIDATION

DTO:

```java
public class FlightRequest {

    @NotBlank
    private String name;

    @Positive
    private double price;
}
```

Controller:

```java
@PostMapping
public FlightResponse create(
        @Valid
        @RequestBody FlightRequest request) {

    return service.create(request);
}
```

Important annotations:

```text
@NotNull
@NotBlank
@NotEmpty
@Size
@Min
@Max
@Positive
@Email
@Pattern
@Valid
```

Don't memorize every validation annotation.

Memorize the pattern:

```text
DTO annotation
+
@Valid in controller
```

---

# 21. GLOBAL EXCEPTION HANDLING

Exception:

```java
public class FlightNotFoundException
        extends RuntimeException {

    public FlightNotFoundException(
            String message) {

        super(message);
    }
}
```

Handler:

```java
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(
            FlightNotFoundException.class
    )
    public ResponseEntity<String> handleNotFound(
            FlightNotFoundException ex) {

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(ex.getMessage());
    }
}
```

Memorize:

```text
@RestControllerAdvice
@ExceptionHandler
```

---

# 22. TRANSACTION

Service method:

```java
@Transactional
public void bookFlight(
        Long flightId) {

    // database operations

}
```

Read-only:

```java
@Transactional(readOnly = true)
public Flight getFlight(Long id) {

    return repository
            .findById(id)
            .orElseThrow();
}
```

Mental rule:

```text
Multiple related DB operations
+
must succeed/fail together
→ @Transactional
```

---

# 23. TRANSACTION ROLLBACK

Basic interview memory:

```text
RuntimeException
→ default rollback behavior

Checked exception
→ does not automatically trigger rollback by default
```

Can specify:

```java
@Transactional(
        rollbackFor = Exception.class
)
```

---

# 24. SPRING AOP

Basic concepts:

```text
Aspect
Join Point
Advice
Pointcut
Proxy
```

Template:

```java
@Aspect
@Component
public class LoggingAspect {

    @Around(
        "execution(* com.example..service..*(..))"
    )
    public Object log(
            ProceedingJoinPoint joinPoint)
            throws Throwable {

        System.out.println(
                "Before: " +
                joinPoint.getSignature()
        );

        Object result =
                joinPoint.proceed();

        System.out.println(
                "After"
        );

        return result;
    }
}
```

Remember common advice:

```text
@Before
@After
@AfterReturning
@AfterThrowing
@Around
```

---

# 25. LOGGING

Use SLF4J.

```java
@Slf4j
@Service
public class FlightService {

    public void book() {

        log.info(
                "Booking flight: {}",
                flightId
        );

        log.error(
                "Booking failed",
                exception
        );
    }
}
```

Without Lombok:

```java
private static final Logger log =
        LoggerFactory.getLogger(
                FlightService.class
        );
```

Remember levels:

```text
TRACE
DEBUG
INFO
WARN
ERROR
```

---

# 26. CONFIGURATION

`application.yml`:

```yaml
server:
  port: 8080

spring:
  application:
    name: flight-service
```

Don't memorize exact YAML syntax for every technology.

Memorize:

```text
application.yml
application.properties
@Value
@ConfigurationProperties
```

---

# 27. CONFIGURATION PROPERTIES

```java
@ConfigurationProperties(
        prefix = "flight"
)
public class FlightProperties {

    private String currency;

    private int timeout;
}
```

Concept:

```text
configuration
→ strongly typed Java object
```

---

# 28. FEIGN CLIENT

Enable:

```java
@EnableFeignClients
@SpringBootApplication
public class FlightApplication {

    public static void main(String[] args) {

        SpringApplication.run(
                FlightApplication.class,
                args
        );
    }
}
```

Client:

```java
@FeignClient(
        name = "payment-service"
)
public interface PaymentClient {

    @GetMapping("/api/payments/{id}")
    PaymentResponse getPayment(
            @PathVariable Long id);
}
```

Service:

```java
@Service
public class FlightService {

    private final PaymentClient paymentClient;

    public FlightService(
            PaymentClient paymentClient) {

        this.paymentClient =
                paymentClient;
    }

    public void book() {

        PaymentResponse payment =
                paymentClient.getPayment(101L);
    }
}
```

Mental flow:

```text
Service
 ↓
Feign Interface
 ↓
HTTP
 ↓
Another Microservice
```

---

# 29. FEIGN POST

```java
@PostMapping("/api/payments")
PaymentResponse createPayment(
        @RequestBody PaymentRequest request);
```

That's enough to write most basic Feign questions.

---

# 30. REST CLIENT CHOICE

Know the names:

```text
Feign
RestClient
WebClient
```

For modern Spring applications:

```text
Feign
→ declarative service-to-service HTTP

WebClient
→ reactive/non-blocking HTTP

RestClient
→ synchronous HTTP client
```

You don't need to memorize every API.

---

# 31. PAGINATION

Controller:

```java
@GetMapping
public Page<Flight> getFlights(
        Pageable pageable) {

    return repository.findAll(
            pageable
    );
}
```

Repository already supports it through:

```java
JpaRepository<Flight, Long>
```

Request example:

```text
?page=0&size=10&sort=price,asc
```

Memory:

```text
Pageable
→ page number
→ page size
→ sorting
```

---

# 32. CUSTOM PAGINATION

```java
Page<Flight> findByStatus(
        String status,
        Pageable pageable);
```

Controller:

```java
@GetMapping
public Page<Flight> flights(
        @RequestParam String status,
        Pageable pageable) {

    return repository
            .findByStatus(
                    status,
                    pageable
            );
}
```

---

# 33. REDIS

Dependency concept:

```text
Spring Data Redis
```

Basic service:

```java
@Service
public class FlightCacheService {

    private final RedisTemplate<String, Flight>
            redisTemplate;

    public FlightCacheService(
            RedisTemplate<String, Flight>
                    redisTemplate) {

        this.redisTemplate =
                redisTemplate;
    }
}
```

But the most important interview template is caching annotations.

---

# 34. @CACHEABLE

```java
@Cacheable(
        value = "flights",
        key = "#id"
)
public Flight getFlight(Long id) {

    return repository
            .findById(id)
            .orElseThrow();
}
```

Mental flow:

```text
request
 ↓
cache check
 ↓
found → return cache
 ↓
not found
 ↓
DB
 ↓
store in cache
 ↓
return
```

---

# 35. @CACHEPUT

```java
@CachePut(
        value = "flights",
        key = "#flight.id"
)
public Flight update(Flight flight) {

    return repository.save(flight);
}
```

---

# 36. @CACHEEVICT

```java
@CacheEvict(
        value = "flights",
        key = "#id"
)
public void delete(Long id) {

    repository.deleteById(id);
}
```

Remember:

```text
@Cacheable
→ read/cache

@CachePut
→ update cache

@CacheEvict
→ remove cache
```

---

# 37. ENABLE CACHE

```java
@EnableCaching
@SpringBootApplication
public class FlightApplication {

}
```

---

# 38. SPRING SECURITY BASIC

Configuration:

```java
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    SecurityFilterChain securityFilterChain(
            HttpSecurity http)
            throws Exception {

        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth

                .requestMatchers(
                        "/api/auth/**"
                ).permitAll()

                .anyRequest()
                .authenticated()
            );

        return http.build();
    }
}
```

Mental structure:

```text
SecurityFilterChain
 ↓
public endpoints
 ↓
authenticated endpoints
```

---

# 39. PASSWORD ENCODER

```java
@Bean
PasswordEncoder passwordEncoder() {

    return new BCryptPasswordEncoder();
}
```

Never store raw passwords.

---

# 40. JWT FLOW

Memorize the architecture, not every JWT library API.

```text
Login
 ↓
username/password
 ↓
Authentication
 ↓
generate JWT
 ↓
client stores token
 ↓
client sends:
Authorization: Bearer <token>
 ↓
JWT filter
 ↓
validate token
 ↓
SecurityContext
 ↓
Controller
```

---

# 41. JWT FILTER — MINIMUM TEMPLATE

```java
@Component
public class JwtAuthenticationFilter
        extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        String header =
                request.getHeader(
                        "Authorization"
                );

        if (header != null &&
                header.startsWith("Bearer ")) {

            String token =
                    header.substring(7);

            // validate token
            // extract username
            // create Authentication
            // set SecurityContext
        }

        filterChain.doFilter(
                request,
                response
        );
    }
}
```

This structure is what you should memorize.

---

# 42. JWT SECURITY CONTEXT

Conceptual code:

```java
UsernamePasswordAuthenticationToken authentication =
        new UsernamePasswordAuthenticationToken(
                username,
                null,
                authorities
        );

SecurityContextHolder
        .getContext()
        .setAuthentication(
                authentication
        );
```

This is a high-value block to know.

---

# 43. MICROSERVICE ARCHITECTURE

Minimum architecture:

```text
                    API Gateway
                         |
          +--------------+--------------+
          |              |              |
     Order Service   Payment Service  User Service
          |              |
          +-------+------+ 
                  |
              Database
```

Common components:

```text
API Gateway
Service Discovery
Config Server
Feign
Kafka
Database
Redis
Resilience
Security
Observability
```

---

# 44. SERVICE DISCOVERY

Concept:

```text
Service
 ↓
registers itself
 ↓
Discovery Server
 ↓
other service finds it
```

Example Eureka server:

```java
@EnableEurekaServer
@SpringBootApplication
public class DiscoveryApplication {

}
```

Client:

```java
@EnableDiscoveryClient
@SpringBootApplication
public class FlightApplication {

}
```

Modern Spring Cloud may not require explicit `@EnableDiscoveryClient` depending on setup.

The important concept:

```text
Service name
→ discovery
→ service instance
→ request
```

---

# 45. FEIGN + SERVICE DISCOVERY

```java
@FeignClient(
        name = "payment-service"
)
public interface PaymentClient {

    @GetMapping("/api/payments/{id}")
    PaymentResponse getPayment(
            @PathVariable Long id);
}
```

Mental flow:

```text
Flight Service
 ↓
Feign
 ↓
payment-service
 ↓
Service Discovery
 ↓
Payment instance
 ↓
HTTP
```

---

# 46. API GATEWAY

Concept:

```text
Client
 ↓
API Gateway
 ↓
route
 ↓
Microservice
```

Minimum route configuration concept:

```yaml
spring:
  cloud:
    gateway:
      routes:
        - id: flight-service
          uri: lb://flight-service
          predicates:
            - Path=/api/flights/**
```

Remember:

```text
Gateway
→ routing
→ authentication
→ rate limiting
→ filtering
→ centralized cross-cutting concerns
```

---

# 47. RESILIENCE

Three things must be automatic:

```text
Timeout
Retry
Circuit Breaker
```

---

# 48. TIMEOUT

Concept:

```text
Service A
 ↓
Service B
 ↓
B takes too long
 ↓
timeout
 ↓
A stops waiting
```

Why:

```text
prevents requests from hanging indefinitely
```

Exact property names can be looked up.

---

# 49. RETRY

Concept:

```text
Request
 ↓
failure
 ↓
retry
 ↓
failure
 ↓
retry
 ↓
success
```

Use carefully.

Do NOT blindly retry:

```text
non-idempotent operations
```

Example:

```text
payment creation
```

could accidentally create duplicate effects if poorly designed.

---

# 50. CIRCUIT BREAKER

Mental model:

```text
CLOSED
 ↓
normal requests

failures increase
 ↓
OPEN
 ↓
reject/fallback quickly

after wait
 ↓
HALF_OPEN
 ↓
test request

success
 ↓
CLOSED

failure
 ↓
OPEN
```

---

# 51. RESILIENCE4J TEMPLATE

```java
@CircuitBreaker(
        name = "paymentService",
        fallbackMethod = "fallback"
)
@Retry(
        name = "paymentService"
)
public PaymentResponse getPayment(
        Long id) {

    return paymentClient
            .getPayment(id);
}
```

Fallback:

```java
public PaymentResponse fallback(
        Long id,
        Throwable ex) {

    return new PaymentResponse(
            "PAYMENT_UNAVAILABLE"
    );
}
```

Memory:

```text
@TimeLimiter
@Retry
@CircuitBreaker
```

Exact configuration → refer when needed.

---

# 52. KAFKA — PRODUCER

Dependency:

```text
spring-kafka
```

Producer:

```java
@Service
public class FlightEventProducer {

    private final KafkaTemplate<String, FlightEvent>
            kafkaTemplate;

    public FlightEventProducer(
            KafkaTemplate<String, FlightEvent>
                    kafkaTemplate) {

        this.kafkaTemplate =
                kafkaTemplate;
    }

    public void publish(
            FlightEvent event) {

        kafkaTemplate.send(
                "flight-events",
                event
        );
    }
}
```

Memorize:

```text
KafkaTemplate
send()
topic
event
```

---

# 53. KAFKA CONSUMER

```java
@Component
public class FlightEventConsumer {

    @KafkaListener(
            topics = "flight-events",
            groupId = "flight-service"
    )
    public void consume(
            FlightEvent event) {

        System.out.println(
                event
        );
    }
}
```

Memorize:

```text
@KafkaListener
topics
groupId
```

---

# 54. KAFKA FLOW

```text
Producer
 ↓
Kafka Topic
 ↓
Partition
 ↓
Consumer Group
 ↓
Consumer
```

---

# 55. KAFKA CONSUMER GROUP

```text
Same group
→ each partition consumed by one consumer within that group

Different groups
→ each group receives its own copy of the topic records
```

---

# 56. KAFKA PARTITION

Remember:

```text
Topic
 ↓
Partitions
 ↓
ordered records within each partition
```

Parallelism:

```text
more partitions
→ potentially more consumer parallelism
```

---

# 57. KAFKA OFFSET

```text
record
 ↓
offset
```

Consumer tracks position using offsets.

Interview memory:

```text
offset
→ consumer's position in partition
```

---

# 58. KAFKA RETRY / DLT

Basic architecture:

```text
Consumer
 ↓
processing failure
 ↓
retry
 ↓
still fails
 ↓
Dead Letter Topic
```

Spring Kafka commonly uses error handlers / retry mechanisms / DLT support.

You need to know the architecture; exact configuration can be referenced.

---

# 59. DATABASE TRANSACTION + KAFKA

Important production concept:

```text
DB update
+
Kafka event
```

Don't casually assume both are automatically one atomic transaction.

Know the concept:

```text
Outbox Pattern
```

Basic flow:

```text
Business transaction
 ↓
DB update
+
outbox event
 ↓
committed together
 ↓
publisher reads outbox
 ↓
Kafka
```

Know the name and reason; detailed implementation can be referenced.

---

# 60. SPRING MVC FLOW

```text
HTTP Request
 ↓
DispatcherServlet
 ↓
Controller
 ↓
Service
 ↓
Repository
 ↓
Database
 ↓
Response
```

This should be instant.

---

# 61. DISPATCHER SERVLET

Interview answer:

```text
DispatcherServlet
→ front controller of Spring MVC
→ receives HTTP requests
→ finds appropriate controller
→ coordinates request processing
```

---

# 62. FILTER vs INTERCEPTOR vs AOP

Very important.

```text
HTTP request
 ↓
Filter
 ↓
DispatcherServlet
 ↓
Interceptor
 ↓
Controller
 ↓
Service
 ↓
AOP proxy/aspect
```

High-level distinction:

```text
Filter
→ servlet/request level

Interceptor
→ Spring MVC level

AOP
→ method-level cross-cutting concerns
```

---

# 63. INTERCEPTOR

```java
@Component
public class LoggingInterceptor
        implements HandlerInterceptor {

    @Override
    public boolean preHandle(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler) {

        System.out.println(
                "Before controller"
        );

        return true;
    }
}
```

Know:

```text
preHandle()
postHandle()
afterCompletion()
```

---

# 64. REST STATUS CODES

Memorize the common ones:

```text
200 → OK
201 → Created
204 → No Content

400 → Bad Request
401 → Unauthorized
403 → Forbidden
404 → Not Found
409 → Conflict

500 → Internal Server Error
502 → Bad Gateway
503 → Service Unavailable
504 → Gateway Timeout
```

---

# 65. HTTP METHODS

```text
GET
→ retrieve

POST
→ create

PUT
→ replace/update

PATCH
→ partial update

DELETE
→ delete
```

---

# 66. IDEMPOTENCY

High-value interview concept.

```text
GET
→ generally idempotent

PUT
→ generally idempotent

DELETE
→ generally idempotent

POST
→ generally NOT idempotent
```

Don't blindly memorize this as an absolute rule for every implementation; it is the usual HTTP semantic expectation.

---

# 67. CORS

Basic:

```java
@CrossOrigin
@RestController
public class FlightController {

}
```

Or configure globally.

Remember:

```text
CORS
→ browser cross-origin access control
```

---

# 68. ACTUATOR

Dependency:

```text
spring-boot-starter-actuator
```

Purpose:

```text
health
metrics
monitoring
```

Common endpoints:

```text
/actuator/health
/actuator/metrics
```

---

# 69. SPRING BOOT HEALTH CHECK

Common concept:

```text
/actuator/health
```

Used by:

```text
load balancer
Kubernetes
monitoring
deployment systems
```

---

# 70. PROFILES

```yaml
spring:
  profiles:
    active: dev
```

Common environments:

```text
application-dev.yml
application-test.yml
application-prod.yml
```

Use:

```java
@Profile("dev")
```

---

# 71. SPRING COMPONENT ANNOTATIONS

Know exactly what these mean:

```text
@Component
@Service
@Repository
@Controller
@RestController
@Configuration
@Bean
```

Memory:

```text
@Component
→ generic Spring bean

@Service
→ service layer

@Repository
→ persistence layer

@Controller
→ MVC controller

@RestController
→ REST controller

@Configuration
→ configuration class

@Bean
→ explicitly creates/registers bean
```

---

# 72. @BEAN

```java
@Configuration
public class AppConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {

        return new BCryptPasswordEncoder();
    }
}
```

Mental model:

```text
@Bean
→ return value becomes Spring-managed bean
```

---

# 73. @PRIMARY

When multiple beans of same type exist:

```java
@Primary
@Bean
public PaymentService paymentService() {

    return new PaymentService();
}
```

---

# 74. @QUALIFIER

Select a specific bean:

```java
public PaymentController(
        @Qualifier("cardPayment")
        PaymentService service) {

    this.service = service;
}
```

Memory:

```text
@Primary
→ default choice

@Qualifier
→ specific choice
```

---

# 75. SPRING BEAN SCOPE

Know the names:

```text
singleton
prototype
request
session
application
websocket
```

Most common:

```text
singleton
→ one bean instance per Spring container
```

---

# 76. SPRING LIFECYCLE

Basic:

```text
Bean creation
 ↓
dependency injection
 ↓
@PostConstruct
 ↓
bean ready
 ↓
@PreDestroy
 ↓
destroy
```

Template:

```java
@PostConstruct
public void init() {

}

@PreDestroy
public void destroy() {

}
```

---

# 77. SPRING DATA TRANSACTIONAL FLOW

```text
Controller
 ↓
Service
 ↓
@Transactional
 ↓
Repository
 ↓
JPA/Hibernate
 ↓
Database
```

---

# 78. HIBERNATE DIRTY CHECKING

Within a persistence context:

```java
@Transactional
public void update(Long id) {

    Flight flight =
            repository.findById(id)
                    .orElseThrow();

    flight.setPrice(6000);

    // no explicit save required
}
```

Hibernate detects the changed managed entity and can issue an UPDATE at flush/commit.

Remember the concept:

```text
managed entity
+
field changed
+
transaction
→ dirty checking
```

---

# 79. ENTITY STATES

```text
Transient
 ↓
Persisted / Managed
 ↓
Detached
 ↓
Removed
```

Interview-level recognition is enough.

---

# 80. N+1 PROBLEM

Mental model:

```text
1 query
→ fetch parent list

then
N additional queries
→ fetch children
```

Total:

```text
1 + N queries
```

Know common solutions:

```text
JOIN FETCH
EntityGraph
batch fetching
proper query design
```

---

# 81. LAZYINITIALIZATIONEXCEPTION

Typical cause:

```text
lazy relationship
+
persistence context already closed
+
attempt to access lazy data
```

Don't solve everything with:

```text
EAGER
```

Instead understand transaction boundaries and fetching strategy.

---

# 82. SPRING SECURITY REQUEST FLOW

```text
Request
 ↓
Security Filter Chain
 ↓
Authentication
 ↓
Authorization
 ↓
Controller
```

JWT:

```text
Request
 ↓
JWT Filter
 ↓
validate token
 ↓
SecurityContext
 ↓
Authorization
 ↓
Controller
```

---

# 83. AUTHENTICATION vs AUTHORIZATION

```text
Authentication
→ WHO are you?

Authorization
→ WHAT are you allowed to do?
```

---

# 84. ROLE vs AUTHORITY

```text
ROLE_USER
ROLE_ADMIN
```

Example:

```java
@PreAuthorize(
        "hasRole('ADMIN')"
)
public void deleteFlight() {

}
```

Enable method security:

```java
@EnableMethodSecurity
```

---

# 85. MICROSERVICE COMMUNICATION

Two main categories:

```text
Synchronous
→ REST
→ Feign

Asynchronous
→ Kafka
→ messaging
```

Memory:

```text
Need immediate response
→ synchronous

Event-driven / decoupled
→ asynchronous
```

---

# 86. API GATEWAY RESPONSIBILITIES

Remember only the common ones:

```text
routing
authentication/security integration
rate limiting
request filtering
load balancing integration
centralized cross-cutting concerns
```

Don't treat Gateway as a replacement for business logic.

---

# 87. SERVICE DISCOVERY

Problem:

```text
Service A
needs Service B

Where is B running?
```

Discovery solves:

```text
service name
 ↓
available instances
 ↓
select instance
```

---

# 88. LOAD BALANCING

```text
Service A
 ↓
Load Balancer
 ├── B instance 1
 ├── B instance 2
 └── B instance 3
```

Can distribute traffic across instances.

---

# 89. CONFIG SERVER

Concept:

```text
Central configuration
        ↓
Microservices
```

Instead of independently maintaining every environment's configuration.

Know the concept; exact setup can be referenced.

---

# 90. DISTRIBUTED TRANSACTION

Don't memorize complicated implementations.

Know:

```text
Microservices
→ usually each service owns its database

Cross-service transaction
→ avoid traditional distributed DB transaction when possible

Common pattern
→ Saga
```

Saga:

```text
Order
 ↓
Payment
 ↓
Inventory
```

If later operation fails:

```text
compensating action
```

---

# 91. OBSERVABILITY

Know these three:

```text
Logs
Metrics
Traces
```

Examples:

```text
Logs
→ Splunk / ELK

Metrics
→ Prometheus / Grafana

Tracing
→ OpenTelemetry / Jaeger / Zipkin
```

Mental distinction:

```text
Logs
→ what happened?

Metrics
→ how much/how often?

Traces
→ where did the request travel?
```

---

# 92. CORRELATION ID

Typical request:

```text
X-Correlation-ID: abc-123
```

Purpose:

```text
Request
 ↓
Gateway
 ↓
Service A
 ↓
Service B
 ↓
Kafka
```

Use the same identifier to correlate logs across services.

---

# 93. PRODUCTION FAILURE — MINIMUM DEBUG FLOW

If interviewer says:

> API is slow. What will you check?

Immediately think:

```text
API
 ↓
Logs
 ↓
Latency
 ↓
CPU / Memory
 ↓
Thread pool
 ↓
Connection pool
 ↓
Database
 ↓
Queries / indexes
 ↓
External services
 ↓
Kafka
 ↓
Redis/cache
```

For database:

```text
slow query
→ execution plan
→ indexes
→ locks
→ connection pool
```

---

# 94. CONNECTION POOL

Spring Boot commonly uses HikariCP.

Mental model:

```text
Application
 ↓
HikariCP
 ↓
DB connections
 ↓
Database
```

Important symptoms:

```text
connection pool exhausted
→ requests wait
→ API latency increases
```

Know these concepts:

```text
maximum pool size
connection timeout
idle connections
connection leak
```

Exact configuration → refer when needed.

---

# 95. MICROSERVICE FAILURE FLOW

```text
Service A
 ↓
Service B unavailable
 ↓
timeout
 ↓
retry
 ↓
circuit breaker
 ↓
fallback
```

But don't blindly use all three for every request.

---

# 96. RETRY + TIMEOUT + CIRCUIT BREAKER

Remember the purpose:

```text
Timeout
→ stop waiting forever

Retry
→ recover from transient failure

Circuit Breaker
→ stop repeatedly calling unhealthy service
```

This three-line answer is enough for many interviews.

---

# 97. CACHE-ASIDE PATTERN

```text
Request
 ↓
Redis?
 ├── YES → return
 │
 └── NO
      ↓
     DB
      ↓
   Redis
      ↓
   return
```

This is the basic caching pattern to remember.

---

# 98. KAFKA vs REST

```text
REST
→ synchronous
→ immediate response
→ request/response

Kafka
→ asynchronous/event-driven
→ decoupled
→ consumers process events
```

---

# 99. REST vs KAFKA — EXAMPLE

Order creation:

```text
REST:
Client → Order Service
```

Event:

```text
Order Service
 ↓
Kafka
 ↓
Payment Service
 ↓
Notification Service
```

---

# 100. FINAL SPRING BOOT MEMORY MAP

```text
SPRING BOOT
│
├── APPLICATION
│   └── @SpringBootApplication
│
├── DI
│   ├── @Component
│   ├── @Service
│   ├── @Repository
│   ├── @Bean
│   └── constructor injection
│
├── REST
│   ├── @RestController
│   ├── @RequestMapping
│   ├── @GetMapping
│   ├── @PostMapping
│   ├── @PutMapping
│   ├── @DeleteMapping
│   ├── @PathVariable
│   ├── @RequestParam
│   └── @RequestBody
│
├── MVC
│   ├── DispatcherServlet
│   ├── Filter
│   └── Interceptor
│
├── DATA
│   ├── @Entity
│   ├── @Id
│   ├── @GeneratedValue
│   ├── JpaRepository
│   ├── @Query
│   ├── Pageable
│   └── @Transactional
│
├── HIBERNATE
│   ├── Persistence Context
│   ├── Dirty Checking
│   ├── Lazy/Eager
│   ├── Relationships
│   └── N+1
│
├── VALIDATION
│   ├── @Valid
│   ├── @NotNull
│   ├── @NotBlank
│   ├── @Positive
│   └── @Size
│
├── EXCEPTION
│   ├── @RestControllerAdvice
│   └── @ExceptionHandler
│
├── AOP
│   ├── @Aspect
│   ├── @Before
│   ├── @After
│   ├── @Around
│   └── @Pointcut
│
├── CACHE
│   ├── Redis
│   ├── @EnableCaching
│   ├── @Cacheable
│   ├── @CachePut
│   └── @CacheEvict
│
├── SECURITY
│   ├── SecurityFilterChain
│   ├── PasswordEncoder
│   ├── Authentication
│   ├── Authorization
│   ├── JWT
│   └── SecurityContext
│
├── MICROSERVICES
│   ├── Feign
│   ├── API Gateway
│   ├── Service Discovery
│   ├── Config Server
│   └── Load Balancing
│
├── RESILIENCE
│   ├── Timeout
│   ├── Retry
│   ├── Circuit Breaker
│   └── Fallback
│
├── KAFKA
│   ├── Producer
│   ├── Consumer
│   ├── Topic
│   ├── Partition
│   ├── Offset
│   ├── Consumer Group
│   └── DLT
│
└── OBSERVABILITY
    ├── Logging
    ├── Metrics
    ├── Tracing
    ├── Actuator
    └── Correlation ID
```

# THE FINAL "MUST WRITE LIVE" LIST

You do **not** need to memorize 100 pages of Spring.

These are the blocks I want your fingers to know:

```text
01. @SpringBootApplication

02. @RestController
    + CRUD endpoints

03. Constructor Dependency Injection

04. @Service

05. @Repository
    + JpaRepository

06. @Entity
    + @Id
    + @GeneratedValue

07. DTO
    + @Valid

08. @RestControllerAdvice
    + @ExceptionHandler

09. @Transactional

10. @Aspect
    + @Around

11. Logging with SLF4J

12. Pageable

13. @Cacheable
    + @CachePut
    + @CacheEvict

14. Feign Client

15. SecurityFilterChain

16. PasswordEncoder

17. JWT Filter structure

18. Authentication
    + SecurityContext

19. Kafka Producer
    + KafkaTemplate

20. Kafka Consumer
    + @KafkaListener

21. CircuitBreaker
    + Retry
    + fallback

22. API Gateway route

23. Service Discovery concept

24. Filter vs Interceptor vs AOP

25. REST vs Kafka

26. Lazy vs Eager

27. Dirty Checking

28. N+1

29. Cache-Aside

30. Saga / Outbox recognition

31. Actuator

32. Correlation ID

33. Production troubleshooting flow
```

# WHAT YOU SHOULD NOT MEMORIZE

Keep these in your documentation/bookmarks:

```text
exact Kafka producer properties
exact Kafka consumer properties
exact Redis serialization configuration
exact JWT library APIs
exact OAuth2 configuration
exact Spring Cloud Gateway filters
exact Eureka configuration
exact Resilience4j YAML
exact Hibernate tuning properties
exact HikariCP tuning numbers
exact Docker commands
exact Kubernetes YAML
exact AWS configuration
rare annotations
rare Spring APIs
rare Hibernate APIs
```

Your brain should remember:

```text
"Kafka producer = KafkaTemplate.send()"

"Kafka consumer = @KafkaListener"

"Feign = @FeignClient"

"Database = JpaRepository"

"Transaction = @Transactional"

"Cache read = @Cacheable"

"Cache update = @CachePut"

"Cache delete = @CacheEvict"

"Global exception = @RestControllerAdvice"

"Exception mapping = @ExceptionHandler"

"JWT = filter → validate → SecurityContext"

"Circuit breaker = @CircuitBreaker + fallback"

"Pagination = Pageable"

"Validation = @Valid + constraints"

"REST = Controller → Service → Repository"

"Microservice call = Feign → Discovery → HTTP"

"Async event = Kafka"

"Gateway = Client → Gateway → Service"

"Observability = Logs + Metrics + Traces"
```

# THE ONE THING TO PRACTICE

For every topic, practice this exact pattern:

```text
QUESTION
   ↓
IDENTIFY COMPONENT
   ↓
GO TO CORRECT LAYER
   ↓
WRITE MINIMUM TEMPLATE
   ↓
ADD THE INTERVIEWER'S CHANGE
```

Example:

```text
Interviewer:
"Create a REST API."

Your brain:
Controller

↓

"Add database."

Your brain:
Repository + Entity

↓

"Add business logic."

Your brain:
Service

↓

"Add validation."

Your brain:
DTO + @Valid

↓

"Handle exception."

Your brain:
@RestControllerAdvice

↓

"Make it transactional."

Your brain:
@Transactional

↓

"Cache it."

Your brain:
@Cacheable

↓

"Call payment service."

Your brain:
@FeignClient

↓

"Payment service is unreliable."

Your brain:
Timeout + Retry + CircuitBreaker

↓

"Publish event."

Your brain:
KafkaTemplate

↓

"Secure the API."

Your brain:
SecurityFilterChain + JWT
```

**That is the skill you actually want.**

Not memorizing Spring's documentation.

You should be able to start with an empty file and progressively build the architecture as the interviewer adds requirements.

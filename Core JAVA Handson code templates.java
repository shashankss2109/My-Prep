# JAVA CORE INTERVIEW MASTER SHEET

## "KNOW THE RULE → LOCATE IT → WRITE THE TEMPLATE"

---

# 1. JAVA TYPE HIERARCHY

```text
Java
│
├── Primitive Types
│
│   ├── byte
│   ├── short
│   ├── int
│   ├── long
│   ├── float
│   ├── double
│   ├── char
│   └── boolean
│
└── Reference Types
    │
    ├── Class
    ├── Interface
    ├── Array
    ├── Enum
    ├── Record
    └── String
```

---

# 2. ALL 8 PRIMITIVE TYPES

```text
byte
short
int
long

float
double

char
boolean
```

Common declarations:

```java
byte b = 10;
short s = 100;
int i = 1000;
long l = 10000L;

float f = 10.5f;
double d = 10.5;

char c = 'A';
boolean active = true;
```

---

# 3. WRAPPER CLASSES

```text
byte    → Byte
short   → Short
int     → Integer
long    → Long
float   → Float
double  → Double
char    → Character
boolean → Boolean
```

---

# 4. AUTOBOXING / UNBOXING

Autoboxing:

```java
int x = 10;

Integer y = x;
```

Unboxing:

```java
Integer x = 10;

int y = x;
```

---

# 5. TYPE CASTING

## Widening

Automatic:

```java
int x = 10;

long y = x;
```

```text
smaller → larger
automatic
```

## Narrowing

Manual:

```java
double price = 5000.50;

int value = (int) price;
```

```text
larger → smaller
explicit cast
possible data loss
```

---

# 6. VARIABLES

```text
Variable
│
├── Instance variable
├── Static variable
├── Local variable
└── Parameter
```

---

# 7. INSTANCE VARIABLE

Inside class, outside methods.

```java
class Employee {

    private int id;
    private String name;
    private double salary;
}
```

Initialization doesn't matter:

```java
private int id;
```

AND

```java
private int id = 101;
```

are both instance variables.

### Main rule

```text
LOCATION determines variable type.

Outside method → instance/static
Inside method → local
```

---

# 8. STATIC VARIABLE

```java
class Employee {

    static String company = "ABC";
}
```

One shared class-level variable.

Access:

```java
Employee.company
```

---

# 9. LOCAL VARIABLE

Inside method/block/constructor.

```java
void calculate() {

    int amount = 5000;

    if (amount > 0) {

        int tax = 500;
    }
}
```

`amount` and `tax` are local variables.

---

# 10. PARAMETER

```java
void printEmployee(
        int id,
        String name) {

}
```

`id` and `name` are parameters.

---

# 11. VARIABLE RULES

| Feature         | Instance | Static | Local |
| --------------- | -------- | ------ | ----- |
| Inside class    | YES      | YES    | NO    |
| Outside method  | YES      | YES    | NO    |
| Inside method   | NO       | NO     | YES   |
| Access modifier | YES      | YES    | NO    |
| `final`         | YES      | YES    | YES   |
| `static`        | NO*      | YES    | NO    |
| Default value   | YES      | YES    | NO    |

`*` An instance variable and a static variable are different concepts; adding `static` makes it a class variable.

---

# 12. CLASS

A class can contain:

```text
variables
constructors
methods
initialization blocks
nested classes
nested interfaces
nested enums
```

Template:

```java
class Employee {

    private int id;

    static String company;

    {
        // instance initialization block
    }

    static {
        // static initialization block
    }

    Employee() {
    }

    void work() {
    }

    static void companyDetails() {
    }
}
```

---

# 13. OBJECT

```java
Employee employee =
        new Employee();
```

Breakdown:

```text
Employee
→ reference type

employee
→ reference variable

new Employee()
→ object creation
```

---

# 14. CONSTRUCTOR

Rules:

```text
same name as class
no return type
called during object creation
can be overloaded
not inherited
not overridden
```

Template:

```java
class Employee {

    Employee() {
    }

    Employee(int id) {
    }

    Employee(int id, String name) {
    }
}
```

---

# 15. DEFAULT CONSTRUCTOR

If you write **no constructor**, Java may provide a compiler-generated no-argument constructor.

```java
class Employee {

}
```

You can then do:

```java
Employee e =
        new Employee();
```

Important:

If you define your own constructor, Java does **not** automatically add the no-argument constructor.

---

# 16. METHOD

Basic:

```java
void work() {

    System.out.println("Working");
}
```

With parameters:

```java
void work(int id) {

}
```

Returning value:

```java
int calculate(int a, int b) {

    return a + b;
}
```

---

# 17. METHOD TYPES

Know these:

```text
instance method
static method
abstract method
final method
synchronized method
overloaded method
overridden method
default interface method
static interface method
private interface method
```

---

# 18. STATIC METHOD

```java
class Employee {

    static void printCompany() {

        System.out.println("ABC");
    }
}
```

Call:

```java
Employee.printCompany();
```

Static methods belong to the class.

---

# 19. STATIC METHOD LIMITATION

A static method cannot directly access an instance variable.

```java
class Employee {

    int id;

    static void print() {

        // System.out.println(id); // ERROR
    }
}
```

Correct:

```java
static void print() {

    Employee e =
            new Employee();

    System.out.println(e.id);
}
```

---

# 20. METHOD OVERLOADING

Same method name + different parameter list.

```java
void print(int id) {
}

void print(String name) {
}

void print(int id, String name) {
}
```

Can differ by:

```text
number of parameters
type of parameters
order of parameter types
```

Cannot overload only by return type:

```java
int add(int a, int b) {
    return 0;
}

// ERROR
double add(int a, int b) {
    return 0;
}
```

---

# 21. METHOD OVERRIDING

Parent:

```java
class Employee {

    void work() {

        System.out.println("Employee");
    }
}
```

Child:

```java
class Manager extends Employee {

    @Override
    void work() {

        System.out.println("Manager");
    }
}
```

---

# 22. OVERLOADING vs OVERRIDING

```text
OVERLOADING
→ same class usually
→ same method name
→ different parameters
→ compile-time polymorphism

OVERRIDING
→ parent + child
→ same signature
→ different implementation
→ runtime polymorphism
```

---

# 23. INHERITANCE

```java
class Employee {

    void work() {
    }
}

class Manager extends Employee {

}
```

Java supports:

```text
one class extends one class
```

Not:

```java
class Manager
        extends Employee, Person {
}
```

---

# 24. MULTIPLE INTERFACES

Allowed:

```java
class Employee
        implements A, B, C {

}
```

---

# 25. ABSTRACT CLASS

Can contain:

```text
instance variables
static variables
final variables
constructors
instance methods
static methods
final methods
abstract methods
```

Template:

```java
abstract class Employee {

    private int id;

    Employee(int id) {

        this.id = id;
    }

    abstract void work();

    void print() {

        System.out.println(id);
    }

    static void company() {

        System.out.println("ABC");
    }
}
```

---

# 26. ABSTRACT CLASS OBJECT

Cannot directly create:

```java
new Employee(); // ERROR
```

But constructor can exist and runs through subclass construction.

---

# 27. INTERFACE

Can contain:

```text
abstract methods
default methods
static methods
private methods
public static final constants
```

Template:

```java
interface PaymentService {

    int MAX_AMOUNT = 100000;

    void pay();

    default void message() {

        System.out.println("Payment");
    }

    static void validate() {

        System.out.println("Validate");
    }

    private void helper() {

        System.out.println("Helper");
    }
}
```

---

# 28. INTERFACE VARIABLES

This:

```java
interface Payment {

    int MAX_AMOUNT = 100000;
}
```

is automatically:

```java
public static final int MAX_AMOUNT = 100000;
```

Therefore:

```java
Payment.MAX_AMOUNT
```

You cannot reassign it.

---

# 29. INTERFACE ABSTRACT METHOD

```java
interface Payment {

    void pay();
}
```

Implementation:

```java
class CardPayment
        implements Payment {

    @Override
    public void pay() {

        System.out.println("Paid");
    }
}
```

---

# 30. INTERFACE DEFAULT METHOD

```java
interface Payment {

    default void printReceipt() {

        System.out.println("Receipt");
    }
}
```

Can be overridden:

```java
class CardPayment
        implements Payment {

    @Override
    public void printReceipt() {

        System.out.println(
                "Card Receipt"
        );
    }
}
```

---

# 31. INTERFACE STATIC METHOD

```java
interface Payment {

    static void validate() {

        System.out.println(
                "Validating"
        );
    }
}
```

Call:

```java
Payment.validate();
```

Static interface methods are not inherited as instance methods by implementing classes.

---

# 32. INTERFACE PRIVATE METHOD

Java 9+:

```java
interface Payment {

    default void pay() {

        validate();
    }

    private void validate() {

        System.out.println(
                "Validation"
        );
    }
}
```

Used as helper inside the interface.

---

# 33. FUNCTIONAL INTERFACE

Exactly **one abstract method**.

```java
@FunctionalInterface
interface EmployeeValidator {

    boolean validate(Employee employee);
}
```

Can also contain:

```text
ANY number of default methods
ANY number of static methods
ANY number of private methods
```

Lambda:

```java
EmployeeValidator validator =
        employee ->
                employee.getSalary() > 10000;
```

---

# 34. FUNCTIONAL INTERFACE INTERVIEW ANSWER

Question:

> How many abstract methods?

Answer:

**Exactly one.**

Question:

> How many static methods?

Answer:

**Any number.**

Question:

> How many default methods?

Answer:

**Any number.**

Question:

> Can it have private methods?

Answer:

**Yes, Java 9+.**

---

# 35. STANDARD FUNCTIONAL INTERFACES

## Predicate

Input → boolean.

```java
Predicate<Employee> predicate =
        e -> e.getSalary() > 10000;
```

## Function

Input → output.

```java
Function<Employee, String> function =
        e -> e.getName();
```

## Consumer

Input → no return.

```java
Consumer<Employee> consumer =
        e -> System.out.println(e);
```

## Supplier

No input → output.

```java
Supplier<Employee> supplier =
        () -> new Employee();
```

Memory:

```text
Predicate → test() → boolean
Function  → apply() → output
Consumer  → accept() → nothing
Supplier  → get() → value
```

---

# 36. ENCAPSULATION

Private data + controlled access.

```java
class Employee {

    private int id;

    public int getId() {

        return id;
    }

    public void setId(int id) {

        this.id = id;
    }
}
```

---

# 37. POLYMORPHISM

## Compile-time

Overloading.

```java
add(int, int)
add(double, double)
```

## Runtime

Overriding.

```java
Employee e =
        new Manager();

e.work();
```

---

# 38. UPCASTING

```java
Manager manager =
        new Manager();

Employee employee =
        manager;
```

Automatic.

---

# 39. DOWNCASTING

```java
Employee employee =
        new Manager();

Manager manager =
        (Manager) employee;
```

Safer:

```java
if (employee instanceof Manager) {

    Manager manager =
            (Manager) employee;
}
```

---

# 40. `this`

Current object.

```java
class Employee {

    private int id;

    Employee(int id) {

        this.id = id;
    }
}
```

Can also call another constructor:

```java
Employee() {

    this(101);
}
```

---

# 41. `super`

Parent class.

Parent constructor:

```java
super(name);
```

Parent method:

```java
super.work();
```

Parent field:

```java
super.name;
```

---

# 42. ACCESS MODIFIERS

```text
public
protected
default/package-private
private
```

Access:

```text
public
→ everywhere

protected
→ same package + subclasses

default
→ same package

private
→ same class
```

---

# 43. `final`

Can apply to:

```text
variable
method
class
parameter
```

Final variable:

```java
final int id = 101;
```

Final method:

```java
final void work() {
}
```

Final class:

```java
final class Employee {
}
```

Final parameter:

```java
void calculate(final int amount) {
}
```

---

# 44. `abstract`

Can apply to:

```text
class
method
```

Cannot:

```java
abstract final class Employee {
}
```

Cannot:

```java
abstract final void work();
```

Because:

```text
abstract → must implement/override
final → cannot override
```

---

# 45. STATIC

Can commonly apply to:

```text
variable
method
block
member/nested class
member/nested interface
```

Not:

```text
constructor
local variable
top-level class
```

---

# 46. INITIALIZATION BLOCKS

## Instance initialization block

```java
class Employee {

    {
        System.out.println(
                "Instance block"
        );
    }
}
```

Runs during object creation.

## Static initialization block

```java
class Employee {

    static {

        System.out.println(
                "Static block"
        );
    }
}
```

Runs when class is initialized.

---

# 47. INITIALIZATION ORDER

Common interview scenario:

```java
class Employee {

    static {
        System.out.println("Static block");
    }

    {
        System.out.println("Instance block");
    }

    Employee() {

        System.out.println("Constructor");
    }
}
```

Creating object:

```java
new Employee();
```

Typical order:

```text
static initialization
→ instance initialization
→ constructor
```

Static initialization happens once per class initialization; instance initialization happens for each object construction.

---

# 48. IMMUTABLE CLASS

```java
public final class Employee {

    private final int id;
    private final String name;
    private final double salary;

    public Employee(
            int id,
            String name,
            double salary) {

        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public int getId() {

        return id;
    }

    public String getName() {

        return name;
    }

    public double getSalary() {

        return salary;
    }
}
```

Rules:

```text
final class
private final fields
constructor initialization
no setters
defensive copies for mutable fields
```

---

# 49. SINGLETON

Thread-safe double-checked locking:

```java
public class Singleton {

    private static volatile Singleton instance;

    private Singleton() {
    }

    public static Singleton getInstance() {

        if (instance == null) {

            synchronized (Singleton.class) {

                if (instance == null) {

                    instance =
                            new Singleton();
                }
            }
        }

        return instance;
    }
}
```

---

# 50. ENUM

```java
enum FlightStatus {

    BOOKED,
    CANCELLED,
    COMPLETED
}
```

Use:

```java
FlightStatus status =
        FlightStatus.BOOKED;
```

Enum can have:

```text
fields
constructor
methods
static methods
```

---

# 51. RECORD

Modern Java data carrier:

```java
record Employee(
        int id,
        String name,
        double salary) {
}
```

Automatically provides accessor methods:

```java
employee.id();
employee.name();
employee.salary();
```

Also provides appropriate:

```text
equals()
hashCode()
toString()
```

Records are final and are designed for immutable-style data carriers.

---

# 52. OBJECT CLASS

Every normal Java class ultimately inherits from `Object`.

Important methods:

```text
equals()
hashCode()
toString()
getClass()
wait()
notify()
notifyAll()
clone()
```

Interview priority:

```text
equals()
hashCode()
toString()
getClass()
wait()
notify()
notifyAll()
```

---

# 53. EQUALS

```java
@Override
public boolean equals(Object obj) {

    if (this == obj) {

        return true;
    }

    if (obj == null ||
            getClass() != obj.getClass()) {

        return false;
    }

    Employee other =
            (Employee) obj;

    return id == other.id &&
            Objects.equals(
                    name,
                    other.name
            );
}
```

---

# 54. HASHCODE

```java
@Override
public int hashCode() {

    return Objects.hash(
            id,
            name
    );
}
```

Rule:

```text
if a.equals(b) == true
        ↓
a.hashCode() == b.hashCode()
```

Used heavily by:

```text
HashMap
HashSet
HashTable-style hash collections
```

---

# 55. TOSTRING

```java
@Override
public String toString() {

    return "Employee{" +
            "id=" + id +
            ", name='" + name + '\'' +
            '}';
}
```

---

# 56. GETCLASS

```java
Employee employee =
        new Employee();

System.out.println(
        employee.getClass()
);
```

Returns runtime class information.

---

# 57. `==` VS `equals()`

Primitive:

```java
int a = 10;
int b = 10;

a == b;
```

Compares values.

Reference:

```java
Employee e1 =
        new Employee();

Employee e2 =
        new Employee();

e1 == e2;
```

Checks whether references point to the same object.

`equals()`:

```java
e1.equals(e2);
```

Checks logical equality according to the class's implementation.

---

# 58. STRING

```java
String name = "Shashank";
```

String is immutable.

Common methods:

```java
name.length();
name.toUpperCase();
name.toLowerCase();
name.substring(0, 3);
name.contains("sha");
name.equals("Shashank");
name.isEmpty();
name.isBlank();
```

---

# 59. STRING BUILDER

Mutable and commonly used for building strings.

```java
StringBuilder builder =
        new StringBuilder();

builder.append("Shashank");
builder.append(" Singh");

String result =
        builder.toString();
```

Reverse:

```java
builder.reverse();
```

---

# 60. STRINGBUFFER

```java
StringBuffer buffer =
        new StringBuffer();

buffer.append("Shashank");
```

High-level interview distinction:

```text
String
→ immutable

StringBuilder
→ mutable
→ generally preferred for single-threaded string building

StringBuffer
→ mutable
→ synchronized
→ older thread-safe option
```

---

# 61. STRING POOL

```java
String a = "Java";
String b = "Java";
```

Typically:

```java
a == b
```

is true because identical string literals can refer to the same pooled String object.

But:

```java
String c =
        new String("Java");
```

creates a distinct String object.

Therefore:

```java
a == c
```

is false.

Use:

```java
a.equals(c)
```

for content comparison.

---

# 62. ARRAYS

```java
int[] numbers =
        {1, 2, 3, 4, 5};
```

Access:

```java
numbers[0];
```

Length:

```java
numbers.length;
```

Array has fixed size after creation.

---

# 63. ARRAY VS ARRAYLIST

```text
Array
→ fixed size
→ primitive values possible
→ .length

ArrayList
→ dynamic size
→ stores objects/wrappers
→ .size()
```

Example:

```java
int[] numbers =
        new int[5];

List<Integer> numbers =
        new ArrayList<>();
```

---

# 64. COLLECTION HIERARCHY

```text
Collection
│
├── List
│   ├── ArrayList
│   └── LinkedList
│
├── Set
│   ├── HashSet
│   ├── LinkedHashSet
│   └── TreeSet
│
└── Queue
    ├── PriorityQueue
    └── Deque
        └── ArrayDeque

Map
│
├── HashMap
├── LinkedHashMap
├── TreeMap
└── ConcurrentHashMap
```

Important:

```text
Map does NOT extend Collection.
```

---

# 65. LIST

Allows duplicates.

```java
List<Employee> employees =
        new ArrayList<>();

employees.add(employee);

Employee e =
        employees.get(0);

employees.remove(0);
```

---

# 66. SET

Used for uniqueness.

```java
Set<Employee> employees =
        new HashSet<>();

employees.add(employee);
```

Hash-based Set depends on correct `equals()` and `hashCode()` implementations for custom objects.

---

# 67. MAP

Key-value structure.

```java
Map<Integer, Employee> employees =
        new HashMap<>();

employees.put(
        101,
        employee
);

Employee e =
        employees.get(101);
```

Key:

```text
unique
```

Values:

```text
duplicates allowed
```

---

# 68. HASHMAP INTERVIEW FLOW

When storing:

```java
map.put(key, value);
```

Think:

```text
key
 ↓
hashCode()
 ↓
hash
 ↓
bucket/index
 ↓
equals() when comparing candidate keys
```

Important:

```text
equals() true
→ same logical key

equal objects
→ same hashCode
```

---

# 69. HASHMAP BASIC FACTS

```text
allows one null key
allows multiple null values
not synchronized
keys are unique
values can duplicate
```

---

# 70. LINKEDHASHMAP

```java
Map<Integer, Employee> map =
        new LinkedHashMap<>();
```

Maintains predictable insertion order by default.

---

# 71. TREEMAP

```java
Map<Integer, Employee> map =
        new TreeMap<>();
```

Maintains keys in sorted order.

---

# 72. CONCURRENT HASHMAP

```java
Map<Integer, Employee> map =
        new ConcurrentHashMap<>();
```

Used for concurrent access.

Important:

```text
thread-safe
does not allow null key/value
```

---

# 73. HASHMAP VS CONCURRENTHASHMAP

```text
HashMap
→ not thread-safe
→ allows null key/value

ConcurrentHashMap
→ designed for concurrent access
→ does not allow null key/value
```

---

# 74. QUEUE

```java
Queue<Employee> queue =
        new LinkedList<>();

queue.offer(employee);

Employee e =
        queue.poll();
```

Typical FIFO behavior.

---

# 75. DEQUE / STACK

Modern stack-style usage:

```java
Deque<Employee> stack =
        new ArrayDeque<>();

stack.push(employee);

Employee e =
        stack.pop();
```

---

# 76. COMPARABLE

Natural ordering.

```java
class Employee
        implements Comparable<Employee> {

    private int id;

    @Override
    public int compareTo(
            Employee other) {

        return Integer.compare(
                this.id,
                other.id
        );
    }
}
```

---

# 77. COMPARATOR

Custom ordering.

```java
Comparator<Employee> bySalary =
        Comparator.comparingDouble(
                Employee::getSalary
        );
```

Memory:

```text
Comparable
→ compareTo()
→ natural ordering

Comparator
→ compare()
→ custom ordering
```

---

# 78. EXCEPTION HIERARCHY

```text
Throwable
│
├── Error
│
└── Exception
    │
    ├── RuntimeException
    │
    └── Checked Exceptions
```

---

# 79. CHECKED EXCEPTION

Examples:

```text
IOException
SQLException
```

Compiler requires handling or declaration.

```java
void read()
        throws IOException {

}
```

---

# 80. UNCHECKED EXCEPTION

Examples:

```text
NullPointerException
IllegalArgumentException
ArithmeticException
IndexOutOfBoundsException
```

Usually subclasses of `RuntimeException`.

---

# 81. TRY/CATCH/FINALLY

```java
try {

    int result =
            10 / 0;

}
catch (ArithmeticException e) {

    System.out.println(
            e.getMessage()
    );

}
finally {

    System.out.println(
            "Always executes"
    );
}
```

---

# 82. THROW

Actually throws an exception.

```java
throw new IllegalArgumentException(
        "Invalid salary"
);
```

---

# 83. THROWS

Declares possible exception.

```java
void readFile()
        throws IOException {

}
```

---

# 84. CUSTOM EXCEPTION

```java
class InvalidSalaryException
        extends RuntimeException {

    public InvalidSalaryException(
            String message) {

        super(message);
    }
}
```

Usage:

```java
if (salary < 0) {

    throw new InvalidSalaryException(
            "Salary cannot be negative"
    );
}
```

---

# 85. TRY-WITH-RESOURCES

```java
try (BufferedReader reader =
        new BufferedReader(
                new FileReader("data.txt"))) {

    String line =
            reader.readLine();

}
catch (IOException e) {

    e.printStackTrace();
}
```

Resource is automatically closed.

---

# 86. THREAD

```java
class MyTask extends Thread {

    @Override
    public void run() {

        System.out.println(
                "Running"
        );
    }
}
```

Start:

```java
MyTask task =
        new MyTask();

task.start();
```

Remember:

```text
start()
→ starts new thread

run()
→ contains task logic
```

---

# 87. RUNNABLE

```java
Runnable task = () -> {

    System.out.println(
            "Running"
    );
};

Thread thread =
        new Thread(task);

thread.start();
```

---

# 88. SYNCHRONIZED METHOD

```java
public synchronized void increment() {

    count++;
}
```

---

# 89. SYNCHRONIZED BLOCK

```java
public void increment() {

    synchronized (this) {

        count++;
    }
}
```

---

# 90. VOLATILE

```java
private volatile boolean running;
```

Main idea:

```text
volatile
→ visibility between threads
```

It does not make `count++` atomic.

---

# 91. ATOMIC INTEGER

```java
AtomicInteger count =
        new AtomicInteger(0);

count.incrementAndGet();

int value =
        count.get();
```

---

# 92. EXECUTOR SERVICE

```java
ExecutorService executor =
        Executors.newFixedThreadPool(5);

executor.submit(() -> {

    System.out.println(
            "Running"
    );
});

executor.shutdown();
```

---

# 93. CALLABLE + FUTURE

```java
ExecutorService executor =
        Executors.newFixedThreadPool(2);

Future<String> future =
        executor.submit(() -> {

            return "Flight booked";
        });

String result =
        future.get();

executor.shutdown();
```

---

# 94. COMPLETABLE FUTURE

```java
CompletableFuture<String> future =
        CompletableFuture.supplyAsync(() -> {

            return "Flight booked";
        });

future.thenAccept(result -> {

    System.out.println(result);
});
```

---

# 95. OPTIONAL

```java
Optional<Employee> employee =
        Optional.ofNullable(
                findEmployee()
        );
```

Check:

```java
employee.ifPresent(
        e -> System.out.println(e)
);
```

Default:

```java
Employee result =
        employee.orElse(
                defaultEmployee
        );
```

---

# 96. GENERICS — BASIC TEMPLATE

Generic class:

```java
class Box<T> {

    private T value;

    public void set(T value) {

        this.value = value;
    }

    public T get() {

        return value;
    }
}
```

Usage:

```java
Box<String> box =
        new Box<>();

box.set("Java");

String value =
        box.get();
```

Generic method:

```java
public <T> T getValue(T value) {

    return value;
}
```

---

# 97. WILDCARDS — BASIC INTERVIEW LEVEL

Unknown type:

```java
List<?> list;
```

Upper bound:

```java
List<? extends Number> list;
```

Lower bound:

```java
List<? super Integer> list;
```

Memory:

```text
? extends
→ read / producer

? super
→ write / consumer
```

---

# 98. JAVA MEMORY — BASIC INTERVIEW LEVEL

```text
JVM Memory
│
├── Heap
│   └── Objects
│
├── Stack
│   └── method calls / local variables / frames
│
├── Metaspace
│   └── class metadata
│
└── PC Register / Native stacks
```

Typical interview answer:

```text
Objects → Heap
Local variables/references in frames → Stack
Class metadata → Metaspace
```

---

# 99. GARBAGE COLLECTION

An object becomes eligible for garbage collection when it is no longer reachable.

Example:

```java
Employee e =
        new Employee();

e = null;
```

The object may become eligible for GC if no other references point to it.

Do not say:

```text
e = null → object immediately deleted
```

Correct:

```text
eligible for garbage collection
```

---

# 100. `final`, `finally`, `finalize`

```text
final
→ keyword

finally
→ exception-handling block

finalize()
→ obsolete/deprecated mechanism; don't use it in new code
```

---

# 101. ACCESS + INHERITANCE QUICK TABLE

```text
                    SAME      SAME PACKAGE    SUBCLASS     EVERYWHERE
                    CLASS
-----------------------------------------------------------------------
private              YES          NO             NO            NO
default              YES          YES            NO*           NO
protected             YES          YES            YES           NO*
public                YES          YES            YES           YES
```

`*` protected has additional subclass rules, especially across packages.

---

# 102. CLASS vs ABSTRACT CLASS vs INTERFACE

```text
Concrete Class
→ object can be created
→ constructors
→ concrete methods
→ variables
→ static methods

Abstract Class
→ object cannot be directly created
→ constructors YES
→ abstract methods YES
→ concrete methods YES
→ variables YES
→ static methods YES

Interface
→ object cannot be directly created
→ constructor NO
→ abstract methods YES
→ default methods YES
→ static methods YES
→ private methods YES
→ fields are public static final
```

---

# 103. CLASS vs INTERFACE — MULTIPLE INHERITANCE

Class:

```java
class C extends A {
}
```

Only one class.

Interface:

```java
class C
        implements A, B, C {
}
```

Multiple interfaces allowed.

---

# 104. IMPORTANT MODIFIER COMPATIBILITY

```text
final + abstract
→ NO

static + abstract
→ NO for normal class methods

private + abstract
→ NO

constructor + final
→ NO

constructor + static
→ NO

constructor + abstract
→ NO

interface constructor
→ NO
```

---

# 105. FINAL METHOD + OVERRIDE

Parent:

```java
class Employee {

    final void work() {
    }
}
```

Child:

```java
class Manager extends Employee {

    // Cannot override work()
}
```

---

# 106. STATIC METHOD + HIDING

Static methods are not overridden like instance methods.

```java
class Parent {

    static void print() {

        System.out.println("Parent");
    }
}

class Child extends Parent {

    static void print() {

        System.out.println("Child");
    }
}
```

This is **method hiding**, not runtime overriding.

---

# 107. OBJECT CREATION

```java
Employee employee =
        new Employee(
                101,
                "Shashank"
        );
```

Remember:

```text
class
→ blueprint

object
→ actual instance
```

---

# 108. NESTED CLASS — BASIC

```java
class Employee {

    static class Address {

        String city;
    }
}
```

Use:

```java
Employee.Address address =
        new Employee.Address();
```

Only learn this at recognition level unless interviewer specifically asks.

---

# 109. ANONYMOUS CLASS — BASIC

```java
Runnable task =
        new Runnable() {

            @Override
            public void run() {

                System.out.println(
                        "Running"
                );
            }
        };
```

Modern alternative:

```java
Runnable task = () ->
        System.out.println("Running");
```

---

# 110. LAMBDA

Only possible where a functional interface target exists.

```java
Runnable task = () -> {

    System.out.println(
            "Running"
    );
};
```

---

# 111. METHOD REFERENCE

```java
employees.forEach(
        System.out::println
);
```

Equivalent idea:

```java
employees.forEach(
        employee ->
                System.out.println(employee)
);
```

---

# 112. STATIC METHOD REFERENCE

```java
Function<String, Integer> parser =
        Integer::parseInt;
```

---

# 113. INSTANCE METHOD REFERENCE

```java
Consumer<Employee> consumer =
        System.out::println;
```

---

# 114. IMPORTANT JAVA 8 INTERFACE RELATIONSHIP

```text
Predicate<T>
→ T → boolean

Function<T,R>
→ T → R

Consumer<T>
→ T → void

Supplier<T>
→ () → T
```

These four should be instantly recognizable.

---

# 115. STREAM — ONLY BASIC RECOGNITION

Since detailed Stream coding can be practiced separately, remember the basic pipeline:

```java
employees.stream()
        .filter(e -> e.getSalary() > 10000)
        .map(Employee::getName)
        .toList();
```

Mental structure:

```text
collection
 ↓
stream()
 ↓
filter/map/etc.
 ↓
terminal operation
```

---

# 116. INTERVIEW "WHAT CAN HAVE WHAT?" MASTER TABLE

| Type                 |  Variables | Constructor | Abstract Method | Concrete Method | Static Method | Default Method |
| -------------------- | ---------: | ----------: | --------------: | --------------: | ------------: | -------------: |
| Concrete class       |        YES |         YES |              NO |             YES |           YES |             NO |
| Abstract class       |        YES |         YES |             YES |             YES |           YES |             NO |
| Interface            |  constants |          NO |             YES | default/private |           YES |            YES |
| Functional interface |  constants |          NO |       EXACTLY 1 | default/private |           ANY |            ANY |
| Enum                 |        YES |        YES* |         special |             YES |           YES |             NO |
| Record               | components |     special |              NO |             YES |           YES |             NO |

`*` Enum constructors are special and cannot be invoked with `new`.

---

# 117. "HOW MANY?" MASTER ANSWERS

### Functional interface abstract methods

```text
EXACTLY 1
```

### Functional interface static methods

```text
ANY NUMBER
```

### Functional interface default methods

```text
ANY NUMBER
```

### Functional interface private methods

```text
ANY NUMBER
```

### Class constructors

```text
ANY NUMBER
```

subject to valid signatures.

### Overloaded methods

```text
ANY NUMBER
```

subject to different parameter lists.

### Static methods in a class

```text
ANY NUMBER
```

### Instance variables

```text
ANY NUMBER
```

### Static variables

```text
ANY NUMBER
```

### Interfaces implemented by a class

```text
MULTIPLE
```

### Classes extended by a class

```text
ONE
```

---

# 118. OBJECT METHODS MASTER LIST

```text
equals()
hashCode()
toString()
getClass()
clone()
wait()
notify()
notifyAll()
```

Interview priority:

```text
★★★★★ equals()
★★★★★ hashCode()
★★★★★ toString()
★★★★☆ getClass()
★★★☆☆ wait()
★★★☆☆ notify()
★★★☆☆ notifyAll()
★☆☆☆☆ clone()
```

---

# 119. THE 10 MOST IMPORTANT "WRITE THIS" TEMPLATES

If interviewer suddenly asks you to write something, these should come automatically:

```text
1. Immutable class
2. Singleton
3. equals()
4. hashCode()
5. toString()
6. Interface + implementation
7. Functional interface + lambda
8. Abstract class + implementation
9. Custom exception
10. Thread-safe code
```

---

# 120. IMMUTABLE CLASS — 5-SECOND RECALL

```text
final class
↓
private final fields
↓
constructor
↓
getters
↓
NO setters
```

---

# 121. SINGLETON — 5-SECOND RECALL

```text
private constructor
↓
static instance
↓
getInstance()
↓
thread safety
```

---

# 122. EQUALS/HASHCODE — 5-SECOND RECALL

```text
equals(Object)
↓
same reference?
↓
null/class check
↓
cast
↓
compare fields

hashCode()
↓
Objects.hash(fields)
```

---

# 123. FUNCTIONAL INTERFACE — 5-SECOND RECALL

```text
@FunctionalInterface
↓
1 abstract
+
any default
+
any static
+
private helpers
↓
lambda
```

---

# 124. EXCEPTION — 5-SECOND RECALL

```text
class MyException
extends RuntimeException

constructor
↓
super(message)
```

---

# 125. COMPARABLE/COMPARATOR — 5-SECOND RECALL

```text
Comparable
→ implements
→ compareTo()
→ natural order

Comparator
→ external object
→ compare()
→ custom order
```

---

# 126. CONCURRENCY — 5-SECOND RECALL

```text
Thread
↓
Runnable
↓
ExecutorService
↓
CompletableFuture

synchronized
→ mutual exclusion

volatile
→ visibility

AtomicInteger
→ atomic operations
```

---

# 127. THE COMPLETE JAVA INTERVIEW NAVIGATION MAP

```text
JAVA
│
├── DATA TYPES
│   ├── primitive
│   ├── wrapper
│   └── reference
│
├── VARIABLES
│   ├── instance
│   ├── static
│   ├── local
│   └── parameter
│
├── CLASS
│   ├── concrete
│   ├── abstract
│   ├── final
│   └── nested
│
├── OBJECT
│   ├── reference
│   ├── creation
│   └── Object methods
│
├── CONSTRUCTOR
│   ├── default
│   ├── parameterized
│   └── overloaded
│
├── METHOD
│   ├── instance
│   ├── static
│   ├── final
│   ├── abstract
│   ├── synchronized
│   ├── overloaded
│   └── overridden
│
├── OOP
│   ├── encapsulation
│   ├── inheritance
│   ├── abstraction
│   └── polymorphism
│
├── INTERFACE
│   ├── abstract
│   ├── default
│   ├── static
│   ├── private
│   └── functional
│
├── KEYWORDS
│   ├── this
│   ├── super
│   ├── final
│   ├── static
│   ├── abstract
│   ├── instanceof
│   ├── synchronized
│   └── volatile
│
├── OBJECT METHODS
│   ├── equals
│   ├── hashCode
│   ├── toString
│   ├── getClass
│   ├── wait
│   ├── notify
│   └── notifyAll
│
├── SPECIAL CLASSES
│   ├── immutable
│   ├── singleton
│   ├── enum
│   └── record
│
├── EXCEPTIONS
│   ├── checked
│   ├── unchecked
│   ├── throw
│   ├── throws
│   └── custom
│
├── COLLECTIONS
│   ├── List
│   ├── Set
│   ├── Queue
│   └── Map
│
├── GENERICS
│   ├── generic class
│   ├── generic method
│   ├── extends
│   └── super
│
├── JAVA 8+
│   ├── Lambda
│   ├── Predicate
│   ├── Function
│   ├── Consumer
│   ├── Supplier
│   ├── Method reference
│   └── Stream basics
│
└── CONCURRENCY
    ├── Thread
    ├── Runnable
    ├── synchronized
    ├── volatile
    ├── AtomicInteger
    ├── ExecutorService
    └── CompletableFuture
```

# FINAL RULE FOR YOUR PRACTICE

Do NOT read this entire sheet every day.

Instead, randomly ask yourself:

```text
"Write immutable class."
"Write Singleton."
"Write equals/hashCode."
"Write interface with default + static methods."
"How many methods can functional interface have?"
"Write abstract class."
"Override a method."
"Overload a method."
"Create a custom exception."
"Show Comparable."
"Show Comparator."
"Create HashMap."
"Explain == vs equals."
"Show synchronized block."
"Show volatile."
"Create Runnable."
"Create ExecutorService."
"Create CompletableFuture."
```

Then **write the code from memory**.

Your target is not:

> "I can explain Java."

Your target is:

> **"When the interviewer asks me to write it, my hand knows exactly what to type and where to put it."**
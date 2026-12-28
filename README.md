# Spring Core Practice

Independent Spring Core examples completed during my JSpiders Java Full Stack training, organized concept-wise for revision and future practice.

## Technology

- Java (JDK 17 or later for Spring Framework 6; JDK 21 recommended)
- Spring Framework 6.2.11 in all 17 source-containing examples
- Maven; each example has its own original `pom.xml`
- XML configuration, Java configuration and annotations

## Repository structure

```text
spring-core-practice/
├── 01_Spring_Core_Basics/
├── 02_Setter_Injection/
├── 03_Constructor_Injection/
├── 04_Annotation_Based_Configuration/
├── 05_Bean_Scopes/
├── 06_Bean_Lifecycle/
├── 07_External_Configuration_and_Profiles/
├── 08_Advanced_Dependency_Injection/
├── 09_Container_Extensions/
└── Incomplete/
```

The first four sections contain 17 existing source-containing projects. The subsequent numbered sections are practice plans, not completed code. The incomplete Maven skeleton is kept separately.

## Example index

### 01 Spring Core Basics

| Example | Concept | Main class |
| --- | --- | --- |
| [01 First Bean](01_Spring_Core_Basics/01_First_Bean/) | Register and retrieve a Student bean by ID. | `jsp.springcore.Driver` |
| [02 Multiple Beans](01_Spring_Core_Basics/02_Multiple_Beans/) | Register and retrieve Person and Employee beans. | `com.spring.demo.Driver` |
| [03 Typed Bean Lookup](01_Spring_Core_Basics/03_Typed_Bean_Lookup/) | Retrieve a Vehicle by ID and type and call its method. | `js.springcore.Driver` |

### 02 Setter Injection

| Example | Concept | Main class |
| --- | --- | --- |
| [01 Literal Values](02_Setter_Injection/01_Literal_Values/) | Inject int, String and double properties through setters. | `com.jsp.di.Driver` |
| [02 Bean Reference](02_Setter_Injection/02_Bean_Reference/) | Inject Engine into Car with an XML bean reference. | `com.jsp.di.Driver` |
| [03 List](02_Setter_Injection/03_List/) | Inject a list of trainers through a setter. | `com.jsp.spring.Driver` |
| [04 Map](02_Setter_Injection/04_Map/) | Inject a map of employees through a setter. | `com.jsp.di.Driver` |

### 03 Constructor Injection

| Example | Concept | Main class |
| --- | --- | --- |
| [01 Literal Values](03_Constructor_Injection/01_Literal_Values/) | Initialize an Employee using constructor arguments. | `com.jsp.di.Driver` |
| [02 Bean Reference](03_Constructor_Injection/02_Bean_Reference/) | Inject Mobile into Person via a constructor. | `com.jsp.di.Driver` |
| [03 List](03_Constructor_Injection/03_List/) | Pass a list of departments to a College constructor. | `com.jsp.di.Driver` |
| [04 Map](03_Constructor_Injection/04_Map/) | Pass a products map to a Shop constructor. | `com.jsp.di.Driver` |

### 04 Annotation Based Configuration

| Example | Concept | Main class |
| --- | --- | --- |
| [01 Component Scanning](04_Annotation_Based_Configuration/01_Component_Scanning/) | Discover `@Component` using XML component scanning. | `com.jsp.di.Driver` |
| [02 Value](04_Annotation_Based_Configuration/02_Value/) | Use Java configuration, `@ComponentScan` and `@Value`. | `com.jsp.di.Driver` |
| [03 Autowired](04_Annotation_Based_Configuration/03_Autowired/) | Inject Ticket into Passenger with `@Autowired`. | `com.jsp.di.Driver` |
| [04 Interface Injection](04_Annotation_Based_Configuration/04_Interface_Injection/) | Inject a Mobile interface implemented by Realme. | `com.jsp.di.Driver` |
| [05 Primary and Qualifier](04_Annotation_Based_Configuration/05_Primary_and_Qualifier/) | Resolve multiple Shape implementations using `@Primary` and `@Qualifier`. | `com.jsp.di.Driver` |
| [06 Bean](04_Annotation_Based_Configuration/06_Bean/) | Register Student explicitly through an `@Bean` method. | `com.jsp.di.Driver` |

## Build and run an example

Install a JDK (21 recommended) and Maven, and confirm `java -version` and `mvn -version` use the intended JDK.

Each project is independent. Open the individual example directory in Zed, VS Code, IntelliJ IDEA or Eclipse as a Maven project, or use the terminal. Do not compile all examples into a single application: examples can reuse package names, classes and Maven coordinates.

For example, from the repository root:

```bash
cd 01_Spring_Core_Basics/01_First_Bean
mvn -Dmaven.compiler.source=21 -Dmaven.compiler.target=21 compile
```

To compile with a specified compiler plugin and retain constructor parameter names (useful for the XML collection/map constructor examples), then run the main class:

```bash
mvn -Dmaven.compiler.release=21 -Dmaven.compiler.parameters=true \
  resources:resources org.apache.maven.plugins:maven-compiler-plugin:3.13.0:compile \
  org.codehaus.mojo:exec-maven-plugin:3.5.0:java \
  -Dexec.mainClass=jsp.springcore.Driver
```

For another example, change the directory and use its main class from the index. Maven will download dependencies and plugins on the first run. The original training POMs do not pin the compiler plugin or Java version; these command-line options avoid changing them. The examples are not Spring Boot applications and do not require a database or server.

## Future practice roadmap

- [05 Bean Scopes](05_Bean_Scopes/): Compare singleton and prototype scopes; retrieve beans repeatedly and observe identity; explore scope interactions.
- [06 Bean Lifecycle](06_Bean_Lifecycle/): Practice initialization and destruction callbacks, @PostConstruct and @PreDestroy (with Jakarta annotations dependency as needed), and closing an application context.
- [07 External Configuration and Profiles](07_External_Configuration_and_Profiles/): Practice @PropertySource, property placeholders, Environment and @Profile; select active profiles.
- [08 Advanced Dependency Injection](08_Advanced_Dependency_Injection/): Practice annotation-based constructor and setter injection, XML autowiring, optional dependencies and injecting collections of beans.
- [09 Container Extensions](09_Container_Extensions/): Explore BeanPostProcessor, BeanFactoryPostProcessor, application events and listeners.

Add each new example as a separate Maven project in the relevant topic, using numbered descriptive folder names. Keep Java code in `src/main/java`, configuration in `src/main/resources`, tests in `src/test/java` when applicable, and update the index. Commit source and build configurations, not generated workspace files.

## Incomplete example

[Incomplete/spring-core-demo3](Incomplete/spring-core-demo3/) is the original Maven skeleton with no tracked Java source, resources, or Spring dependency. It is retained for future completion, not presented as a runnable example.

## Preservation and cleanup

All original Java source, resource files and independent POMs are unchanged; only their paths were organized. Eclipse workspace metadata and generated IDE files have been excluded from the current tree and ignored for future commits. This does not rewrite prior Git history. Build/run verification is outstanding.

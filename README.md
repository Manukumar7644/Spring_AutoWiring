# 🌱 Spring AutoWiring in Spring Framework

> A clean and beginner-friendly guide to understand **Spring Autowiring** with examples.

---

## 📌 What is Autowiring?

**Autowiring** is a feature of the Spring Framework that automatically injects dependent objects (beans) into a class.

Instead of manually creating objects and setting dependencies, Spring does it automatically.

👉 In simple words: Spring khud dependency connect kar deta hai.

---

## 🎯 Why Use Autowiring?

* ✔ Reduces boilerplate code
* ✔ No need to manually create objects
* ✔ Makes code clean and readable
* ✔ Improves maintainability

---

## 🛠 Types of Autowiring

### 1️⃣ By Type

Spring injects the bean based on its data type.

```java
@Autowired
private Car car;
```

If only one bean of type `Car` exists, Spring will inject it automatically.

---

### 2️⃣ By Name

Spring injects the bean by matching the variable name with bean name.

```java
@Autowired
private Car car;
```

If bean id is `car`, it gets injected.

---

### 3️⃣ Constructor Injection (Recommended ✅)

```java
@Component
public class Driver {

    private final Car car;

    @Autowired
    public Driver(Car car) {
        this.car = car;
    }
}
```

💡 Best practice in modern Spring Boot applications.

---

## 🚀 Simple Example

### Step 1: Create Engine Class

```java
@Component
public class Engine {
    public String start() {
        return "Engine Started!";
    }
}
```

---

### Step 2: Inject in Car Class

```java
@Component
public class Car {

    @Autowired
    private Engine engine;

    public void drive() {
        System.out.println(engine.start());
    }
}
```

---

## ⚠ Important Notes

* If multiple beans of same type exist → use `@Qualifier`
* From Spring 4.3+, if only one constructor is present → `@Autowired` is optional
* Autowiring works only on Spring-managed beans

---

## 🧠 @Qualifier Example

```java
@Autowired
@Qualifier("dieselEngine")
private Engine engine;
```

Used when multiple implementations are available.

---

## 📦 Annotations Used

| Annotation   | Purpose                                |
| ------------ | -------------------------------------- |
| `@Component` | Marks a class as Spring Bean           |
| `@Autowired` | Enables automatic dependency injection |
| `@Qualifier` | Specifies which bean to inject         |

---

## 🔥 Conclusion

Spring Autowiring simplifies Dependency Injection and makes applications clean, scalable, and maintainable.

Using **Constructor Injection** is highly recommended in modern Spring Boot projects.

---

## 💻 Tech Stack

* Java
* Spring Framework
* Spring Boot

---

⭐ If you found this helpful, don't forget to star the repository!

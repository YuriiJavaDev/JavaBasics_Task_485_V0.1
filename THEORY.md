## Introduction to the Stream API: Why Streams Matter?

### 1. The Problem with the Imperative Approach

Let's start with a classic problem. Let's say we have a list of users:

```java
List<User> users = ...; // already populated
```

Let's say we need to get a list of the names of all adult users (18 years and older). How did we do this before?

```java
List<String> names = new ArrayList<>();
    for (User user : users) {
        if (user.getAge() >= 18) {
            names.add(user.getName());
        }
    }
```

At first glance, this seems simple, but pay attention to the "technical" steps: declare a new list for the result, iterate over all the elements, check the condition, and add the result.

If the task becomes more complex—for example, *you need to get an alphabetically sorted list of unique email addresses for all users whose names begin with the letter "A"*—the code quickly grows: filtering, field extraction, duplicate removal, sorting, possibly email format conversions, etc. As a result, instead of short, clear logic, you get a mountain of boilerplate code that is difficult to read and maintain.

The downsides of this approach, in a nutshell: a lot of repetitive code, a high probability of error (forgetting to sort or incorrectly handling duplicates), and difficulty combining operations. This is called the imperative style: you describe to the computer step by step *how* to perform a task, not what you want to achieve.

### 2. Stream API — Declarative Style

With the release of Java 8, the Stream API was introduced—a tool that allows you to work with collections based on "what needs to be done," rather than "how exactly to do it." This approach is called the declarative style.

**What is a Stream anyway?**

It's not a separate collection, but rather a data stream: **a sequence of elements that go through a chain of operations**—filtering, transforming, sorting, collecting the result, etc. A stream doesn't store anything; it simply "pulls" data through the pipeline. Operations can be combined almost like LEGO bricks: assemble the chain and run it.

**Example:**

```java
List<String> names = users.stream() // create a stream from a list of users
    .filter(u -> u.getAge() >= 18) // keep only those over 18
    .map(User::getName) // convert User → String (get the name)
    .collect(Collectors.toList()); // collect the result into a list
```

- **Collectors**

`Collectors` is a helper class in Java that tells Stream **how exactly to collect the result at the end**.

---

👉 Stream is "processing data step by step"

👉 `Collectors` is "what form to pack the result into"

And that's it—in one line, we've described the entire task: "take users, filter by age, extract names, collect them into a list." No need to manually write loops, create temporary variables, or worry about forgetting anything.

The Stream API works like a factory assembly line: you define the processing stages, and the data flows through them automatically. It's beautiful, compact, and much easier to read.

### 3. Advantages of the Stream API

- **Conciseness and readability.** Compare the two approaches—imperative and declarative—on the same task. It's immediately clear which is easier to read and maintain.
- **Easy operation composition.** Operations are easily chained together: filter, map, sort, collect—all in a single, coherent sequence.
- **Fewer errors.** The Stream API eliminates routine work: no need to manually manage intermediate collections and loops—there's a lower chance of forgetting a step or making an indexing error.
- **Parallelism capability.** Easily scale processing across multiple cores by simply calling parallelStream() instead of stream(). More details later.
- **Modern programming style.** Functional programming ideas (function composition, lack of explicit loops) increase expressiveness and are valued in the market.

#### A Brief History of the Stream API

The Stream API was introduced in Java 8 (2014) and represented a quantum leap for the language. Before that, any non-trivial operation on collections required a lot of code, while other platforms already offered declarative approaches (map, filter, reduce, etc.).

Since then, the Stream API has become the de facto standard for processing collections in Java. If you want to write modern Java code, you can't do without it.

### 4. Stream API Application Areas

- **Filtering:** Select only the desired elements (e.g., all users over 18).
- **Transformation:** Extract a field or create a new object (e.g., a list of usernames).
- **Aggregation:** Calculate the sum, average, count, and maximum/minimum.
- **Sorting:** Order elements by the desired criteria.
- **Grouping:** Divide elements into categories.
- **Result collection:** collect into a list, set, map, string, etc.

**Example tasks:**

- Get a list of email addresses of all users whose name begins with "A."
- Calculate the average age of users.
- Find the first user with a specific email.
- Collect all unique cities of residence into a single set.

### 5. Useful nuances

#### How a stream works

```
[User1] --\
[User2] ---|--> [ filter ] --> [ map ] --> [ collect ] --> List<String>
[User3] --/
```

1. filter — only passes users that meet the condition.

2. map — converts a user to, for example, an email address.

3. collect — collects an email address into the desired collection.

#### Syntax: How to create a stream

- From a collection: list.stream() — a stream of collection elements.
- From an array: Arrays.stream(array)
- From individual values: Stream.of("a", "b", "c")

### 6. Common Mistakes When Switching to the Stream API

**Mistake №1: Attempting to modify a collection within a stream.** The Stream API isn't designed for modifying the source collection (for example, don't use list.remove() in the body of a forEach statement). For deletions, use, for example, removeIf on the collection before or after processing.

**Mistake №2: Confusion between a collection and a stream.** A stream is not a collection! A stream "iterates" through its elements once and then closes. If you need to process the data again, create a new stream().

**Mistake №3: Overly complex chains.** Don't turn an expression into a "monster" of dozens of operations. If the chain becomes long, break it into several steps with intermediate variables for readability and debugging.

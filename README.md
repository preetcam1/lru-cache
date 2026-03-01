# LRU Cache Implementation

This project implements a Least Recently Used (LRU) cache in Java. The LRU cache is a data structure that stores a limited number of items and evicts the least recently used item when the cache reaches its capacity.

## Project Structure

```
lru-cache
├── src
│   ├── main
│   │   └── java
│   │       └── com
│   │           └── cache
│   │               ├── LRUCache.java
│   │               └── Node.java
│   └── test
│       └── java
│           └── com
│               └── cache
│                   └── LRUCacheTest.java
├── pom.xml
└── README.md
```

## Components

- **LRUCache.java**: Contains the implementation of the LRUCache class with methods to add and retrieve items from the cache.
- **Node.java**: Defines the Node class used in the doubly linked list to maintain the order of cache entries.
- **LRUCacheTest.java**: Contains unit tests to verify the functionality of the LRUCache class.
- **pom.xml**: Maven configuration file for managing project dependencies and build settings.

## Building the Project

To build the project, ensure you have Maven installed. Navigate to the project directory and run:

```
mvn clean install
```

## Running the Project

After building the project, you can run the tests using:

```
mvn test
```

## Usage Example

Here is a simple example of how to use the LRUCache:

```java
LRUCache cache = new LRUCache(2); // capacity of 2
cache.put(1, 1);
cache.put(2, 2);
System.out.println(cache.get(1)); // returns 1
cache.put(3, 3); // evicts key 2
System.out.println(cache.get(2)); // returns -1 (not found)
```

## License

This project is licensed under the MIT License.
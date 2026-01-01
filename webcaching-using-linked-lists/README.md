Project #1: WebPage Cache using Linked List

Author: Devyn Korber

Class: CS321 Section #002

Semester: Spring 25

Overview

This project implements a generic webpage cache using a linked list in Java. The cache efficiently stores frequently accessed webpages to improve access speed. The cache follows an MRU (Most Recently Used) replacement strategy, meaning that recently accessed pages are moved to the front of the list, while older, least-used pages are removed when the cache reaches its capacity. The implementation is tested through a CacheExperiment program, which simulates webpage requests and measures cache performance.

Reflection

This project reinforced my understanding of generic types in Java, linked lists, and cache management strategies. Implementing the cache operations (get(), add(), remove(), and clear()) was straightforward, but ensuring that the MRU replacement policy worked correctly took some debugging. One of the biggest challenges was making sure that page accesses updated the cache order correctly while maintaining efficient lookup performance.

The most frustrating issue was dealing with JUnit test failures due to output formatting mismatches. The provided test script was very strict about expected output, and even minor whitespace or formatting differences led to failed tests. Debugging this required careful comparison of expected vs. actual outputs. Despite these challenges, I enjoyed working with Java's built-in LinkedList class and testing the cache with real-world-like webpage access patterns.

Compiling and Using

To compile the project, ensure you have the JUnit standalone JAR in your lib folder and run:

javac -cp "lib/junit-platform-console-standalone-1.11.4.jar" *.java

To run the CacheExperiment:

java CacheExperiment <cache-size> <number-of-Webpages> <standard-deviation> <debug-level=0-3> [<seed>]

For example:

java CacheExperiment 150 10000 30.0 0 1

To run the tests, use the provided test script:

./run-tests.sh

Results

Below are the timing results from running the test cases:

---
 ./run-tests.sh
=======================================================================
Running Test 2: java CacheExperiment 15 100 3.0 0 123
          ===>  Time elapsed: 47.0 milliseconds
 ---- Test 2 output matches! ----
=======================================================================
Running Test 3: java CacheExperiment 100 10000 30.0 0 123        
          ===>  Time elapsed: 5036.0 milliseconds
 ---- Test 3 output matches! ----
=======================================================================
Running Test 4: java CacheExperiment 150 10000 30.0 0 123        
 ---- Test 5 output matches! ----
=======================================================================
Running Test 6: java CacheExperiment 400 50000 150.0 0 123
          ===>  Time elapsed: 43023.0 milliseconds
 ---- Test 6 output matches! ----
=======================================================================
Running Test 7: java CacheExperiment 700 50000 150.0 0 123
          ===>  Time elapsed: 13910.0 milliseconds
 ---- Test 7 output matches! ----
=======================================================================
Running Test 8: java CacheExperiment 1000 50000 150.0 0 123
          ===>  Time elapsed: 13257.0 milliseconds
 ---- Test 8 output matches! ----
=======================================================================
--- 
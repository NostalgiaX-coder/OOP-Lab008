# AI Usage Log - Lab08

**Assignment:** Lab08 - Implementing Comparators

**AI tool used:** ChatGPT

## 1. Understanding the assignment

I asked ChatGPT to explain the Lab08 requirements from the lecture slides and break the work into individual steps. It explained that this lab continues the MySet implementation from Lab07 and introduces equality, hashing, and ordering.

The explanation helped me identify which methods needed to be added or modified and which new classes were needed for testing.

## 2. Equality and hashCode

ChatGPT explained the difference between reference equality using == and semantic equality using equals(). It showed that two sets can be equal even when they are different objects or their elements were inserted in different orders.

The explanation of hashCode() focused on the rule that equal objects must have the same hash code. For a set, adding the hash codes of its elements makes the result independent of their ordering.

ChatGPT provided example methods to illustrate these concepts and their relationship to the Set interface.

## 3. Converting a set to an array

I learned how the two toArray() methods differ. Since MySet stores its elements as keys in a HashMap, ChatGPT explained that the keySet() view can be used to access the elements and convert them into an array.

## 4. Understanding Shortlex ordering

ChatGPT explained how a Comparator<String> compares two strings using their lengths first and then alphabetical order without considering letter case when their lengths are equal.

The examples helped me understand the meaning of negative, zero, and positive values returned by compare().

## 5. Comparing sets

ChatGPT explained how a generic Comparator<Set<E>> can receive a comparator for its elements. The suggested ordering compares the size of each set first, then sorts and compares their elements when their sizes are equal.

This helped connect the lab to generics, comparators, and total ordering from the lecture.

## 6. Testing the implementation

I asked whether the old Lab07.java testing class was still needed and requested an example Lab08.java. ChatGPT supplied a sample testing class covering the following cases:

- Equality between MySet and HashSet, in both directions.
- Matching hash codes for equal sets.
- Both versions of toArray().
- Sorting strings using shortlex ordering.
- Sorting sets using natural ordering and shortlex ordering.

ChatGPT also explained the expected output and noted that the iteration order of a HashMap is not guaranteed.

## 7. Reflection

I used ChatGPT to understand the assignment step by step, relate the methods to concepts from the lecture, and study example implementations and test cases. ChatGPT provided explanations and sample Java code, including a complete example of Lab08.java. The examples serve as references for reviewing the lab and preparing to explain how each method works.

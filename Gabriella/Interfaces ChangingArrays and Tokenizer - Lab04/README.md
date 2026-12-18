# Lab Practice 4 - Interfaces

## Resources

- Java interfaces (`interface`, `implements`)

## Lab Practice 4: ChangingArrays

Create an interface that has the following methods:

```java
boolean set(int value, int index);
boolean remove(int index);
void extend(int amount);
void shorten(int amount);
int size();
int get(int index);
```

Name the inheritance `ChangingArrays`.

Create a class that implements functionality from this interface and contains an array variable. When this class is called upon with these methods this is how it should work:

- **set:** at the index provided set to this value. It should return false if the index does not exist.
- **remove:** at the index provided, set the value to negative 1. It should return false if the index does not exist.
- **get:** return the value at the index.
- **extend:** it should extend the array within the class by the given amount such that an array of size 6 becomes an array of size 8 if amount = 2. This array should contain all the old values previously stored.
- **shorten:** the same as above but reverse, where an array of size 6 becomes that of size 4 instead. If the amount value exceeds that of the size, set the array to size one and clear all values by setting the only spot to -1.
- **size:** returns the size of the array.

If you want to add additional functionality to the interface feel free to do so.

## Additional Lab Practice 4: your own tokenizer

Create an interface with the following methods:

```java
void setDelimiter(String delimiter);
String getDelimiter();
String nextToken();
void tokenizer(String str);
```

Create a class that implements the above interface. It should have a String array called `tokens`, an integer called `step`, and a String called `delimiter`.

- **setDelimiter:** sets the variable delimiter to the given String.
- **getDelimiter:** returns the variable delimiter.
- **tokenizer:** should take the given string and create String tokens using the delimiter variable as a break in between. Do not use the StringTokenizer class from Java. Instead, try using basic String methods. Whenever this method is called, you should clear out the tokens array and reset step to 0.
- **nextToken:** returns the current step in the array of tokens. If no tokens are left, return an empty String.

## Code

Not added yet.

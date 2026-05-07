# Analysis

## Task 2 — ConcurrentModificationException

### 1. Exact cause

`ConcurrentModificationException` happens when a collection, like `ArrayList`, is structurally modified while it is being iterated using a for-each loop or an `Iterator`, except through the iterator's own `remove()` method.

In this case, the stack trace shows `ArrayList$Itr.checkForComodification`, which means the iterator detected that the list was changed while iteration was still in progress.

### 2. Most likely code pattern at line 142

The most likely pattern is removing from the same list inside a for-each loop:

```java
for (Transaction transaction : transactions) {
    if (transaction.shouldBeRemoved()) {
        transactions.remove(transaction);
    }
}
```

This fails because the loop is internally using an iterator, and `transactions.remove()` changes the list directly.

### 3. Minimal safe fix

Use the iterator's own `remove()` method:

```java
Iterator<Transaction> iterator = transactions.iterator();
while (iterator.hasNext()) {
    Transaction transaction = iterator.next();
    if (transaction.shouldBeRemoved()) {
        iterator.remove();
    }
}
```

Java 8 alternative:

```java
transactions.removeIf(transaction -> transaction.shouldBeRemoved());
```
# Java Arrays

## What is an Array?

An **array** is a data structure that stores multiple values of the **same data type** in a single variable. Arrays provide fast access to elements using an index.

### Key Features

- Stores multiple values of the same type.
- Fixed size (cannot be changed after creation).
- Elements are stored in contiguous memory (conceptually).
- Indexing starts from **0**.
- Supports random access using indices.

---

# Why Use Arrays?

Without arrays:

```java
int marks1 = 90;
int marks2 = 85;
int marks3 = 78;
int marks4 = 92;
int marks5 = 88;
```

With arrays:

```java
int[] marks = {90, 85, 78, 92, 88};
```

Arrays reduce code duplication and make data easier to manage.

---

# Array Syntax

## Declaration

```java
int[] arr;
```

or

```java
int arr[];
```

---

## Initialization

```java
int[] arr = new int[5];
```

Creates an array of size **5**.

Default values:

| Data Type | Default Value |
|------------|--------------|
| int | 0 |
| double | 0.0 |
| float | 0.0f |
| boolean | false |
| char | '\u0000' |
| String | null |
| Object | null |

---

## Declaration and Initialization Together

```java
int[] numbers = {10, 20, 30, 40, 50};
```

---

# Array Memory Representation

```text
Index : 0    1    2    3    4

Value : 10   20   30   40   50
```

---

# Accessing Elements

```java
public class Main {
    public static void main(String[] args) {

        int[] numbers = {10, 20, 30, 40};

        System.out.println(numbers[0]);
        System.out.println(numbers[2]);

    }
}
```

Output

```
10
30
```

---

# Updating Elements

```java
int[] arr = {10,20,30};

arr[1] = 100;

System.out.println(arr[1]);
```

Output

```
100
```

---

# Finding Array Length

```java
int[] arr = {10,20,30,40};

System.out.println(arr.length);
```

Output

```
4
```

---

# Traversing an Array

## Using for Loop

```java
int[] arr = {10,20,30,40};

for(int i=0;i<arr.length;i++)
{
    System.out.println(arr[i]);
}
```

Output

```
10
20
30
40
```

---

## Using Enhanced for Loop (For-Each)

```java
int[] arr = {10,20,30,40};

for(int num : arr)
{
    System.out.println(num);
}
```

Output

```
10
20
30
40
```

---

# Taking Array Input

```java
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] arr = new int[5];

        for(int i=0;i<arr.length;i++)
        {
            arr[i] = sc.nextInt();
        }

        for(int num : arr)
        {
            System.out.print(num + " ");
        }

    }
}
```

---

# Printing Arrays

## Method 1

```java
for(int i=0;i<arr.length;i++)
{
    System.out.print(arr[i] + " ");
}
```

---

## Method 2

```java
import java.util.Arrays;

System.out.println(Arrays.toString(arr));
```

Output

```
[10, 20, 30, 40]
```

---

# Types of Arrays

## 1D Array

```java
int[] arr = {1,2,3,4};
```

---

## 2D Array

```java
int[][] matrix = {

    {1,2,3},
    {4,5,6},
    {7,8,9}

};
```

---

## 3D Array

```java
int[][][] cube = new int[2][3][4];
```

---

# Traversing a 2D Array

```java
int[][] arr = {

    {1,2,3},
    {4,5,6},
    {7,8,9}

};

for(int i=0;i<arr.length;i++)
{
    for(int j=0;j<arr[i].length;j++)
    {
        System.out.print(arr[i][j] + " ");
    }

    System.out.println();
}
```

Output

```
1 2 3
4 5 6
7 8 9
```

---

# Enhanced Loop with 2D Array

```java
for(int[] row : arr)
{
    for(int num : row)
    {
        System.out.print(num + " ");
    }

    System.out.println();
}
```

---

# Common Array Operations

## Sum of Elements

```java
int sum = 0;

for(int num : arr)
{
    sum += num;
}

System.out.println(sum);
```

---

## Find Maximum Element

```java
int max = arr[0];

for(int num : arr)
{
    if(num > max)
    {
        max = num;
    }
}

System.out.println(max);
```

---

## Find Minimum Element

```java
int min = arr[0];

for(int num : arr)
{
    if(num < min)
    {
        min = num;
    }
}

System.out.println(min);
```

---

## Search an Element

```java
int target = 30;
boolean found = false;

for(int num : arr)
{
    if(num == target)
    {
        found = true;
        break;
    }
}

System.out.println(found);
```

---

## Reverse an Array

```java
int start = 0;
int end = arr.length - 1;

while(start < end)
{
    int temp = arr[start];
    arr[start] = arr[end];
    arr[end] = temp;

    start++;
    end--;
}
```

---

# Copying Arrays

## Using Loop

```java
int[] copy = new int[arr.length];

for(int i=0;i<arr.length;i++)
{
    copy[i] = arr[i];
}
```

---

## Using Arrays.copyOf()

```java
import java.util.Arrays;

int[] copy = Arrays.copyOf(arr, arr.length);
```

---

# Sorting an Array

```java
import java.util.Arrays;

Arrays.sort(arr);

System.out.println(Arrays.toString(arr));
```

---

# Binary Search

```java
import java.util.Arrays;

Arrays.sort(arr);

int index = Arrays.binarySearch(arr, 30);

System.out.println(index);
```

---

# Passing Arrays to Methods

```java
public static void printArray(int[] arr)
{
    for(int num : arr)
    {
        System.out.print(num + " ");
    }
}
```

Call

```java
printArray(arr);
```

---

# Returning Arrays

```java
public static int[] createArray()
{
    return new int[]{10,20,30};
}
```

---

# Jagged Arrays

Rows can have different lengths.

```java
int[][] arr = new int[3][];

arr[0] = new int[2];
arr[1] = new int[5];
arr[2] = new int[3];
```

---

# Arrays Utility Class

Useful methods from `java.util.Arrays`

| Method | Description |
|---------|-------------|
| sort() | Sort array |
| binarySearch() | Search element |
| copyOf() | Copy array |
| equals() | Compare arrays |
| fill() | Fill array |
| toString() | Convert to string |
| deepToString() | Print 2D arrays |

---

# Advantages

- Fast random access
- Easy to use
- Memory efficient
- Stores homogeneous data
- Simple iteration

---

# Limitations

- Fixed size
- Cannot directly add/remove elements
- Stores only one data type
- Insertion/deletion is costly

---

# Time Complexity

| Operation | Complexity |
|-----------|------------|
| Access | O(1) |
| Update | O(1) |
| Search | O(n) |
| Binary Search (Sorted) | O(log n) |
| Traversal | O(n) |
| Insert (Middle) | O(n) |
| Delete | O(n) |
| Sort | O(n log n) |

---

# Common Interview Questions

- Reverse an array
- Find the maximum element
- Find the minimum element
- Second largest element
- Remove duplicates
- Rotate an array
- Left rotation
- Right rotation
- Check if array is sorted
- Merge two arrays
- Find missing number
- Move zeros to the end
- Kadane's Algorithm
- Two Sum Problem
- Best Time to Buy and Sell Stock

---

# Best Practices

- Always use `arr.length` instead of hardcoding the size.
- Validate indices before accessing elements.
- Use enhanced `for` loops when modification is not required.
- Use `Arrays.toString()` for printing arrays.
- Prefer `Arrays.copyOf()` over manual copying when appropriate.
- Sort the array before applying binary search.
- Avoid accessing indices outside `0` to `arr.length - 1`.

---

# Summary

Java arrays are one of the most fundamental data structures used to store multiple values of the same data type. They provide fast indexed access, are easy to traverse, and form the foundation for many algorithms and data structures. Mastering arrays is essential for solving coding interview problems and understanding advanced topics like ArrayLists, Strings, Dynamic Programming, and Graph algorithms.
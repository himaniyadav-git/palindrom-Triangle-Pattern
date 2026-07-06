# Palindrome Triangle Pattern (Java)

## 📌 Description
This project prints a **Palindrome Triangle Pattern** using Java. The numbers first decrease toward the center and then increase, creating a palindrome on each row.

## 🖥️ Example Output

For `n = 5`:

```text
        1
      2 1 2
    3 2 1 2 3
  4 3 2 1 2 3 4
5 4 3 2 1 2 3 4 5
```

## 💻 Java Code

```java
public class PalindromeTriangle {
    public static void main(String[] args) {
        int n = 5;

        for (int i = 1; i <= n; i++) {

            // Print spaces
            for (int j = 1; j <= n - i; j++) {
                System.out.print("  ");
            }

            // Print decreasing numbers
            for (int j = i; j >= 1; j--) {
                System.out.print(j + " ");
            }

            // Print increasing numbers
            for (int j = 2; j <= i; j++) {
                System.out.print(j + " ");
            }

            System.out.println();
        }
    }
}
```

## 📖 How It Works

1. The outer loop controls the number of rows.
2. The first inner loop prints leading spaces for alignment.
3. The second inner loop prints numbers in decreasing order.
4. The third inner loop prints numbers in increasing order.
5. Together, they form a palindrome in every row.

## 🚀 How to Run

1. Save the file as `PalindromeTriangle.java`.
2. Compile the program:

```bash
javac PalindromeTriangle.java
```

3. Run the program:

```bash
java PalindromeTriangle
```

## 📚 Concepts Used

- Nested Loops
- Pattern Printing
- Number Manipulation
- Java Basics

## 🎯 Learning Outcome

After completing this project, you will understand:

- How nested loops work together.
- How to control spacing for pattern alignment.
- How to create symmetric and palindrome-based patterns.
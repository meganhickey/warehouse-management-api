# Warehouse Inventory & Order Priority System

## Application Theory Questions

### Binary Search Tree

**1. Why does an inorder traversal of a BST return sorted results?**

It visits the left subtree, current node and right subtree in that order. Since smaller values are stored on the left and larger or equal values on the right, the results are returned in ascending order.

**2. What happens if you insert values in order (1,2,3,4,5)? How does this affect performance?**

The tree becomes unbalanced because each value is inserted to the right. It behaves like a linked list, making operations less efficient.

**3. What is the difference between average and worst-case time complexity for a BST?**

The average time complexity for searching and inserting is O(log n) in a reasonably balanced tree. The worst case is O(n) when the tree becomes unbalanced.

**4. Where would you place duplicate priority values? Explain your choice.**

I placed duplicates on the right. This allows multiple orders to have the same priority without losing any orders.

### Sorting Algorithm

**5. Explain how your sorting algorithm works step-by-step using a small example.**

Insertion sort compares each element with the elements before it, shifting larger values to the right.

For example:

- Start with [50, 20, 30].
- Insert 20 before 50: [20, 50, 30].
- Insert 30 before 50: [20, 30, 50].

**6. What is the time complexity of your algorithm?**

- Best case: O(n)
- Average case: O(n²)
- Worst case: O(n²)

**7. When would your sorting algorithm perform well?**

Insertion sort works well with small or nearly sorted datasets because fewer comparisons and shifts are needed.

**8. Why is your sorting algorithm ideal or not ideal for very large datasets?**

It is not ideal for large datasets because the number of comparisons and shifts increases significantly as the dataset grows.

### System Design

**9. Why might you choose to sort data in your application instead of the database?**

Sorting within the application allows more control over how the data is sorted and supports custom sorting algorithms.

**10. What is one advantage of using a BST in this system?**

It organizes orders by priority and allows the highest and lowest priority orders to be found by following the appropriate branches of the tree.

**11. What is one limitation of your current design?**

The BST is rebuilt from the database whenever a priority endpoint is requested. This could become inefficient with larger datasets.

## AI Usage Disclosure

I used ChatGPT throughout the project, to assist with explanations, troubleshooting, code examples and guidance when needed. It also helped clarify programming concepts and provided feedback during development and testing.
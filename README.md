# Linked-list pointer techniques in Java

| Technique | How the pointers work | Worst-case time | Extra space |
| --- | --- | --- | --- |
| Reverse a list | Save the next node before pointing the current node back to its predecessor. | O(n) | O(1) |
| Merge two sorted lists | Append the smaller head to the result, advance that input, then attach the remaining suffix. | O(n + m) | O(1) |
| Find the middle | Move one pointer one step and another two steps. When the faster pointer finishes, the slower one is at the middle. | O(n) | O(1) |
| Detect a cycle | Move pointers at different speeds. If they enter a cycle, the faster one gains one node per iteration until they meet. Compare node identities because different nodes can hold equal values. | O(n) | O(1) |

Here n and m count distinct input nodes. Reversal and merging reuse nodes and change their links. Merge expects two disjoint lists sorted in ascending order and takes from the left list first on ties. Reverse, merge, and middle expect acyclic inputs. Middle returns the second middle node for even lengths and null for an empty list.

## Run

```sh
javac LinkedListPointers.java
java LinkedListPointers
```

Expected output

```text
3 -> 2 -> 1
1 -> 2 -> 3 -> 4
30
true
```

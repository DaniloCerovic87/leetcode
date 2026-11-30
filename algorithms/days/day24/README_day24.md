# Day 25 - Two Pointers and Greedy

## Problems solved

### 1. Container With Most Water (LeetCode 11)

Find two vertical lines that form a container with the maximum water capacity.

**Approach:** Two Pointers

- Start with pointers at opposite ends of the array.
- Calculate the area using the distance between the pointers and the smaller height.
- Update the maximum area and move the pointer with the smaller height.
- Continue until the pointers meet.

**Correctness:** Any remaining pair involving the shorter endpoint has a smaller width and a height no greater than that endpoint. Therefore, discarding it cannot eliminate a better solution.

**Complexity:** O(n) time, O(1) auxiliary space.

### 2. Boats to Save People (LeetCode 881)

Find the minimum number of boats required to transport everyone, with at most two people per boat and a fixed weight limit.

**Approach:** Sorting + Two Pointers + Greedy

- Sort the weights in ascending order.
- Consider the lightest and heaviest remaining people.
- If they fit together, assign them to the same boat and move both pointers.
- Otherwise, assign the heaviest person to a separate boat and move the right pointer.
- Count one boat per iteration, including any remaining single person.

**Correctness:** If the heaviest person cannot share a boat with the lightest, they cannot share with anyone else. If they can share, an exchange argument shows that pairing them does not increase the optimal number of boats.

**Complexity:** O(n log n) time due to sorting, followed by an O(n) scan. The two-pointer scan uses O(1) auxiliary space, excluding sorting overhead. Sorting modifies the input array.

## Key takeaways

- Two Pointers can eliminate candidate combinations without checking each one individually.
- Pointer movement must be justified by the properties of the problem.
- Greedy decisions require a correctness argument, not just intuition.
- An exchange argument can demonstrate that a greedy choice preserves an optimal solution.
- Choose loop boundaries according to whether a single remaining element must be processed.
- A decreasing intermediate result does not necessarily justify terminating a search.
- Changes to problem constraints, such as allowing three people per boat, may invalidate a previously correct greedy strategy.

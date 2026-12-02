# Case Study: Usage of Heap Sort

## a. Embedded systems with real-time constraints
Real-time systems must finish tasks before strict deadlines.

Why Heap Sort fits:
- Predictable timing: O(n log n) in every case, unlike Quick Sort, which can degrade to O(n^2).
- Low memory: sorts in place with O(1) extra space, which matters on small devices.
- No deep recursion: heapify can be written as a loop, so there is no stack overflow risk.
- Example: scheduling tasks by earliest deadline using a heap (see `RealTimeSimulation.java`).

Drawback: slower than Quick Sort on average because of poor cache locality.

## b. Systems concerned with security
An attacker can send crafted input that triggers the worst case of a sorting algorithm and slows the system down (algorithmic complexity attack / DoS).

Why Heap Sort fits:
- Worst case is O(n log n) for any input, so it cannot be exploited this way.
- It does not depend on pivot selection.
- It is used as a fallback in Introsort: if Quick Sort recurses too deeply, it switches to Heap Sort.
- Example: sorting intrusion detection alerts by severity.

Note: Heap Sort is not constant-time, so it does not protect against timing attacks in cryptography.
